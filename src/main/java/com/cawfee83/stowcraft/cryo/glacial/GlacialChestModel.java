package com.cawfee83.stowcraft.cryo.glacial;

import com.cawfee83.stowcraft.Stowcraft;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.resources.ResourceLocation;

public final class GlacialChestModel {
    public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation(Stowcraft.MODID, "glacial_chest"), "main");
    private final ModelPart base, lid;
    public GlacialChestModel(ModelPart root) { base = root.getChild("base"); lid = root.getChild("lid"); }
    public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();
        PartDefinition base = partdefinition.addOrReplaceChild("base", CubeListBuilder.create().texOffs(0, 0).addBox(-7.0F, -2.1F, -7.0F, 14.0F, 2.0F, 14.0F, new CubeDeformation(0.0F))
                .texOffs(58, 0).addBox(5.5F, -11.97F, -7.5F, 2.0F, 10.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(68, 0).addBox(5.25F, -2.0F, -7.75F, 2.5F, 2.0F, 2.5F, new CubeDeformation(0.0F))
                .texOffs(78, 0).addBox(5.5F, -11.97F, 5.5F, 2.0F, 10.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(88, 0).addBox(5.25F, -2.0F, 5.25F, 2.5F, 2.0F, 2.5F, new CubeDeformation(0.0F))
                .texOffs(98, 0).addBox(-7.5F, -11.97F, -7.5F, 2.0F, 10.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(108, 0).addBox(-7.75F, -2.0F, -7.75F, 2.5F, 2.0F, 2.5F, new CubeDeformation(0.0F))
                .texOffs(118, 0).addBox(-7.5F, -11.97F, 5.5F, 2.0F, 10.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(128, 0).addBox(-7.75F, -2.0F, 5.25F, 2.5F, 2.0F, 2.5F, new CubeDeformation(0.0F))
                .texOffs(138, 0).addBox(-5.5F, -12.0F, -6.75F, 11.0F, 10.0F, 1.0F, new CubeDeformation(0.025F))
                .texOffs(164, 0).addBox(-5.5F, -12.0F, 5.75F, 11.0F, 10.0F, 1.0F, new CubeDeformation(0.025F))
                .texOffs(190, 0).addBox(5.75F, -12.0F, -5.5F, 1.0F, 10.0F, 11.0F, new CubeDeformation(0.025F))
                .texOffs(216, 0).addBox(-6.75F, -12.0F, -5.5F, 1.0F, 10.0F, 11.0F, new CubeDeformation(0.025F))
                .texOffs(0, 23).addBox(-5.5F, -3.0F, -7.25F, 11.0F, 1.0F, 1.0F, new CubeDeformation(0.015F))
                .texOffs(26, 23).addBox(-5.5F, -3.0F, 6.25F, 11.0F, 1.0F, 1.0F, new CubeDeformation(0.015F))
                .texOffs(52, 23).addBox(6.25F, -3.0F, -5.5F, 1.0F, 1.0F, 11.0F, new CubeDeformation(0.015F))
                .texOffs(78, 23).addBox(-7.25F, -3.0F, -5.5F, 1.0F, 1.0F, 11.0F, new CubeDeformation(0.015F))
                .texOffs(104, 23).addBox(-5.5F, -12.0F, -7.25F, 11.0F, 1.0F, 1.0F, new CubeDeformation(0.015F))
                .texOffs(130, 23).addBox(-5.5F, -12.0F, 6.25F, 11.0F, 1.0F, 1.0F, new CubeDeformation(0.015F))
                .texOffs(156, 23).addBox(6.25F, -12.0F, -5.5F, 1.0F, 1.0F, 11.0F, new CubeDeformation(0.015F))
                .texOffs(182, 23).addBox(-7.25F, -12.0F, -5.5F, 1.0F, 1.0F, 11.0F, new CubeDeformation(0.015F))
                .texOffs(208, 23).addBox(-4.0F, -7.0F, -7.7F, 8.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 24.0F, 0.0F));
        PartDefinition lid = partdefinition.addOrReplaceChild("lid", CubeListBuilder.create().texOffs(0, 37).addBox(-7.0F, -3.08F, -14.0F, 14.0F, 3.0F, 14.0F, new CubeDeformation(0.0F))
                .texOffs(58, 37).addBox(5.75F, -4.01F, -14.75F, 2.0F, 4F, 2.0F, new CubeDeformation(-0.01F))
                .texOffs(68, 37).addBox(5.75F, -4.01F, -1.25F, 2.0F, 4F, 2.0F, new CubeDeformation(-0.01F))
                .texOffs(78, 37).addBox(-7.75F, -4.01F, -14.75F, 2.0F, 4F, 2.0F, new CubeDeformation(-0.01F))
                .texOffs(88, 37).addBox(-7.75F, -4.01F, -1.25F, 2.0F, 4F, 2.0F, new CubeDeformation(-0.01F))
                .texOffs(98, 37).addBox(-5.75F, -2.065F, -14.5F, 11.5F, 2.0F, 1.0F, new CubeDeformation(0.02F))
                .texOffs(124, 37).addBox(-5.75F, -2.065F, -0.5F, 11.5F, 2.0F, 1.0F, new CubeDeformation(0.02F))
                .texOffs(150, 37).addBox(6.5F, -2.065F, -12.75F, 1.0F, 2.0F, 11.5F, new CubeDeformation(0.02F))
                .texOffs(176, 37).addBox(-7.5F, -2.065F, -12.75F, 1.0F, 2.0F, 11.5F, new CubeDeformation(0.02F))
                .texOffs(202, 37).addBox(-5.75F, -3.96F, -14.25F, 11.5F, 1.0F, 1.0F, new CubeDeformation(0.02F))
                .texOffs(228, 37).addBox(-5.75F, -3.96F, -0.75F, 11.5F, 1.0F, 1.0F, new CubeDeformation(0.02F))
                .texOffs(0, 56).addBox(6.25F, -3.96F, -12.75F, 1.0F, 1.0F, 11.5F, new CubeDeformation(0.02F))
                .texOffs(26, 56).addBox(-7.25F, -3.96F, -12.75F, 1.0F, 1.0F, 11.5F, new CubeDeformation(0.02F))
                .texOffs(52, 56).addBox(-1.0F, -2.06F, -14.95F, 2.0F, 4.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(60, 56).addBox(4.0F, -0.12F, -14.95F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(66, 56).addBox(2.8F, -0.12F, -14.95F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(72, 56).addBox(-4.8F, -0.12F, -14.95F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(78, 56).addBox(-6.0F, -0.12F, -14.95F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(84, 56).addBox(6.95F, -0.12F, -11.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(90, 56).addBox(-7.95F, -0.12F, -11.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(96, 56).addBox(6.95F, -0.12F, -9.7F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(102, 56).addBox(-7.95F, -0.12F, -9.7F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(108, 56).addBox(6.95F, -0.12F, -4.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(114, 56).addBox(-7.95F, -0.12F, -4.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 12.0F, 7.0F));
        return LayerDefinition.create(meshdefinition, 256, 256);
    }
    public void setOpenness(float openness) {
        lid.xRot = -(1.0F - (float)Math.pow(1.0F - openness, 3)) * (float)(Math.PI / 2);
    }
    public void render(PoseStack pose, VertexConsumer consumer, int light, int overlay) {
        base.render(pose, consumer, light, overlay);
        lid.render(pose, consumer, light, overlay);
    }
}
