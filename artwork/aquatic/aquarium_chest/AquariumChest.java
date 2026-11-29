package com.cawfee83.stowcraft.aquatic.aquarium;

import com.cawfee83.stowcraft.Stowcraft;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.geom.*;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.resources.ResourceLocation;

public final class AquariumChestModel {
    public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation(Stowcraft.MODID, "aquarium_chest"), "main");
    private final ModelPart frameBase, frameLid, glassBase, glassLid, water, bubble;
    public AquariumChestModel(ModelPart root) {
        frameBase=root.getChild("frame_base"); frameLid=root.getChild("frame_lid");
        glassBase=root.getChild("glass_base"); glassLid=root.getChild("glass_lid");
        water=root.getChild("water"); bubble=root.getChild("bubble");
    }
    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh=new MeshDefinition();
        PartDefinition root=mesh.getRoot();
        root.addOrReplaceChild("frame_base", CubeListBuilder.create().texOffs(0, 0).addBox(-7.8F, -2.035F, -7.8F, 15.6F, 2.0F, 15.6F, new CubeDeformation(0.0F))
                .texOffs(62, 0).addBox(-6.55F, -3.02F, -6.55F, 13.1F, 1.0F, 13.1F, new CubeDeformation(0.0F))
                .texOffs(116, 0).addBox(6.783F, -13.98F, -7.783F, 1.0F, 12.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(122, 0).addBox(6.783F, -13.98F, 6.7F, 1.0F, 12.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(128, 0).addBox(-7.7F, -13.98F, -7.783F, 1.0F, 12.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(134, 0).addBox(-7.7F, -13.98F, 6.7F, 1.0F, 12.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(140, 0).addBox(-6.85F, -3.1F, -7.8F, 13.65F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(170, 0).addBox(-6.85F, -3.13F, 6.8F, 13.65F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(200, 0).addBox(6.766F, -3.16F, -6.766F, 1.0F, 1.0F, 13.65F, new CubeDeformation(0.0F))
                .texOffs(0, 19).addBox(-7.8F, -3.19F, -6.766F, 1.0F, 1.0F, 13.65F, new CubeDeformation(0.0F))
                .texOffs(30, 19).addBox(-6.85F, -14.1F, -7.8F, 13.65F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(60, 19).addBox(-6.85F, -14.13F, 6.8F, 13.65F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(90, 19).addBox(6.766F, -14.16F, -6.766F, 1.0F, 1.0F, 13.65F, new CubeDeformation(0.0F))
                .texOffs(120, 19).addBox(-7.8F, -14.19F, -6.766F, 1.0F, 1.0F, 13.65F, new CubeDeformation(0.0F))
                .texOffs(150, 19).addBox(-4.5F, -2.25F, -7.94F, 9.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(250, 35).addBox(4.7F, -6.03F, 3.8F, 1.0F, 3F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(0, 61).addBox(5.55F, -5.6F, 3.85F, 1.0F, 1.0F, 1F, new CubeDeformation(0.0F))
                .texOffs(6, 61).addBox(3.8F, -5.15F, 3.9F, 1.0F, 1.0F, 1F, new CubeDeformation(0.0F))
                .texOffs(12, 61).addBox(4.8F, -6.85F, 3.75F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(18, 61).addBox(-6.65F, -4.07F, 4.55F, 2.0F, 1F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(26, 61).addBox(-6.417F, -5.95F, 4.62F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(32, 61).addBox(-5.9F, -6.04F, -5.15F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(38, 61).addBox(-4.85F, -5.08F, -5.35F, 1F, 2.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(44, 61).addBox(-6.3F, -5.12F, -4.1F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(50, 61).addBox(3.55F, -4.05F, -4.65F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 24.0F, 0.0F));
        root.addOrReplaceChild("frame_lid", CubeListBuilder.create().texOffs(60, 35).addBox(-7.8F, -1.05F, -14.8F, 15.6F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(94, 35).addBox(-7.8F, -1.08F, -0.2F, 15.6F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(128, 35).addBox(6.783F, -1.11F, -13.75F, 1.0F, 1.0F, 13.6F, new CubeDeformation(0.0F))
                .texOffs(158, 35).addBox(-7.817F, -1.14F, -13.75F, 1.0F, 1.0F, 13.6F, new CubeDeformation(0.0F))
                .texOffs(242, 35).addBox(-1.0F, -1.2F, -14.92F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 9.8F, 7.0F));
        root.addOrReplaceChild("glass_base", CubeListBuilder.create().texOffs(172, 19).addBox(-6.867F, -14.03F, -7.4F, 13.68F, 11.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(202, 19).addBox(-6.867F, -14.05F, 6.4F, 13.68F, 11.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(0, 35).addBox(6.4F, -14.07F, -6.75F, 1.0F, 11.0F, 13.52F, new CubeDeformation(0.0F))
                .texOffs(30, 35).addBox(-7.4F, -14.09F, -6.75F, 1.0F, 11.0F, 13.52F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 24.0F, 0.0F));
        root.addOrReplaceChild("glass_lid", CubeListBuilder.create().texOffs(188, 35).addBox(-6.75F, -1.22F, -13.75F, 13.5F, 1.0F, 13.5F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 9.8F, 7.0F));
        root.addOrReplaceChild("water", CubeListBuilder.create().texOffs(60, 61).addBox(-5.7F, -13.02F, -6.3F, 12.0F, 0.12F, 12.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 24.0F, 0.0F));
        root.addOrReplaceChild("bubble", CubeListBuilder.create().texOffs(110, 61).addBox(-0.55F, -0.55F, -0.45F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));
        return LayerDefinition.create(mesh,256,256);
    }
    public void setOpenness(float t) {
        float angle=-(1F-(float)Math.pow(1F-t,3))*(float)(Math.PI/2);
        frameLid.xRot=angle; glassLid.xRot=angle;
    }
    public void renderFrame(PoseStack pose,VertexConsumer v,int light,int overlay) {frameBase.render(pose,v,light,overlay);frameLid.render(pose,v,light,overlay);}
    public void renderGlass(PoseStack pose,VertexConsumer v,int light,int overlay) {glassBase.render(pose,v,light,overlay);glassLid.render(pose,v,light,overlay);water.render(pose,v,light,overlay);}
    public void renderBubble(PoseStack pose,VertexConsumer v,int light,int overlay) {bubble.render(pose,v,light,overlay);}
}
