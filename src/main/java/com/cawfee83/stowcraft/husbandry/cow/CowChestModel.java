package com.cawfee83.stowcraft.husbandry.cow;

import com.cawfee83.stowcraft.Stowcraft;


import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.resources.ResourceLocation;

public final class CowChestModel {
    public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation(Stowcraft.MODID, "leather_satchel"), "main");
    private final ModelPart base, lid;
    private final ModelPart tail;
    public CowChestModel(ModelPart root) { base = root.getChild("base"); lid = root.getChild("lid"); tail = base.getChild("tail"); }
    public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();
        PartDefinition base = partdefinition.addOrReplaceChild("base", CubeListBuilder.create().texOffs(0, 0).addBox(3.0F, -3.0F, -5.0F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F))
                .texOffs(14, 0).addBox(-6.0F, -3.0F, -5.0F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F))
                .texOffs(28, 0).addBox(3.0F, -3.0F, 2.0F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F))
                .texOffs(42, 0).addBox(-6.0F, -3.0F, 2.0F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F))
                .texOffs(56, 0).addBox(-7.0F, -4.0F, -6.0F, 14.0F, 1.0F, 12.0F, new CubeDeformation(0.0F))
                .texOffs(110, 0).addBox(-7.0F, -11.0F, -6.0F, 14.0F, 7.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(142, 0).addBox(-7.0F, -11.0F, 5.0F, 14.0F, 7.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(174, 0).addBox(6.0F, -11.0F, -5.0F, 1.0F, 7.0F, 10.0F, new CubeDeformation(0.0F))
                .texOffs(198, 0).addBox(-7.0F, -11.0F, -5.0F, 1.0F, 7.0F, 10.0F, new CubeDeformation(0.0F))
                .texOffs(222, 0).addBox(-3.0F, -6.0F, -7.0F, 6.0F, 2.0F, 1.0F, new CubeDeformation(-0.15F))
                
                
                , PartPose.offset(0.0F, 24.0F, 0.0F));
        PartDefinition lid = partdefinition.addOrReplaceChild("lid", CubeListBuilder.create().texOffs(0, 19).addBox(-7.0F, -3.0F, -12.0F, 14.0F, 3.0F, 12.0F, new CubeDeformation(0.0F))
                .texOffs(54, 19).addBox(-3.5F, -1.0F, -14.0F, 7.0F, 3.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(74, 19).addBox(3.0F, -2.0F, -12.15F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(82, 19).addBox(-5.0F, -2.0F, -12.15F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(90, 19).addBox(5.0F, -2.5F, -11.8F, 3.0F, 2.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(102, 19).addBox(-8.0F, -2.5F, -11.8F, 3.0F, 2.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(114, 19).addBox(5.65F, -2.0F, -11.95F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(122, 19).addBox(-7.65F, -2.0F, -11.95F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(130, 19).addBox(4.0F, -4.0F, -10.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(140, 19).addBox(-6.0F, -4.0F, -10.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(150, 19).addBox(5.0F, -5.0F, -10.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(156, 19).addBox(-6.0F, -5.0F, -10.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 13.0F, 6.0F));
                base.addOrReplaceChild("tail", CubeListBuilder.create().texOffs(238, 0).addBox(-0.5F,-0.5F,0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.03F))
                .texOffs(244, 0).addBox(-0.5F,-0.5F,0.75F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(250, 0).addBox(-1F,3.5F,0.75F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.06F)), PartPose.offset(0F, -9.5F, 6F));
        return LayerDefinition.create(meshdefinition, 256, 256);
    }
    public void setAnimation(float open, double time) {
        float openness = 1.0F - (float)Math.pow(1.0F - open, 3);
        lid.xRot = -openness * (float)(Math.PI / 2);
        tail.zRot=.32F*(float)Math.sin(time*.28D)*open;
    }
    public void render(PoseStack pose, VertexConsumer consumer, int light, int overlay) {
        base.render(pose, consumer, light, overlay);
        lid.render(pose, consumer, light, overlay);
    }
}
