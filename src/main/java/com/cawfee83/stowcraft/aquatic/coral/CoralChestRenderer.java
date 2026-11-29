package com.cawfee83.stowcraft.aquatic.coral;

import com.cawfee83.stowcraft.Stowcraft;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Vector3f;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.resources.ResourceLocation;

public final class CoralChestRenderer implements BlockEntityRenderer<CoralChestBlockEntity> {
    private final TubeCoralChestModel tubeModel;
    private final BrainCoralChestModel brainModel;
    private final BubbleCoralChestModel bubbleModel;
    private final FireCoralChestModel fireModel;
    private final HornCoralChestModel hornModel;
    private final DeadCoralChestModel deadModel;
    public CoralChestRenderer(BlockEntityRendererProvider.Context context) {
        tubeModel = new TubeCoralChestModel(context.bakeLayer(TubeCoralChestModel.LAYER_LOCATION));
        brainModel = new BrainCoralChestModel(context.bakeLayer(BrainCoralChestModel.LAYER_LOCATION));
        bubbleModel = new BubbleCoralChestModel(context.bakeLayer(BubbleCoralChestModel.LAYER_LOCATION));
        fireModel = new FireCoralChestModel(context.bakeLayer(FireCoralChestModel.LAYER_LOCATION));
        hornModel = new HornCoralChestModel(context.bakeLayer(HornCoralChestModel.LAYER_LOCATION));
        deadModel = new DeadCoralChestModel(context.bakeLayer(DeadCoralChestModel.LAYER_LOCATION));
    }
    @Override public void render(CoralChestBlockEntity chest, float partialTick, PoseStack pose, MultiBufferSource buffer, int light, int overlay) {
        String variant = chest.variant();
        ResourceLocation texture = new ResourceLocation(Stowcraft.MODID, "textures/block/" + variant + ".png");
        pose.pushPose();
        pose.translate(0.5D, 1.5D, 0.5D);
        pose.mulPose(Vector3f.YP.rotationDegrees(180.0F - chest.getBlockState().getValue(CoralChestBlock.FACING).toYRot()));
        pose.scale(-1.0F, -1.0F, 1.0F);
        var consumer = buffer.getBuffer(RenderType.entityCutoutNoCull(texture));
        if (variant.equals("dead_coral_chest")) {
            deadModel.setOpenness(chest.getOpenNess(partialTick));
            deadModel.render(pose, consumer, light, overlay);
        } else if (variant.equals("horn_coral_chest")) {
            hornModel.setOpenness(chest.getOpenNess(partialTick));
            hornModel.render(pose, consumer, light, overlay);
        } else if (variant.equals("fire_coral_chest")) {
            fireModel.setOpenness(chest.getOpenNess(partialTick));
            fireModel.render(pose, consumer, light, overlay);
        } else if (variant.equals("bubble_coral_chest")) {
            bubbleModel.setOpenness(chest.getOpenNess(partialTick));
            bubbleModel.render(pose, consumer, light, overlay);
        } else if (variant.equals("brain_coral_chest")) {
            brainModel.setOpenness(chest.getOpenNess(partialTick));
            brainModel.render(pose, consumer, light, overlay);
        } else {
            tubeModel.setOpenness(chest.getOpenNess(partialTick));
            tubeModel.render(pose, consumer, light, overlay);
        }
        String label = chest.getLabel();
        if (!label.isEmpty()) {
            var font = Minecraft.getInstance().font;
            int width = font.width(label);
            float scale = Math.min(0.012F, 0.43F / Math.max(1, width));
            pose.pushPose();
            pose.translate(0, 19.8 / 16.0, -7.80 / 16.0);
            pose.scale(scale, scale, scale);
            font.drawInBatch(label, -width / 2.0F, -4.0F, 0xffffffff, false, pose.last().pose(), buffer, false, 0, light);
            pose.popPose();
        }
        pose.popPose();
    }
}
