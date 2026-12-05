package com.cawfee83.stowcraft.husbandry.chicken;

import com.cawfee83.stowcraft.Stowcraft;


import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.resources.ResourceLocation;

public final class ChickenChestModel {
    public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation(Stowcraft.MODID, "chicken_chest"), "main");
    private final ModelPart base, lid;
    private final ModelPart rightWing, leftWing;
    public ChickenChestModel(ModelPart root) { base = root.getChild("base"); lid = root.getChild("lid"); rightWing = base.getChild("rightWing"); leftWing = base.getChild("leftWing"); }
    public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();
        PartDefinition base = partdefinition.addOrReplaceChild("base", CubeListBuilder.create().texOffs(0, 0).addBox(2.0F, -3.0F, -5.0F, 3.0F, 3.0F, 4.0F, new CubeDeformation(0.0F))
                .texOffs(16, 0).addBox(-5.0F, -3.0F, -5.0F, 3.0F, 3.0F, 4.0F, new CubeDeformation(0.0F))
                .texOffs(32, 0).addBox(-7.0F, -4.0F, -6.0F, 14.0F, 1.0F, 12.0F, new CubeDeformation(0.0F))
                .texOffs(86, 0).addBox(-7.0F, -11.0F, -6.0F, 14.0F, 7.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(118, 0).addBox(-7.0F, -11.0F, 5.0F, 14.0F, 7.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(150, 0).addBox(6.0F, -11.0F, -5.0F, 1.0F, 7.0F, 10.0F, new CubeDeformation(0.0F))
                .texOffs(174, 0).addBox(-7.0F, -11.0F, -5.0F, 1.0F, 7.0F, 10.0F, new CubeDeformation(0.0F))
                
                
                .texOffs(234, 0).addBox(-3.0F, -10.0F, 6.0F, 6.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(0, 19).addBox(-2.0F, -10.0F, 7.0F, 4.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(12, 19).addBox(-3.0F, -6.0F, -7.0F, 6.0F, 2.0F, 1.0F, new CubeDeformation(-0.15F)), PartPose.offset(0.0F, 24.0F, 0.0F));
        PartDefinition lid = partdefinition.addOrReplaceChild("lid", CubeListBuilder.create().texOffs(28, 19).addBox(-7.0F, -3.0F, -12.0F, 14.0F, 3.0F, 12.0F, new CubeDeformation(0.0F))
                .texOffs(82, 19).addBox(-2.0F, -1.0F, -14.0F, 4.0F, 2.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(96, 19).addBox(-1.0F, 1.0F, -13.0F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(104, 19).addBox(3.0F, -2.0F, -12.15F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(112, 19).addBox(-5.0F, -2.0F, -12.15F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(120, 19).addBox(-1.0F, -4.0F, -10.0F, 2.0F, 1.0F, 7.0F, new CubeDeformation(0.0F))
                .texOffs(140, 19).addBox(-1.0F, -5.0F, -10.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(150, 19).addBox(-1.0F, -5.0F, -7.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 13.0F, 6.0F));
                base.addOrReplaceChild("rightWing", CubeListBuilder.create().texOffs(198, 0).addBox(0F,0F,-3F, 1.0F, 5.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offset(7F, -10F, 0F));
                base.addOrReplaceChild("leftWing", CubeListBuilder.create().texOffs(216, 0).addBox(-1F,0F,-3F, 1.0F, 5.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offset(-7F, -10F, 0F));
        return LayerDefinition.create(meshdefinition, 256, 256);
    }
    public void setAnimation(float open, double time) {
        float openness = 1.0F - (float)Math.pow(1.0F - open, 3);
        lid.xRot = -openness * (float)(Math.PI / 2);
        float flap = (.24F + .22F*(float)Math.sin(time*.52D))*open;
        rightWing.zRot=-flap;
        leftWing.zRot=flap;
    }
    public void render(PoseStack pose, VertexConsumer consumer, int light, int overlay) {
        base.render(pose, consumer, light, overlay);
        lid.render(pose, consumer, light, overlay);
    }
}
