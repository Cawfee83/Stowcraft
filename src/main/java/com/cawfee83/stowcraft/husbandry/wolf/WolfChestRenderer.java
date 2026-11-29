
package com.cawfee83.stowcraft.husbandry.wolf;

import com.cawfee83.stowcraft.Stowcraft;


import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Vector3f;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.core.Direction;
import net.minecraft.resources.ResourceLocation;

public class WolfChestRenderer
        implements BlockEntityRenderer<WolfChestBlockEntity> {

    private static final ResourceLocation TEXTURE =
            new ResourceLocation(
                    Stowcraft.MODID,
                    "textures/block/wolf_chest.png");

    private final WolfChestModel model;

    public WolfChestRenderer(
            BlockEntityRendererProvider.Context context) {

        model = new WolfChestModel(
                context.bakeLayer(WolfChestModel.LAYER_LOCATION));
    }

    @Override
    public void render(
            WolfChestBlockEntity satchel,
            float partialTick,
            PoseStack poseStack,
            MultiBufferSource buffer,
            int packedLight,
            int packedOverlay) {

        Direction facing = satchel.getBlockState()
                .getValue(WolfChestBlock.FACING);

        poseStack.pushPose();

        poseStack.translate(0.5, 1.5, 0.5);

        poseStack.mulPose(Vector3f.YP.rotationDegrees(
                180.0F - facing.toYRot()));

        poseStack.scale(-1.0F, -1.0F, 1.0F);

        float openness = satchel.getOpenNess(partialTick);
        double time = satchel.getLevel() == null ? 0D : satchel.getLevel().getGameTime() + partialTick;
        model.setAnimation(openness, time);

        model.render(
                poseStack,
                buffer.getBuffer(RenderType.entityCutoutNoCull(TEXTURE)),
                packedLight,
                packedOverlay, satchel.getCollarColor());

        String label = satchel.getLabel();
        if (!label.isEmpty()) {
            var font = net.minecraft.client.Minecraft.getInstance().font;
            int width = font.width(label);
            float scale = Math.min(0.010F, 0.35F / Math.max(1, width));
            poseStack.pushPose();
            poseStack.translate(0, 18.1 / 16.0, -6.02 / 16.0);
            poseStack.scale(scale, scale, scale);
            font.drawInBatch(label, -width / 2.0F, -4.0F, 0xfffff2d6, false, poseStack.last().pose(), buffer, false, 0, packedLight);
            poseStack.popPose();
        }
        poseStack.popPose();
    }
}