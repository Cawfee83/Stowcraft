package com.cawfee83.stowcraft.aquatic.prismarine;

import com.cawfee83.stowcraft.Stowcraft;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Vector3f;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.resources.ResourceLocation;

public final class PrismarineChestRenderer implements BlockEntityRenderer<PrismarineChestBlockEntity> {
    private final PrismarineChestModel model;
    private final PrismarineBricksChestModel bricksModel;
    private final DarkPrismarineChestModel darkModel;
    private final SeaLanternChestModel seaLanternModel;
    public PrismarineChestRenderer(BlockEntityRendererProvider.Context context) {
        model = new PrismarineChestModel(context.bakeLayer(PrismarineChestModel.LAYER_LOCATION));
        bricksModel = new PrismarineBricksChestModel(context.bakeLayer(PrismarineBricksChestModel.LAYER_LOCATION));
        darkModel = new DarkPrismarineChestModel(context.bakeLayer(DarkPrismarineChestModel.LAYER_LOCATION));
        seaLanternModel = new SeaLanternChestModel(context.bakeLayer(SeaLanternChestModel.LAYER_LOCATION));
    }
    @Override public void render(PrismarineChestBlockEntity chest, float partialTick, PoseStack pose, MultiBufferSource buffer, int light, int overlay) {
        String variant = chest.variant();
        ResourceLocation texture = new ResourceLocation(Stowcraft.MODID, "textures/block/" + variant + ".png");
        pose.pushPose();
        pose.translate(0.5D, 1.5D, 0.5D);
        pose.mulPose(Vector3f.YP.rotationDegrees(180.0F - chest.getBlockState().getValue(PrismarineChestBlock.FACING).toYRot()));
        pose.scale(-1.0F, -1.0F, 1.0F);
        var consumer = buffer.getBuffer(RenderType.entityCutoutNoCull(texture));
        if (variant.equals("sea_lantern_chest")) {
            seaLanternModel.setOpenness(chest.getOpenNess(partialTick));
            seaLanternModel.render(pose, consumer, light, overlay);
        } else if (variant.equals("dark_prismarine_chest")) {
            darkModel.setOpenness(chest.getOpenNess(partialTick));
            darkModel.render(pose, consumer, light, overlay);
        } else if (variant.equals("prismarine_bricks_chest")) {
            bricksModel.setOpenness(chest.getOpenNess(partialTick));
            bricksModel.render(pose, consumer, light, overlay);
        } else {
            model.setOpenness(chest.getOpenNess(partialTick));
            model.render(pose, consumer, light, overlay);
        }
        String label = chest.getLabel();
        if (!label.isEmpty()) {
            var font = Minecraft.getInstance().font;
            int width = font.width(label);
            float scale = Math.min(0.012F, 0.46F / Math.max(1, width));
            pose.pushPose();
            pose.translate(0, 18.4 / 16.0, -7.76 / 16.0);
            pose.scale(scale, scale, scale);
            font.drawInBatch(label, -width / 2.0F, -4.0F, 0xffffffff, false, pose.last().pose(), buffer, false, 0, light);
            pose.popPose();
        }
        pose.popPose();
    }
}
