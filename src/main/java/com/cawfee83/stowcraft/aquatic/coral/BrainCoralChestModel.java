package com.cawfee83.stowcraft.aquatic.coral;

import com.cawfee83.stowcraft.Stowcraft;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.geom.*;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.resources.ResourceLocation;

public final class BrainCoralChestModel {
    public static final ModelLayerLocation LAYER_LOCATION=new ModelLayerLocation(new ResourceLocation(Stowcraft.MODID,"brain_coral_chest"),"main");
    private final ModelPart base,lid;
    public BrainCoralChestModel(ModelPart root){base=root.getChild("base");lid=root.getChild("lid");}
    public static LayerDefinition createBodyLayer(){
        MeshDefinition mesh=new MeshDefinition();PartDefinition root=mesh.getRoot();
        root.addOrReplaceChild("base",CubeListBuilder.create().texOffs(0, 0).addBox(-6.5F, -1.045F, -6.5F, 13.0F, 1F, 13.0F,new CubeDeformation(0F))
                .texOffs(54, 0).addBox(-6.05F, -2.82F, -5.95F, 12.0F, 2.0F, 12.0F,new CubeDeformation(0F))
                .texOffs(104, 0).addBox(-6.1F, -7.65F, -6.65F, 12.0F, 5.0F, 2.0F,new CubeDeformation(0F))
                .texOffs(134, 0).addBox(-6.15F, -7.68F, 4.65F, 12.0F, 5.0F, 2.0F,new CubeDeformation(0F))
                .texOffs(164, 0).addBox(4.65F, -7.63F, -4.95F, 2.0F, 5.0F, 10.0F,new CubeDeformation(0F))
                .texOffs(190, 0).addBox(-6.65F, -7.69F, -4.9F, 2.0F, 5.0F, 10.0F,new CubeDeformation(0F))
                .texOffs(216, 0).addBox(-5.1F, -3.75F, -4.891F, 10.0F, 1.0F, 10.0F,new CubeDeformation(0F))
                .texOffs(0, 17).addBox(4.95F, -6.1F, -6.8F, 2.0F, 5.0F, 2.0F,new CubeDeformation(0F))
                .texOffs(10, 17).addBox(-6.95F, -5.13F, -6.882F, 2.0F, 4.0F, 2.0F,new CubeDeformation(0F))
                .texOffs(20, 17).addBox(5.1F, -7.16F, 4.8F, 2.0F, 6.0F, 2.0F,new CubeDeformation(0F))
                .texOffs(30, 17).addBox(-6.8F, -6.19F, 4.85F, 2.0F, 5.0F, 2.0F,new CubeDeformation(0F))
                .texOffs(40, 17).addBox(-5.3F, -2.2F, -7.6F, 11.0F, 1F, 2.0F,new CubeDeformation(0F))
                .texOffs(68, 17).addBox(-4.5F, -5.2F, -7.76F, 9.0F, 2.0F, 1.0F,new CubeDeformation(0F))
                .texOffs(90, 17).addBox(-4.3F, -6.12F, -7.7F, 9.0F, 1.0F, 1.0F,new CubeDeformation(0F))
                .texOffs(112, 17).addBox(5.8F, -1.075F, -4.2F, 2.0F, 1.0F, 4.0F,new CubeDeformation(0F))
                .texOffs(126, 17).addBox(-7.8F, -1.089F, 0.1F, 2.0F, 1.0F, 4F,new CubeDeformation(0F))
                .texOffs(140, 17).addBox(-0.9F, -1.103F, 5.6F, 4.0F, 1.0F, 2.0F,new CubeDeformation(0F))
                .texOffs(154, 17).addBox(-4.8F, -1.117F, -7.7F, 3.0F, 1.0F, 2.0F,new CubeDeformation(0F))
                .texOffs(166, 17).addBox(5.55F, -7.05F, -3.4F, 2.0F, 4.0F, 7.0F,new CubeDeformation(0F))
                .texOffs(186, 17).addBox(6.85F, -7.12F, -3.15F, 1.0F, 4.0F, 1.0F,new CubeDeformation(0F))
                .texOffs(192, 17).addBox(6.85F, -6.165F, -0.15F, 1.0F, 3.0F, 1.0F,new CubeDeformation(0F))
                .texOffs(198, 17).addBox(6.85F, -6.21F, 2.85F, 1.0F, 3.0F, 1.0F,new CubeDeformation(0F))
                .texOffs(204, 17).addBox(6.82F, -5.1F, -2.5F, 1.0F, 1.0F, 3.0F,new CubeDeformation(0F))
                .texOffs(214, 17).addBox(-7.55F, -7.05F, -3.4F, 2.0F, 4.0F, 7.0F,new CubeDeformation(0F))
                .texOffs(234, 17).addBox(-7.85F, -7.12F, -3.15F, 1.0F, 4.0F, 1.0F,new CubeDeformation(0F))
                .texOffs(240, 17).addBox(-7.85F, -6.165F, -0.15F, 1.0F, 3.0F, 1.0F,new CubeDeformation(0F))
                .texOffs(246, 17).addBox(-7.85F, -6.21F, 2.85F, 1.0F, 3.0F, 1.0F,new CubeDeformation(0F))
                .texOffs(0, 30).addBox(-7.82F, -5.1F, -2.5F, 1.0F, 1.0F, 3.0F,new CubeDeformation(0F))
                .texOffs(10, 30).addBox(4.9F, -6.109F, -7.4F, 2.0F, 4.0F, 2.0F,new CubeDeformation(0F))
                .texOffs(20, 30).addBox(-6.959F, -6.209F, -7.35F, 2.0F, 4F, 2.0F,new CubeDeformation(0F))
                .texOffs(30, 30).addBox(-2.9F, -6.9F, 5.7F, 6.0F, 4.0F, 2.0F,new CubeDeformation(0F)),PartPose.offset(0.0F, 24.0F, 0.0F));
        root.addOrReplaceChild("lid",CubeListBuilder.create().texOffs(48, 30).addBox(-6.45F, -2.06F, -12.05F, 13.0F, 2F, 11.0F,new CubeDeformation(0F))
                .texOffs(98, 30).addBox(-5.47F, -2.08F, -13.1F, 11.0F, 2F, 13.0F,new CubeDeformation(0F))
                .texOffs(148, 30).addBox(-6.1F, -3.72F, -11.4F, 12.0F, 2.0F, 10.0F,new CubeDeformation(0F))
                .texOffs(194, 30).addBox(-5.2F, -3.74F, -12.5F, 10.0F, 2.0F, 12.0F,new CubeDeformation(0F))
                .texOffs(0, 47).addBox(-5.05F, -5.4F, -10.48F, 10.0F, 2.0F, 8.0F,new CubeDeformation(0F))
                .texOffs(38, 47).addBox(-4.1F, -5.42F, -11.45F, 8.0F, 2.0F, 10.0F,new CubeDeformation(0F))
                .texOffs(76, 47).addBox(-4.05F, -6.05F, -10.43F, 8.0F, 1.0F, 8.0F,new CubeDeformation(0F))
                .texOffs(110, 47).addBox(-4.4F, -1.01F, -11.0F, 9.0F, 1F, 9.0F,new CubeDeformation(0F))
                .texOffs(148, 47).addBox(2.4F, -6.987F, -10.0F, 1.0F, 1.0F, 5.0F,new CubeDeformation(0F))
                .texOffs(162, 47).addBox(0.391F, -6.994F, -5.991F, 3.0F, 1.0F, 1F,new CubeDeformation(0F))
                .texOffs(172, 47).addBox(0.4F, -7.001F, -6.0F, 1F, 1.0F, 3.0F,new CubeDeformation(0F))
                .texOffs(182, 47).addBox(0.391F, -7.008F, -3.991F, 3.0F, 1.0F, 1.0F,new CubeDeformation(0F))
                .texOffs(192, 47).addBox(-3.6F, -7.014F, -9.9F, 5.0F, 1.0F, 1.0F,new CubeDeformation(0F))
                .texOffs(206, 47).addBox(-3.609F, -7.021F, -9.891F, 1.0F, 1.0F, 3.0F,new CubeDeformation(0F))
                .texOffs(216, 47).addBox(-3.6F, -7.028F, -7.9F, 3.0F, 1.0F, 1F,new CubeDeformation(0F))
                .texOffs(226, 47).addBox(-1.609F, -7.035F, -7.891F, 1.0F, 1.0F, 4.0F,new CubeDeformation(0F))
                .texOffs(238, 47).addBox(-4.6F, -7.042F, -4.9F, 4F, 1.0F, 1.0F,new CubeDeformation(0F))
                .texOffs(0, 61).addBox(-4.609F, -7.049F, -4.891F, 1.0F, 1.0F, 3.0F,new CubeDeformation(0F))
                .texOffs(10, 61).addBox(-2.65F, -7.041F, -2.95F, 4.0F, 1.0F, 1.0F,new CubeDeformation(0F))
                .texOffs(22, 61).addBox(-2.659F, -7.048F, -3.941F, 1F, 1.0F, 2.0F,new CubeDeformation(0F))
                .texOffs(30, 61).addBox(4.791F, -4.3F, -10.1F, 1.0F, 1.0F, 7.0F,new CubeDeformation(0F))
                .texOffs(48, 61).addBox(3.8F, -4.36F, -10.091F, 2.0F, 1.0F, 1.0F,new CubeDeformation(0F))
                .texOffs(56, 61).addBox(5.8F, -3.9F, -6.15F, 1.0F, 2.0F, 3.0F,new CubeDeformation(0F))
                .texOffs(66, 61).addBox(-5.8F, -4.3F, -10.1F, 1.0F, 1.0F, 7.0F,new CubeDeformation(0F))
                .texOffs(84, 61).addBox(-5.809F, -4.36F, -10.091F, 2.0F, 1.0F, 1.0F,new CubeDeformation(0F))
                .texOffs(92, 61).addBox(-6.809F, -3.9F, -6.15F, 1.0F, 2.0F, 3.0F,new CubeDeformation(0F))
                .texOffs(102, 61).addBox(-0.25F, -4.35F, -12.3F, 4.0F, 1.0F, 1.0F,new CubeDeformation(0F))
                .texOffs(114, 61).addBox(-4.25F, -4.374F, -12.3F, 3.0F, 1.0F, 1.0F,new CubeDeformation(0F))
                .texOffs(124, 61).addBox(0.7F, -4.398F, -1.7F, 3.0F, 1.0F, 1.0F,new CubeDeformation(0F))
                .texOffs(134, 61).addBox(-4.45F, -4.422F, -1.7F, 4.0F, 1.0F, 1.0F,new CubeDeformation(0F))
                .texOffs(146, 61).addBox(2.2F, -2.63F, -13.3F, 3.0F, 1.0F, 1.0F,new CubeDeformation(0F))
                .texOffs(156, 61).addBox(-4.5F, -2.66F, -13.28F, 4.0F, 1.0F, 1.0F,new CubeDeformation(0F)),PartPose.offset(0.0F, 16.2F, 6.5F));
        return LayerDefinition.create(mesh,256,128);
    }
    public void setOpenness(float t){lid.xRot=-(1F-(float)Math.pow(1F-t,3))*(float)Math.toRadians(85);}
    public void render(PoseStack pose,VertexConsumer v,int light,int overlay){base.render(pose,v,light,overlay);lid.render(pose,v,light,overlay);}
}
