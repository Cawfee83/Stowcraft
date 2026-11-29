package com.cawfee83.stowcraft.husbandry.frog;
import com.cawfee83.stowcraft.Stowcraft;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.geom.*;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.resources.ResourceLocation;
public final class FrogChestModel {
    public static final ModelLayerLocation LAYER_LOCATION=new ModelLayerLocation(new ResourceLocation(Stowcraft.MODID,"frog_chest"),"main");
    private final ModelPart base,lid,throat,tongue;
    private float throatPulse,tonguePulse;
    public FrogChestModel(ModelPart root){base=root.getChild("base");lid=root.getChild("lid");throat=root.getChild("throat");tongue=root.getChild("tongue");}
    public static LayerDefinition createBodyLayer(){
        MeshDefinition mesh=new MeshDefinition();PartDefinition root=mesh.getRoot();
        root.addOrReplaceChild("base",CubeListBuilder.create().texOffs(0, 0).addBox(-12F, -6.7F, -9.7F, 24F, 4F, 20F,new CubeDeformation(0F))
                .texOffs(90, 0).addBox(-12.018F, -16.26F, -10.2F, 24F, 10F, 2F,new CubeDeformation(0F))
                .texOffs(144, 0).addBox(-12.04F, -16.3F, 8.24F, 24F, 10F, 2F,new CubeDeformation(0F))
                .texOffs(198, 0).addBox(10.04F, -16.34F, -8.24F, 2F, 10F, 18F,new CubeDeformation(0F))
                .texOffs(0, 30).addBox(-12.058F, -16.38F, -8.182F, 2F, 10F, 18F,new CubeDeformation(0F))
                .texOffs(42, 30).addBox(-10.2F, -8.6F, -7.9F, 20F, 2F, 16F,new CubeDeformation(0F))
                .texOffs(116, 30).addBox(8.8F, -12.9F, 1.7F, 6F, 10F, 8F,new CubeDeformation(0F))
                .texOffs(146, 30).addBox(9.1F, -4.11F, -2.2F, 6F, 4F, 12F,new CubeDeformation(0F))
                .texOffs(184, 30).addBox(7.1F, -8.1F, -9.6F, 4F, 6F, 4F,new CubeDeformation(0F))
                .texOffs(202, 30).addBox(5.94F, -2.15F, -12.64F, 6F, 2F, 6F,new CubeDeformation(0F))
                .texOffs(228, 30).addBox(9.922F, -2.18F, -14F, 2F, 2F, 2F,new CubeDeformation(0F))
                .texOffs(238, 30).addBox(8.04F, -2.202F, -13.982F, 2F, 2F, 2F,new CubeDeformation(0F))
                .texOffs(248, 30).addBox(6.14F, -2.224F, -14F, 2F, 2F, 2F,new CubeDeformation(0F))
                .texOffs(0, 60).addBox(-14.8F, -12.936F, 1.7F, 6F, 10F, 8F,new CubeDeformation(0F))
                .texOffs(30, 60).addBox(-14.5F, -4.138F, -2.2F, 6F, 4F, 12F,new CubeDeformation(0F))
                .texOffs(68, 60).addBox(-11.1F, -8.142F, -9.6F, 4F, 6F, 4F,new CubeDeformation(0F))
                .texOffs(86, 60).addBox(-12.26F, -2.18F, -12.64F, 6F, 2F, 6F,new CubeDeformation(0F))
                .texOffs(112, 60).addBox(-8.278F, -2.208F, -14F, 2F, 2F, 2F,new CubeDeformation(0F))
                .texOffs(122, 60).addBox(-10.16F, -2.23F, -13.982F, 2F, 2F, 2F,new CubeDeformation(0F))
                .texOffs(132, 60).addBox(-12.06F, -2.252F, -14F, 2F, 2F, 2F,new CubeDeformation(0F))
                .texOffs(142, 60).addBox(-9.4F, -14.62F, -11.3F, 18F, 8F, 2F,new CubeDeformation(0F))
                .texOffs(184, 60).addBox(-7F, -13.3F, -12.14F, 14F, 4F, 2F,new CubeDeformation(0F))
                .texOffs(0, 80).addBox(-12.4F, -16.48F, -12.3F, 24F, 2F, 4F,new CubeDeformation(0F)),PartPose.offset(0F, 48F, 0F));
        root.addOrReplaceChild("lid",CubeListBuilder.create().texOffs(58, 80).addBox(-11.9F, -6.18F, -20.14F, 24F, 6F, 20F,new CubeDeformation(0F))
                .texOffs(148, 80).addBox(-11F, -6.28F, -22.48F, 22F, 6F, 8F,new CubeDeformation(0F))
                .texOffs(0, 108).addBox(-12.48F, -2.3F, -23.54F, 24F, 2F, 2F,new CubeDeformation(0F))
                .texOffs(54, 108).addBox(4.36F, -11.14F, -20.84F, 6F, 6F, 6F,new CubeDeformation(0F))
                .texOffs(80, 108).addBox(5.64F, -12.52F, -20F, 4F, 2F, 4F,new CubeDeformation(0F))
                .texOffs(98, 108).addBox(5.4F, -10.08F, -21.4F, 4F, 4F, 2F,new CubeDeformation(0F))
                .texOffs(112, 108).addBox(-10.36F, -11.192F, -20.84F, 6F, 6F, 6F,new CubeDeformation(0F))
                .texOffs(138, 108).addBox(-9.08F, -12.556F, -20F, 4F, 2F, 4F,new CubeDeformation(0F))
                .texOffs(156, 108).addBox(-9.32F, -10.126F, -21.4F, 4F, 4F, 2F,new CubeDeformation(0F))
                .texOffs(170, 108).addBox(3.8F, -7.66F, -7.94F, 4F, 2F, 4F,new CubeDeformation(0F))
                .texOffs(188, 108).addBox(-7.8F, -7.7F, -5.14F, 4F, 2F, 4F,new CubeDeformation(0F))
                .texOffs(206, 108).addBox(-1.1F, -7.74F, -9.54F, 2F, 2F, 2F,new CubeDeformation(0F)),PartPose.offset(0F, 31.44F, 10.24F));
        root.addOrReplaceChild("throat",CubeListBuilder.create().texOffs(218, 60).addBox(-5F, -1.94F, -2F, 10F, 4F, 4F,new CubeDeformation(0F)),PartPose.offset(0F, 41.7F, -10F));
        root.addOrReplaceChild("tongue",CubeListBuilder.create().texOffs(216, 108).addBox(-2.2F, -1.6F, -4F, 4F, 2F, 4F,new CubeDeformation(0F))
                .texOffs(234, 108).addBox(-2.16F, -1.72F, -4.18F, 4F, 2F, 2F,new CubeDeformation(0F)),PartPose.offset(0F, 32F, -11.7F));
        return LayerDefinition.create(mesh,256,256);
    }
    public void setAnimation(float open,double time,boolean opening){
        lid.xRot=-(1F-(float)Math.pow(1F-open,3))*(float)Math.toRadians(85);
        throatPulse=(.5F+.5F*(float)Math.sin(time*.27D))*open;
        // A single tongue flick on opening only. Retract fully before the lid stops.
        float progress=Math.max(0F,Math.min(1F,(open-.12F)/.62F));
        tonguePulse=opening?(float)Math.sin(Math.PI*progress):0F;
    }
    public void render(PoseStack pose,VertexConsumer v,int light,int overlay){
        pose.pushPose();pose.scale(.5F,.5F,.5F);
        base.render(pose,v,light,overlay);lid.render(pose,v,light,overlay);
        // Scale about the throat pivot, not the entire chest.
        pose.pushPose();
        pose.translate(throat.x/16F,throat.y/16F,throat.z/16F);
        pose.scale(1F+.12F*throatPulse,1F+.20F*throatPulse,1F+.24F*throatPulse);
        pose.translate(-throat.x/16F,-throat.y/16F,-throat.z/16F);
        throat.render(pose,v,light,overlay);pose.popPose();
        if(tonguePulse>.025F){
            pose.pushPose();
            pose.translate(tongue.x/16F,tongue.y/16F,tongue.z/16F);
            pose.scale(1F,1F,tonguePulse*1.6F);
            pose.translate(-tongue.x/16F,-tongue.y/16F,-tongue.z/16F);
            tongue.render(pose,v,light,overlay);pose.popPose();
        }
        pose.popPose();
    }
}
