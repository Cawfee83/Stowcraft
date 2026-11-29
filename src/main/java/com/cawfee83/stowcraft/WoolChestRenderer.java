
package com.cawfee83.stowcraft;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Vector3f;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.core.Direction;
import net.minecraft.resources.ResourceLocation;

public class WoolChestRenderer
        implements BlockEntityRenderer<WoolChestBlockEntity> {

    private static final ResourceLocation TEXTURE =
            new ResourceLocation(
                    Stowcraft.MODID,
                    "textures/block/wool_chest.png");

    private final WoolChestModel model;

    public WoolChestRenderer(
            BlockEntityRendererProvider.Context context) {

        model = new WoolChestModel(
                context.bakeLayer(WoolChestModel.LAYER_LOCATION));
    }

    @Override
    public void render(
            WoolChestBlockEntity satchel,
            float partialTick,
            PoseStack poseStack,
            MultiBufferSource buffer,
            int packedLight,
            int packedOverlay) {

        Direction facing = satchel.getBlockState()
                .getValue(WoolChestBlock.FACING);

        poseStack.pushPose();

        poseStack.translate(0.5, 1.5, 0.5);

        poseStack.mulPose(Vector3f.YP.rotationDegrees(
                180.0F - facing.toYRot()));

        poseStack.scale(-1.0F, -1.0F, 1.0F);

        float openness = satchel.getOpenNess(partialTick);
        model.setLidAngle(1.0F - (float)Math.pow(1.0F - openness, 3));

        model.render(
                poseStack,
                buffer.getBuffer(RenderType.entityCutoutNoCull(WoolChestTexture.colored(TEXTURE, satchel.getWoolColor()))),
                packedLight,
                packedOverlay);

        String label = satchel.getLabel();
        if (!label.isEmpty()) {
            var font = net.minecraft.client.Minecraft.getInstance().font;
            int width = font.width(label);
            float scale = Math.min(0.010F, 0.31F / Math.max(1, width));
            poseStack.pushPose();
            poseStack.translate(0, 19.0 / 16.0, -6.87 / 16.0);
            poseStack.scale(scale, scale, scale);
            font.drawInBatch(label, -width / 2.0F, -4.0F, 0xfffff2d6, false, poseStack.last().pose(), buffer, false, 0, packedLight);
            poseStack.popPose();
        }
        poseStack.popPose();
    }
}