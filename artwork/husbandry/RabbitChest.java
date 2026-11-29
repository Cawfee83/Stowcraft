package com.cawfee83.stowcraft.husbandry.rabbit;
import com.cawfee83.stowcraft.Stowcraft;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.geom.*;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.resources.ResourceLocation;
public final class RabbitChestModel {
    public static final ModelLayerLocation LAYER_LOCATION=new ModelLayerLocation(new ResourceLocation(Stowcraft.MODID,"rabbit_chest"),"main");
    private final ModelPart base,lid,leftEar,rightEar,nose;
    public RabbitChestModel(ModelPart root){base=root.getChild("base");lid=root.getChild("lid");leftEar=lid.getChild("ear_left");rightEar=lid.getChild("ear_right");nose=lid.getChild("nose");}
    public static LayerDefinition createBodyLayer(){
        MeshDefinition mesh=new MeshDefinition();PartDefinition root=mesh.getRoot();
        root.addOrReplaceChild("base",CubeListBuilder.create().texOffs(0, 0).addBox(5.4F, -6.15F, -8.8F, 4F, 6F, 4F,new CubeDeformation(0F))
                .texOffs(18, 0).addBox(5.48F, -2.09F, -10.1F, 4F, 2F, 6F,new CubeDeformation(0F))
                .texOffs(40, 0).addBox(6.3F, -4.11F, -1.5F, 6F, 4F, 12F,new CubeDeformation(0F))
                .texOffs(78, 0).addBox(6.5F, -13.48F, 2F, 6F, 10F, 8F,new CubeDeformation(0F))
                .texOffs(108, 0).addBox(-9.4F, -6.188F, -8.8F, 4F, 6F, 4F,new CubeDeformation(0F))
                .texOffs(126, 0).addBox(-9.32F, -2.124F, -10.1F, 4F, 2F, 6F,new CubeDeformation(0F))
                .texOffs(148, 0).addBox(-12.3F, -4.156F, -1.5F, 6F, 4F, 12F,new CubeDeformation(0F))
                .texOffs(186, 0).addBox(-12.5F, -13.522F, 2F, 6F, 10F, 8F,new CubeDeformation(0F))
                .texOffs(0, 20).addBox(-11.2F, -7.2F, -9.2F, 22F, 2F, 20F,new CubeDeformation(0F))
                .texOffs(86, 20).addBox(-11F, -16.64F, -9.6F, 22F, 10F, 2F,new CubeDeformation(0F))
                .texOffs(136, 20).addBox(-11.04F, -16.68F, 8.4F, 22F, 10F, 2F,new CubeDeformation(0F))
                .texOffs(186, 20).addBox(8.982F, -16.72F, -7.7F, 2F, 10F, 16F,new CubeDeformation(0F))
                .texOffs(0, 48).addBox(-11.018F, -16.76F, -7.66F, 2F, 10F, 16F,new CubeDeformation(0F))
                .texOffs(38, 48).addBox(-9.1F, -8.98F, -7.582F, 18F, 2F, 16F,new CubeDeformation(0F))
                .texOffs(108, 48).addBox(-7F, -15.6F, -10.74F, 14F, 8F, 2F,new CubeDeformation(0F))
                .texOffs(142, 48).addBox(-7.018F, -12.9F, -11.68F, 14F, 4F, 2F,new CubeDeformation(0F))
                .texOffs(176, 48).addBox(-3F, -11.4F, 9.52F, 6F, 4F, 4F,new CubeDeformation(0F))
                .texOffs(198, 48).addBox(-1.9F, -12.14F, 11.04F, 4F, 4F, 4F,new CubeDeformation(0F)),PartPose.offset(0F, 48F, 0F));
        PartDefinition lidPart = root.addOrReplaceChild("lid",CubeListBuilder.create().texOffs(0, 76).addBox(-11F, -6.18F, -20F, 22F, 6F, 20F,new CubeDeformation(0F))
                .texOffs(86, 76).addBox(-7F, -8.4F, -22.6F, 14F, 8F, 8F,new CubeDeformation(0F))
                .texOffs(132, 76).addBox(5.6F, -4.66F, -21.44F, 2F, 4F, 4F,new CubeDeformation(0F))
                .texOffs(146, 76).addBox(-7.6F, -4.72F, -21.38F, 2F, 4F, 4F,new CubeDeformation(0F))
                .texOffs(160, 76).addBox(-4F, -4.8F, -23.7F, 8F, 4F, 2F,new CubeDeformation(0F)),PartPose.offset(0F, 31.1F, 10.4F));
        lidPart.addOrReplaceChild("ear_left",CubeListBuilder.create().texOffs(192, 76).addBox(-2F, -1.78F, -1F, 4F, 2F, 4F,new CubeDeformation(0F))
                .texOffs(210, 76).addBox(-2.08F, -7.32F, -0.86F, 4F, 6F, 2F,new CubeDeformation(0F))
                .texOffs(224, 76).addBox(-1.1F, -5.9F, -1.04F, 2F, 4F, 2F,new CubeDeformation(0F)),PartPose.offset(3.7F, -7.3F, -18.7F));
        lidPart.addOrReplaceChild("ear_right",CubeListBuilder.create().texOffs(234, 76).addBox(-2F, -1.78F, -1F, 4F, 2F, 4F,new CubeDeformation(0F))
                .texOffs(0, 104).addBox(-2.08F, -7.32F, -0.86F, 4F, 6F, 2F,new CubeDeformation(0F))
                .texOffs(14, 104).addBox(-1.1F, -5.9F, -1.04F, 2F, 4F, 2F,new CubeDeformation(0F)),PartPose.offset(-3.7F, -7.3F, -18.7F));
        lidPart.addOrReplaceChild("nose",CubeListBuilder.create().texOffs(182, 76).addBox(-1F, -1.54F, -1.08F, 2F, 2F, 2F,new CubeDeformation(0F)),PartPose.offset(0F, -4.2F, -23F));
        return LayerDefinition.create(mesh,256,256);
    }
    public void setAnimation(float open,double time){
        lid.xRot=-(1F-(float)Math.pow(1F-open,3))*(float)Math.toRadians(85);
        leftEar.zRot=.09F*(float)Math.sin(time*.18D)*open;
        rightEar.zRot=.11F*(float)Math.sin(time*.18D+1.4D)*open;
        leftEar.xRot=.08F*(float)Math.sin(time*.29D)*open;
        rightEar.xRot=.07F*(float)Math.sin(time*.24D+2D)*open;
        nose.xRot=.06F*(float)Math.sin(time*.7D)*open;
    }
    public void render(PoseStack pose,VertexConsumer v,int light,int overlay){
        pose.pushPose();pose.scale(.5F,.5F,.5F);
        base.render(pose,v,light,overlay);lid.render(pose,v,light,overlay);pose.popPose();
    }
}
