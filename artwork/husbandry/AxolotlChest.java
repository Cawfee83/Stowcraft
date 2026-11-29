package com.cawfee83.stowcraft.husbandry.axolotl;
import com.cawfee83.stowcraft.Stowcraft;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.geom.*;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.resources.ResourceLocation;
public final class AxolotlChestModel {
    public static final ModelLayerLocation LAYER_LOCATION=new ModelLayerLocation(new ResourceLocation(Stowcraft.MODID,"axolotl_chest"),"main");
    private final ModelPart base,lid,leftGill,rightGill,tail;
    public AxolotlChestModel(ModelPart root){base=root.getChild("base");lid=root.getChild("lid");leftGill=lid.getChild("gill_left");rightGill=lid.getChild("gill_right");tail=root.getChild("tail");}
    public static LayerDefinition createBodyLayer(){
        MeshDefinition mesh=new MeshDefinition();PartDefinition root=mesh.getRoot();
        root.addOrReplaceChild("base",CubeListBuilder.create().texOffs(0, 0).addBox(7F, -6.16F, -8.4F, 4F, 6F, 4F,new CubeDeformation(0F))
                .texOffs(18, 0).addBox(5.7F, -2.11F, -9.8F, 6F, 2F, 6F,new CubeDeformation(0F))
                .texOffs(44, 0).addBox(-11F, -6.186F, -8.4F, 4F, 6F, 4F,new CubeDeformation(0F))
                .texOffs(62, 0).addBox(-12.3F, -2.148F, -9.8F, 6F, 2F, 6F,new CubeDeformation(0F))
                .texOffs(88, 0).addBox(7F, -6.212F, 4.6F, 4F, 6F, 4F,new CubeDeformation(0F))
                .texOffs(106, 0).addBox(5.7F, -2.186F, 3.2F, 6F, 2F, 6F,new CubeDeformation(0F))
                .texOffs(132, 0).addBox(-11F, -6.238F, 4.6F, 4F, 6F, 4F,new CubeDeformation(0F))
                .texOffs(150, 0).addBox(-12.3F, -2.224F, 3.2F, 6F, 2F, 6F,new CubeDeformation(0F))
                .texOffs(0, 12).addBox(-10.7F, -7.3F, -9.9F, 22F, 2F, 20F,new CubeDeformation(0F))
                .texOffs(86, 12).addBox(-10.6F, -16.9F, -10F, 22F, 10F, 2F,new CubeDeformation(0F))
                .texOffs(136, 12).addBox(-10.64F, -16.94F, 8.118F, 22F, 10F, 2F,new CubeDeformation(0F))
                .texOffs(186, 12).addBox(9.44F, -16.98F, -8.04F, 2F, 10F, 16F,new CubeDeformation(0F))
                .texOffs(0, 40).addBox(-10.64F, -17.02F, -7.982F, 2F, 10F, 16F,new CubeDeformation(0F))
                .texOffs(38, 40).addBox(-8.7F, -9.1F, -7.9F, 18F, 2F, 16F,new CubeDeformation(0F))
                .texOffs(108, 40).addBox(-9.2F, -15.6F, -11.1F, 18F, 8F, 2F,new CubeDeformation(0F))
                .texOffs(150, 40).addBox(-7F, -13F, -12.12F, 14F, 4F, 2F,new CubeDeformation(0F)),PartPose.offset(0F, 48F, 0F));
        PartDefinition lidPart = root.addOrReplaceChild("lid",CubeListBuilder.create().texOffs(0, 68).addBox(-10.6F, -6.12F, -20.1F, 22F, 6F, 20F,new CubeDeformation(0F))
                .texOffs(86, 68).addBox(-8.8F, -7.9F, -24.2F, 18F, 8F, 8F,new CubeDeformation(0F))
                .texOffs(140, 68).addBox(-7.5F, -1.86F, -25F, 16F, 2F, 2F,new CubeDeformation(0F))
                .texOffs(178, 68).addBox(-1F, -7.74F, -12.4F, 2F, 2F, 12F,new CubeDeformation(0F)),PartPose.offset(0F, 30.9F, 10.1F));
        lidPart.addOrReplaceChild("gill_left",CubeListBuilder.create().texOffs(208, 68).addBox(-0.7F, 1.8F, -1.7F, 4F, 2F, 2F,new CubeDeformation(0F))
                .texOffs(222, 68).addBox(4.2F, -0.54F, -2.6F, 2F, 4F, 4F,new CubeDeformation(0F))
                .texOffs(236, 68).addBox(4.54F, 0.9F, -1.94F, 2F, 2F, 2F,new CubeDeformation(0F))
                .texOffs(0, 96).addBox(-0.7F, -1.1F, -0.5F, 4F, 2F, 2F,new CubeDeformation(0F))
                .texOffs(14, 96).addBox(4.182F, -3.44F, -1.4F, 2F, 4F, 4F,new CubeDeformation(0F))
                .texOffs(28, 96).addBox(4.54F, -2F, -0.74F, 2F, 2F, 2F,new CubeDeformation(0F))
                .texOffs(38, 96).addBox(-0.7F, -4F, 0.7F, 4F, 2F, 2F,new CubeDeformation(0F))
                .texOffs(52, 96).addBox(4.2F, -6.34F, -0.2F, 2F, 4F, 4F,new CubeDeformation(0F))
                .texOffs(66, 96).addBox(4.54F, -4.9F, 0.46F, 2F, 2F, 2F,new CubeDeformation(0F)),PartPose.offset(9.1F, -4.9F, -20.1F));
        lidPart.addOrReplaceChild("gill_right",CubeListBuilder.create().texOffs(76, 96).addBox(-3.7F, 1.764F, -1.7F, 4F, 2F, 2F,new CubeDeformation(0F))
                .texOffs(90, 96).addBox(-5.4F, -0.54F, -2.6F, 2F, 4F, 4F,new CubeDeformation(0F))
                .texOffs(104, 96).addBox(-6.74F, 0.9F, -1.94F, 2F, 2F, 2F,new CubeDeformation(0F))
                .texOffs(114, 96).addBox(-3.7F, -1.136F, -0.5F, 4F, 2F, 2F,new CubeDeformation(0F))
                .texOffs(128, 96).addBox(-5.418F, -3.44F, -1.4F, 2F, 4F, 4F,new CubeDeformation(0F))
                .texOffs(142, 96).addBox(-6.74F, -2F, -0.74F, 2F, 2F, 2F,new CubeDeformation(0F))
                .texOffs(152, 96).addBox(-3.7F, -4.036F, 0.7F, 4F, 2F, 2F,new CubeDeformation(0F))
                .texOffs(166, 96).addBox(-5.4F, -6.34F, -0.2F, 2F, 4F, 4F,new CubeDeformation(0F))
                .texOffs(180, 96).addBox(-6.74F, -4.9F, 0.46F, 2F, 2F, 2F,new CubeDeformation(0F)),PartPose.offset(-8.7F, -4.9F, -20.1F));
        root.addOrReplaceChild("tail",CubeListBuilder.create().texOffs(190, 96).addBox(-3.1F, -2.2F, -0.3F, 6F, 4F, 4F,new CubeDeformation(0F))
                .texOffs(212, 96).addBox(-2.1F, -2.6F, 2.4F, 4F, 4F, 2F,new CubeDeformation(0F))
                .texOffs(226, 96).addBox(-1.04F, -2.96F, 4F, 2F, 4F, 2F,new CubeDeformation(0F))
                .texOffs(236, 96).addBox(-1.28F, -4.5F, 1.6F, 2F, 8F, 4F,new CubeDeformation(0F))
                .texOffs(0, 110).addBox(-1.32F, -3.64F, 4.2F, 2F, 6F, 2F,new CubeDeformation(0F)),PartPose.offset(0F, 38F, 9.5F));
        return LayerDefinition.create(mesh,256,256);
    }
    public void setAnimation(float open,double time){
        lid.xRot=-(1F-(float)Math.pow(1F-open,3))*(float)Math.toRadians(85);
        leftGill.yRot=.10F*(float)Math.sin(time*.23D)*open;
        rightGill.yRot=-.10F*(float)Math.sin(time*.23D+0.6D)*open;
        tail.yRot=.26F*(float)Math.sin(time*.28D)*open;
    }
    public void render(PoseStack pose,VertexConsumer v,int light,int overlay){
        pose.pushPose();pose.scale(.5F,.5F,.5F);
        base.render(pose,v,light,overlay);lid.render(pose,v,light,overlay);tail.render(pose,v,light,overlay);pose.popPose();
    }
}
