package com.cawfee83.stowcraft.cryo.glacial;

import com.cawfee83.stowcraft.Stowcraft;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Vector3f;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.resources.ResourceLocation;

public final class GlacialChestRenderer implements BlockEntityRenderer<GlacialChestBlockEntity> {
    private final GlacialChestModel model;
    public GlacialChestRenderer(BlockEntityRendererProvider.Context context) {
        model = new GlacialChestModel(context.bakeLayer(GlacialChestModel.LAYER_LOCATION));
    }
    @Override public void render(GlacialChestBlockEntity chest, float partialTick, PoseStack pose, MultiBufferSource buffer, int light, int overlay) {
        String variant = chest.variant();
        ResourceLocation texture = new ResourceLocation(Stowcraft.MODID, "textures/block/" + variant + ".png");
        pose.pushPose();
        pose.translate(0.5D, 1.5D, 0.5D);
        pose.mulPose(Vector3f.YP.rotationDegrees(180.0F - chest.getBlockState().getValue(GlacialChestBlock.FACING).toYRot()));
        pose.scale(-1.0F, -1.0F, 1.0F);
        model.setOpenness(chest.getOpenNess(partialTick));
        model.render(pose, buffer.getBuffer(RenderType.entityCutoutNoCull(texture)), light, overlay);
        if (variant.equals("ice_glacial_chest")) {
            ResourceLocation glass = new ResourceLocation(Stowcraft.MODID, "textures/block/ice_glacial_chest_translucent.png");
            model.render(pose, buffer.getBuffer(RenderType.entityTranslucent(glass)), light, overlay);
        }
        String label = chest.getLabel();
        if (!label.isEmpty()) {
            var font = Minecraft.getInstance().font;
            int width = font.width(label);
            float scale = Math.min(0.012F, 0.42F / Math.max(1, width));
            pose.pushPose();
            pose.translate(0, 18.5 / 16.0, -7.75 / 16.0);
            pose.scale(scale, scale, scale);
            font.drawInBatch(label, -width / 2.0F, -4.0F, 0xffffffff, false, pose.last().pose(), buffer, false, 0, light);
            pose.popPose();
        }
        pose.popPose();
    }
}
