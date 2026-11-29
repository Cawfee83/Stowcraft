package com.cawfee83.stowcraft.cryo.snowbound;

import com.cawfee83.stowcraft.Stowcraft;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.resources.ResourceLocation;

public final class SnowboundChestModel {
    public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation(Stowcraft.MODID, "snowbound_chest"), "main");
    private final ModelPart base, lid;
    public SnowboundChestModel(ModelPart root) { base = root.getChild("base"); lid = root.getChild("lid"); }
    public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();
        PartDefinition base = partdefinition.addOrReplaceChild("base", CubeListBuilder.create().texOffs(0, 0).addBox(-7.0F, -2.0F, -7.0F, 14.0F, 2.0F, 14.0F, new CubeDeformation(0.0F))
                .texOffs(58, 0).addBox(-7.013F, -10.85F, -7.08F, 14.0F, 9.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(90, 0).addBox(-7.013F, -10.85F, 6.08F, 14.0F, 9.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(122, 0).addBox(6.04F, -10.9F, -6.18F, 1.0F, 9.0F, 12.0F, new CubeDeformation(0.0F))
                .texOffs(150, 0).addBox(-7.04F, -10.9F, -6.18F, 1.0F, 9.0F, 12.0F, new CubeDeformation(0.0F))
                .texOffs(178, 0).addBox(5.5F, -11.12F, -7.5F, 2.0F, 11.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(188, 0).addBox(5.5F, -11.12F, 5.5F, 2.0F, 11.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(198, 0).addBox(-7.5F, -11.12F, -7.5F, 2.0F, 11.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(208, 0).addBox(-7.5F, -11.12F, 5.5F, 2.0F, 11.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(218, 0).addBox(-4.0F, -7.0F, -7.65F, 8.0F, 3.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(134, 42).addBox(2.9F, -2.03F, -7.91F, 5.0F, 2F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(150, 42).addBox(4.72F, -2.81F, -7.73F, 3.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(162, 42).addBox(-7.86F, -2.01F, -7.89F, 4F, 2F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(176, 42).addBox(-7.02F, -2.73F, -7.72F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(186, 42).addBox(5.92F, -2.04F, -5.77F, 2.0F, 2.0F, 12.0F, new CubeDeformation(0.0F))
                .texOffs(216, 42).addBox(5.71F, -2.78F, 1.18F, 2.0F, 1F, 5.0F, new CubeDeformation(0.0F))
                .texOffs(0, 59).addBox(-7.91F, -2.05F, -5.81F, 2.0F, 2F, 12.0F, new CubeDeformation(0.0F))
                .texOffs(30, 59).addBox(-7.75F, -2.84F, -4.88F, 2.0F, 1F, 5.0F, new CubeDeformation(0.0F))
                .texOffs(46, 59).addBox(-6.52F, -2.06F, 5.9F, 13.0F, 2.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(78, 59).addBox(-1.87F, -2.86F, 5.72F, 6.0F, 1F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 24.0F, 0.0F));
        PartDefinition lid = partdefinition.addOrReplaceChild("lid", CubeListBuilder.create().texOffs(0, 23).addBox(-6.85F, -2.98F, -14.15F, 14.0F, 3.0F, 14.0F, new CubeDeformation(0.0F))
                .texOffs(58, 23).addBox(-7.3F, -3.92F, -14.7F, 15.0F, 2.0F, 15.0F, new CubeDeformation(0.0F))
                .texOffs(120, 23).addBox(-5.6F, -4.74F, -12.5F, 11.0F, 1.0F, 11.0F, new CubeDeformation(0.0F))
                .texOffs(166, 23).addBox(4.35F, -4.52F, -11.7F, 3.0F, 1.0F, 7.0F, new CubeDeformation(0.0F))
                .texOffs(188, 23).addBox(-7.55F, -4.56F, -8.65F, 3.0F, 1.0F, 6.0F, new CubeDeformation(0.0F))
                .texOffs(208, 23).addBox(-3.6F, -4.61F, -3.45F, 6.0F, 1.0F, 4.0F, new CubeDeformation(0.0F))
                .texOffs(230, 23).addBox(-1.25F, -4.65F, -14.3F, 5.0F, 1.0F, 3.0F, new CubeDeformation(0.0F))
                .texOffs(0, 42).addBox(3.65F, -3.15F, -14.85F, 4.0F, 3.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(12, 42).addBox(-7.55F, -3.13F, -14.83F, 4.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(24, 42).addBox(-0.25F, -3.28F, -14.73F, 4.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(36, 42).addBox(-6.45F, -3.04F, -0.05F, 13.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(66, 42).addBox(6.87F, -2.9F, -13.45F, 1.0F, 2.0F, 13.0F, new CubeDeformation(0.0F))
                .texOffs(96, 42).addBox(-7.92F, -3.07F, -13.6F, 1.0F, 2.0F, 13.0F, new CubeDeformation(0.0F))
                .texOffs(126, 42).addBox(-0.95F, -1.8F, -14.9F, 2.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 12.8F, 7.0F));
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
