package com.cawfee83.stowcraft.aquatic.coral;

import com.cawfee83.stowcraft.Stowcraft;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.geom.*;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.resources.ResourceLocation;

public final class TubeCoralChestModel {
    public static final ModelLayerLocation LAYER_LOCATION=new ModelLayerLocation(new ResourceLocation(Stowcraft.MODID,"tube_coral_chest"),"main");
    private final ModelPart base,lid;
    public TubeCoralChestModel(ModelPart root){base=root.getChild("base");lid=root.getChild("lid");}
    public static LayerDefinition createBodyLayer(){
        MeshDefinition mesh=new MeshDefinition();PartDefinition root=mesh.getRoot();
        root.addOrReplaceChild("base",CubeListBuilder.create().texOffs(0, 0).addBox(-6.5F, -1.045F, -6.5F, 13.0F, 1F, 13.0F,new CubeDeformation(0F))
                .texOffs(54, 0).addBox(-5.9F, -2.83F, -6.1F, 12.0F, 2.0F, 12.0F,new CubeDeformation(0F))
                .texOffs(104, 0).addBox(-5.909F, -7.65F, -6.75F, 12.0F, 5.0F, 2.0F,new CubeDeformation(0F))
                .texOffs(134, 0).addBox(-5.95F, -7.67F, 4.65F, 12.0F, 5.0F, 2.0F,new CubeDeformation(0F))
                .texOffs(164, 0).addBox(4.7F, -7.63F, -4.8F, 2.0F, 5.0F, 10.0F,new CubeDeformation(0F))
                .texOffs(190, 0).addBox(-6.7F, -7.69F, -4.741F, 2.0F, 5.0F, 10.0F,new CubeDeformation(0F))
                .texOffs(216, 0).addBox(-5.1F, -3.72F, -4.85F, 10.0F, 1.0F, 10.0F,new CubeDeformation(0F))
                .texOffs(0, 17).addBox(4.95F, -6.1F, -6.791F, 2.0F, 5.0F, 2.0F,new CubeDeformation(0F))
                .texOffs(10, 17).addBox(-6.95F, -5.13F, -6.9F, 2.0F, 4.0F, 2.0F,new CubeDeformation(0F))
                .texOffs(20, 17).addBox(5.1F, -7.16F, 4.8F, 2.0F, 6.0F, 2.0F,new CubeDeformation(0F))
                .texOffs(30, 17).addBox(-6.8F, -6.19F, 4.85F, 2.0F, 5.0F, 2.0F,new CubeDeformation(0F))
                .texOffs(40, 17).addBox(-5.3F, -2.2F, -7.6F, 11.0F, 1F, 2.0F,new CubeDeformation(0F))
                .texOffs(68, 17).addBox(-4.5F, -5.2F, -7.76F, 9.0F, 2.0F, 1.0F,new CubeDeformation(0F))
                .texOffs(90, 17).addBox(-4.3F, -6.12F, -7.7F, 9.0F, 1.0F, 1.0F,new CubeDeformation(0F))
                .texOffs(112, 17).addBox(5.8F, -1.075F, -4.2F, 2.0F, 1.0F, 4.0F,new CubeDeformation(0F))
                .texOffs(126, 17).addBox(-7.8F, -1.089F, 0.1F, 2.0F, 1.0F, 4F,new CubeDeformation(0F))
                .texOffs(140, 17).addBox(-0.9F, -1.103F, 5.6F, 4.0F, 1.0F, 2.0F,new CubeDeformation(0F))
                .texOffs(154, 17).addBox(-4.8F, -1.117F, -7.7F, 3.0F, 1.0F, 2.0F,new CubeDeformation(0F))
                .texOffs(152, 48).addBox(4.65F, -5.75F, -4.5F, 3.0F, 4.0F, 1.0F,new CubeDeformation(0F))
                .texOffs(162, 48).addBox(4.636F, -5.773F, -2.5F, 3.0F, 4.0F, 1.0F,new CubeDeformation(0F))
                .texOffs(172, 48).addBox(6.668F, -5.761F, -3.535F, 1.0F, 4.0F, 1.0F,new CubeDeformation(0F))
                .texOffs(178, 48).addBox(4.628F, -5.738F, -3.467F, 1.0F, 4.0F, 1.0F,new CubeDeformation(0F))
                .texOffs(184, 48).addBox(4.93F, -2.52F, -3.77F, 2.0F, 1.0F, 2.0F,new CubeDeformation(0F))
                .texOffs(194, 48).addBox(-7.6F, -5.85F, -6.891F, 3.0F, 4F, 1.0F,new CubeDeformation(0F))
                .texOffs(204, 48).addBox(-7.614F, -5.873F, -4.891F, 3.0F, 4.0F, 1.0F,new CubeDeformation(0F))
                .texOffs(214, 48).addBox(-5.582F, -5.861F, -5.935F, 1.0F, 4.0F, 1.0F,new CubeDeformation(0F))
                .texOffs(220, 48).addBox(-7.622F, -5.838F, -5.867F, 1.0F, 4.0F, 1.0F,new CubeDeformation(0F))
                .texOffs(226, 48).addBox(-7.32F, -2.62F, -6.17F, 2.0F, 1.0F, 2.0F,new CubeDeformation(0F))
                .texOffs(236, 48).addBox(-7.65F, -6.91F, 4.55F, 3.0F, 5.0F, 1.0F,new CubeDeformation(0F))
                .texOffs(246, 48).addBox(-7.664F, -6.933F, 6.55F, 3.0F, 5.0F, 1.0F,new CubeDeformation(0F))
                .texOffs(0, 57).addBox(-5.632F, -6.921F, 5.515F, 1.0F, 5.0F, 1.0F,new CubeDeformation(0F))
                .texOffs(6, 57).addBox(-7.672F, -6.898F, 5.583F, 1.0F, 5.0F, 1.0F,new CubeDeformation(0F))
                .texOffs(12, 57).addBox(-7.37F, -2.68F, 5.28F, 2.0F, 1F, 2.0F,new CubeDeformation(0F))
                .texOffs(22, 57).addBox(5.4F, -1.9F, 1.4F, 2.0F, 1F, 2.0F,new CubeDeformation(0F))
                .texOffs(32, 57).addBox(-7.809F, -2.04F, 2.6F, 2.0F, 1.0F, 2F,new CubeDeformation(0F)),PartPose.offset(0.0F, 24.0F, 0.0F));
        root.addOrReplaceChild("lid",CubeListBuilder.create().texOffs(166, 17).addBox(-6.7F, -2.05F, -13.15F, 13.0F, 2.0F, 13.0F,new CubeDeformation(0F))
                .texOffs(0, 34).addBox(-5.6F, -2.78F, -11.85F, 11.0F, 1.0F, 11.0F,new CubeDeformation(0F))
                .texOffs(46, 34).addBox(-6.4F, -1.22F, -13.95F, 13.0F, 1.0F, 2.0F,new CubeDeformation(0F))
                .texOffs(78, 34).addBox(-6.5F, -1.24F, -0.85F, 13.0F, 1.0F, 1.0F,new CubeDeformation(0F))
                .texOffs(108, 34).addBox(6.2F, -1.26F, -12.0F, 1.0F, 1.0F, 11.0F,new CubeDeformation(0F))
                .texOffs(134, 34).addBox(-7.1F, -1.28F, -11.941F, 1.0F, 1.0F, 11.0F,new CubeDeformation(0F))
                .texOffs(160, 34).addBox(1.9F, -7.55F, -10.2F, 4.0F, 5.0F, 1.0F,new CubeDeformation(0F))
                .texOffs(172, 34).addBox(1.886F, -7.573F, -7.2F, 4.0F, 5.0F, 1.0F,new CubeDeformation(0F))
                .texOffs(184, 34).addBox(4.918F, -7.561F, -9.235F, 1.0F, 5.0F, 2.0F,new CubeDeformation(0F))
                .texOffs(192, 34).addBox(1.878F, -7.538F, -9.167F, 1F, 5.0F, 2F,new CubeDeformation(0F))
                .texOffs(200, 34).addBox(2.18F, -3.32F, -9.47F, 3F, 1.0F, 3.0F,new CubeDeformation(0F))
                .texOffs(214, 34).addBox(-3.2F, -6.58F, -12.2F, 4.0F, 4.0F, 1.0F,new CubeDeformation(0F))
                .texOffs(226, 34).addBox(-3.214F, -6.603F, -9.2F, 4.0F, 4.0F, 1F,new CubeDeformation(0F))
                .texOffs(238, 34).addBox(-0.182F, -6.591F, -11.235F, 1.0F, 4.0F, 2F,new CubeDeformation(0F))
                .texOffs(246, 34).addBox(-3.222F, -6.568F, -11.167F, 1.0F, 4.0F, 2.0F,new CubeDeformation(0F))
                .texOffs(0, 48).addBox(-2.92F, -3.35F, -11.47F, 3.0F, 1.0F, 3.0F,new CubeDeformation(0F))
                .texOffs(14, 48).addBox(-6.4F, -7.53F, -6.4F, 4.0F, 5.0F, 1.0F,new CubeDeformation(0F))
                .texOffs(26, 48).addBox(-6.414F, -7.553F, -3.4F, 4F, 5.0F, 1F,new CubeDeformation(0F))
                .texOffs(38, 48).addBox(-3.382F, -7.541F, -5.435F, 1.0F, 5.0F, 2.0F,new CubeDeformation(0F))
                .texOffs(46, 48).addBox(-6.422F, -7.518F, -5.367F, 1.0F, 5.0F, 2.0F,new CubeDeformation(0F))
                .texOffs(54, 48).addBox(-6.12F, -3.3F, -5.67F, 3.0F, 1.0F, 3.0F,new CubeDeformation(0F))
                .texOffs(68, 48).addBox(-0.6F, -5.59F, -4.7F, 3.0F, 3.0F, 1F,new CubeDeformation(0F))
                .texOffs(78, 48).addBox(-0.614F, -5.613F, -2.7F, 3.0F, 3.0F, 1.0F,new CubeDeformation(0F))
                .texOffs(88, 48).addBox(1.418F, -5.601F, -3.735F, 1F, 3.0F, 1.0F,new CubeDeformation(0F))
                .texOffs(94, 48).addBox(-0.622F, -5.578F, -3.667F, 1.0F, 3.0F, 1.0F,new CubeDeformation(0F))
                .texOffs(100, 48).addBox(-0.32F, -3.36F, -3.97F, 2.0F, 1.0F, 2F,new CubeDeformation(0F))
                .texOffs(110, 48).addBox(2.9F, -5.54F, -4.4F, 3F, 3.0F, 1.0F,new CubeDeformation(0F))
                .texOffs(120, 48).addBox(2.886F, -5.563F, -2.4F, 3.0F, 3.0F, 1.0F,new CubeDeformation(0F))
                .texOffs(130, 48).addBox(4.918F, -5.551F, -3.435F, 1.0F, 3.0F, 1F,new CubeDeformation(0F))
                .texOffs(136, 48).addBox(2.878F, -5.528F, -3.367F, 1.0F, 3.0F, 1.0F,new CubeDeformation(0F))
                .texOffs(142, 48).addBox(3.18F, -3.31F, -3.67F, 2F, 1.0F, 2.0F,new CubeDeformation(0F))
                .texOffs(42, 57).addBox(-4.4F, -1.03F, -11.0F, 9.0F, 1.0F, 9.0F,new CubeDeformation(0F)),PartPose.offset(0.0F, 16.2F, 6.5F));
        return LayerDefinition.create(mesh,256,256);
    }
    public void setOpenness(float t){lid.xRot=-(1F-(float)Math.pow(1F-t,3))*(float)Math.toRadians(85);}
    public void render(PoseStack pose,VertexConsumer v,int light,int overlay){base.render(pose,v,light,overlay);lid.render(pose,v,light,overlay);}
}
