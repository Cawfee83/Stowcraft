package com.cawfee83.stowcraft.husbandry.sheep;

import com.cawfee83.stowcraft.Stowcraft;


import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.resources.ResourceLocation;

public final class SheepChestModel {
    public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation(Stowcraft.MODID, "wool_chest"), "main");
    private final ModelPart base, lid;
    private final ModelPart tail;
    public SheepChestModel(ModelPart root) { base = root.getChild("base"); lid = root.getChild("lid"); tail = base.getChild("tail"); }
    public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();
        PartDefinition base = partdefinition.addOrReplaceChild("base", CubeListBuilder.create().texOffs(0, 128).addBox(3.0F, -3.0F, -5.0F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F))
                .texOffs(14, 128).addBox(-6.0F, -3.0F, -5.0F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F))
                .texOffs(28, 128).addBox(3.0F, -3.0F, 2.0F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F))
                .texOffs(42, 128).addBox(-6.0F, -3.0F, 2.0F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F))
                .texOffs(0, 0).addBox(-7.0F, -4.0F, -6.0F, 14.0F, 1.0F, 12.0F, new CubeDeformation(0.0F))
                .texOffs(54, 0).addBox(-7.0F, -11.0F, -6.0F, 14.0F, 7.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(86, 0).addBox(-7.0F, -11.0F, 5.0F, 14.0F, 7.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(118, 0).addBox(6.0F, -11.0F, -5.0F, 1.0F, 7.0F, 10.0F, new CubeDeformation(0.0F))
                .texOffs(142, 0).addBox(-7.0F, -11.0F, -5.0F, 1.0F, 7.0F, 10.0F, new CubeDeformation(0.0F))
                .texOffs(56, 128).addBox(-3.0F, -6.0F, -7.0F, 6.0F, 2.0F, 1.0F, new CubeDeformation(-0.15F))
                
                .texOffs(12, 19).addBox(-7.18F, -7.3F, -5.0F, 1.0F, 3.0F, 3.0F, new CubeDeformation(0.0F))
                .texOffs(22, 19).addBox(-7.38F, -6.8F, -4.5F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(12, 19).addBox(-7.18F, -7.3F, 2.0F, 1.0F, 3.0F, 3.0F, new CubeDeformation(0.0F))
                .texOffs(22, 19).addBox(-7.38F, -6.8F, 2.5F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(12, 19).addBox(-7.18F, -10.7F, -5.2F, 1.0F, 3F, 3.0F, new CubeDeformation(0.0F))
                .texOffs(22, 19).addBox(-7.38F, -10.2F, -4.7F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(12, 19).addBox(-7.18F, -10.7F, 2.2F, 1.0F, 3F, 3.0F, new CubeDeformation(0.0F))
                .texOffs(22, 19).addBox(-7.38F, -10.2F, 2.7F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(12, 19).addBox(-7.18F, -10.7F, -1.5F, 1.0F, 3F, 3.0F, new CubeDeformation(0.0F))
                .texOffs(22, 19).addBox(-7.38F, -10.2F, -1.0F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(12, 19).addBox(6.18F, -7.3F, -5.0F, 1.0F, 3.0F, 3.0F, new CubeDeformation(0.0F))
                .texOffs(22, 19).addBox(6.38F, -6.8F, -4.5F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(12, 19).addBox(6.18F, -7.3F, 2.0F, 1.0F, 3.0F, 3.0F, new CubeDeformation(0.0F))
                .texOffs(22, 19).addBox(6.38F, -6.8F, 2.5F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(12, 19).addBox(6.18F, -10.7F, -5.2F, 1.0F, 3F, 3.0F, new CubeDeformation(0.0F))
                .texOffs(22, 19).addBox(6.38F, -10.2F, -4.7F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(12, 19).addBox(6.18F, -10.7F, 2.2F, 1.0F, 3F, 3.0F, new CubeDeformation(0.0F))
                .texOffs(22, 19).addBox(6.38F, -10.2F, 2.7F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(12, 19).addBox(6.18F, -10.7F, -1.5F, 1.0F, 3F, 3.0F, new CubeDeformation(0.0F))
                .texOffs(22, 19).addBox(6.38F, -10.2F, -1.0F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(30, 19).addBox(2.0F, -7.3F, 5.18F, 3.0F, 3.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(40, 19).addBox(2.5F, -6.8F, 5.38F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(30, 19).addBox(-5.0F, -7.3F, 5.18F, 3.0F, 3.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(40, 19).addBox(-4.5F, -6.8F, 5.38F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(30, 19).addBox(2.2F, -10.7F, 5.18F, 3.0F, 3F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(40, 19).addBox(2.7F, -10.2F, 5.38F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(30, 19).addBox(-5.2F, -10.7F, 5.18F, 3.0F, 3F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(40, 19).addBox(-4.7F, -10.2F, 5.38F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(30, 19).addBox(3.7F, -10.5F, -6.18F, 3.0F, 3.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(40, 19).addBox(4.2F, -10.0F, -6.38F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(30, 19).addBox(-6.7F, -10.5F, -6.18F, 3.0F, 3.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(40, 19).addBox(-6.2F, -10.0F, -6.38F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(30, 19).addBox(3.7F, -7.1F, -6.18F, 3.0F, 3.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(40, 19).addBox(4.2F, -6.6F, -6.38F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(30, 19).addBox(-6.7F, -7.1F, -6.18F, 3.0F, 3.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(40, 19).addBox(-6.2F, -6.6F, -6.38F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 24.0F, 0.0F));
        PartDefinition lid = partdefinition.addOrReplaceChild("lid", CubeListBuilder.create().texOffs(178, 0).addBox(-7.0F, -3.0F, -12.0F, 14.0F, 3.0F, 12.0F, new CubeDeformation(0.0F))
                .texOffs(72, 128).addBox(-4.0F, -2.0F, -14.0F, 8.0F, 5.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(94, 128).addBox(3.5F, -2.5F, -12.3F, 4.0F, 2.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(108, 128).addBox(-7.5F, -2.5F, -12.3F, 4.0F, 2.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(122, 128).addBox(4.0F, -2.0F, -12.45F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(132, 128).addBox(-7.0F, -2.0F, -12.45F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(232, 0).addBox(-4.0F, -3.0F, -12.25F, 8.0F, 1.0F, 3.0F, new CubeDeformation(0.0F))
                .texOffs(0, 19).addBox(0.5F, -3.7F, -11.8F, 3.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(0, 19).addBox(-3.5F, -3.7F, -11.8F, 3.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(48, 19).addBox(2.0F, -3.42F, -9.5F, 3.0F, 1.0F, 3.0F, new CubeDeformation(0.0F))
                .texOffs(62, 19).addBox(2.5F, -3.78F, -9.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(48, 19).addBox(-5.0F, -3.42F, -9.5F, 3.0F, 1.0F, 3.0F, new CubeDeformation(0.0F))
                .texOffs(62, 19).addBox(-4.5F, -3.78F, -9.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(48, 19).addBox(2.0F, -3.42F, -6.3F, 3.0F, 1.0F, 3.0F, new CubeDeformation(0.0F))
                .texOffs(62, 19).addBox(2.5F, -3.78F, -5.8F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(48, 19).addBox(-5.0F, -3.42F, -6.3F, 3.0F, 1.0F, 3.0F, new CubeDeformation(0.0F))
                .texOffs(62, 19).addBox(-4.5F, -3.78F, -5.8F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(48, 19).addBox(2.0F, -3.42F, -3.1F, 3.0F, 1.0F, 3F, new CubeDeformation(0.0F))
                .texOffs(62, 19).addBox(2.5F, -3.78F, -2.6F, 2.0F, 1.0F, 2F, new CubeDeformation(0.0F))
                .texOffs(48, 19).addBox(-5.0F, -3.42F, -3.1F, 3.0F, 1.0F, 3F, new CubeDeformation(0.0F))
                .texOffs(62, 19).addBox(-4.5F, -3.78F, -2.6F, 2.0F, 1.0F, 2F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 13.0F, 6.0F));
                base.addOrReplaceChild("tail", CubeListBuilder.create().texOffs(166, 0).addBox(-1.5F,-1F,-0.4F, 3.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(0F, -9F, 6F));
        return LayerDefinition.create(meshdefinition, 256, 256);
    }
    public void setAnimation(float open, double time) {
        float openness = 1.0F - (float)Math.pow(1.0F - open, 3);
        lid.xRot = -openness * (float)(Math.PI / 2);
        tail.yRot=.28F*(float)Math.sin(time*.32D)*open;
    }
    public void render(PoseStack pose, VertexConsumer consumer, int light, int overlay) {
        base.render(pose, consumer, light, overlay);
        lid.render(pose, consumer, light, overlay);
    }
}
