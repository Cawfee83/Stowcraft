package com.cawfee83.stowcraft.reliquary;

import com.cawfee83.stowcraft.Stowcraft;


import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Vector3f;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.core.Direction;
import net.minecraft.resources.ResourceLocation;

public final class VoidReliquaryRenderer implements BlockEntityRenderer<VoidReliquaryBlockEntity> {
    private final VoidReliquaryModel model;

    public VoidReliquaryRenderer(BlockEntityRendererProvider.Context context) {
        model = new VoidReliquaryModel(context.bakeLayer(VoidReliquaryModel.LAYER_LOCATION));
    }

    @Override public void render(VoidReliquaryBlockEntity chest, float partialTick, PoseStack pose,
            MultiBufferSource buffer, int light, int overlay) {
        Direction facing = chest.getBlockState().getValue(VoidReliquaryBlock.FACING);
        pose.pushPose();
        pose.translate(.5D, 1.5D, .5D);
        pose.mulPose(Vector3f.YP.rotationDegrees(180F - facing.toYRot()));
        pose.scale(-1F, -1F, 1F);
        model.setOpenness(chest.getOpenNess(partialTick));
        model.render(pose, buffer.getBuffer(RenderType.entityCutoutNoCull(new ResourceLocation(Stowcraft.MODID, "textures/block/" + net.minecraftforge.registries.ForgeRegistries.BLOCKS.getKey(chest.getBlockState().getBlock()).getPath() + ".png"))), light, overlay);

        model.renderRunes(pose, buffer.getBuffer(RenderType.entityCutoutNoCull(new ResourceLocation(Stowcraft.MODID, "textures/block/" + net.minecraftforge.registries.ForgeRegistries.BLOCKS.getKey(chest.getBlockState().getBlock()).getPath() + ".png"))), 0x00F000F0, overlay);

        // Stationary inset nameplate on the front face.
        String label = chest.getLabel();
        if (!label.isEmpty()) {
            var font = Minecraft.getInstance().font;
            int width = font.width(label);
            float scale = Math.min(.012F, .40F / Math.max(1, width));
            pose.pushPose();
            // Render in the same top-origin model coordinate system as the other containers.
            pose.translate(0, 19.5F / 16F, -6.26F / 16F);
            pose.scale(scale, scale, scale);
            font.drawInBatch(label, -width / 2F, -4F, 0xffe6d7b5, false,
                    pose.last().pose(), buffer, false, 0, light);
            pose.popPose();
        }
        pose.popPose();
    }
}
