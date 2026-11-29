package com.cawfee83.stowcraft.hostility.witch;
import com.cawfee83.stowcraft.Stowcraft;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.geom.*;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.resources.ResourceLocation;
public final class WitchChestModel {
    public static final ModelLayerLocation LAYER_LOCATION=new ModelLayerLocation(new ResourceLocation(Stowcraft.MODID,"witch_chest"),"main");
    private final ModelPart base,lid,head,arm_left,arm_right;
    private float openness;
    private double animationTime;
    public WitchChestModel(ModelPart root){
        base=root.getChild("base");
        lid=root.getChild("lid");
        head=lid.getChild("head");
        arm_left=base.getChild("arm_left");
        arm_right=base.getChild("arm_right");
    }
    public static LayerDefinition createBodyLayer(){
        MeshDefinition mesh=new MeshDefinition(); PartDefinition root=mesh.getRoot();
        PartDefinition base=root.addOrReplaceChild("base",CubeListBuilder.create()
            .texOffs(0,0).addBox(-11.82F,-8F,-11.8F,23F,2F,23F,new CubeDeformation(0F))
            .texOffs(94,0).addBox(-12.1F,-20.31F,-12.13F,24F,12.54F,2F,new CubeDeformation(0F))
            .texOffs(148,0).addBox(-11.9F,-20.31F,10.12F,24F,12.49F,2F,new CubeDeformation(0F))
            .texOffs(202,0).addBox(-12.2F,-20.31F,-10.23F,2F,12.44F,20F,new CubeDeformation(0F))
            .texOffs(0,34).addBox(10.2F,-20.31F,-9.95F,2F,12.39F,20F,new CubeDeformation(0F))
            .texOffs(46,34).addBox(-10.15F,-9.15F,-10.14F,20F,1F,20F,new CubeDeformation(0F))
            .texOffs(128,34).addBox(-7.4F,-16F,-13.25F,15F,4F,1F,new CubeDeformation(0F))
            .texOffs(162,34).addBox(-9.4F,-15.35F,-12.93F,2F,3F,1F,new CubeDeformation(0F))
            .texOffs(170,34).addBox(7.63F,-15.4F,-12.87F,2F,3F,1F,new CubeDeformation(0F))
            .texOffs(98,68).addBox(-8.8F,-7.15F,-2.3F,5F,6F,5F,new CubeDeformation(0F))
            .texOffs(120,68).addBox(-9.13F,-2.08F,-3.5F,6F,2F,7F,new CubeDeformation(0F))
            .texOffs(148,68).addBox(4.7F,-7.15F,-2.3F,5F,6F,5F,new CubeDeformation(0F))
            .texOffs(170,68).addBox(4.37F,-2.08F,-3.5F,6F,2F,7F,new CubeDeformation(0F)),PartPose.offset(0F,48F,0F));
        PartDefinition lid=root.addOrReplaceChild("lid",CubeListBuilder.create()
            .texOffs(0,68).addBox(-12F,-6.03F,-24F,24F,6F,24F,new CubeDeformation(0F)),PartPose.offset(0F,27.72F,12F));
        PartDefinition head=lid.addOrReplaceChild("head",CubeListBuilder.create()
            .texOffs(198,68).addBox(-6.46F,-10F,-8.2F,13F,10F,12F,new CubeDeformation(0F))
            .texOffs(88,100).addBox(-1.45F,-7.8F,-10.9F,3F,6F,3F,new CubeDeformation(0F))
            .texOffs(102,100).addBox(0.65F,-4.5F,-11.22F,1F,1F,1F,new CubeDeformation(0F))
            .texOffs(108,100).addBox(-10.4F,-11.9F,-9.5F,21F,2F,19F,new CubeDeformation(0F))
            .texOffs(190,100).addBox(-6.7F,-16.8F,-5.65F,13F,5F,12F,new CubeDeformation(0F))
            .texOffs(0,123).addBox(-6.9F,-14.05F,-5.97F,14F,2F,13F,new CubeDeformation(0F))
            .texOffs(56,123).addBox(-5.05F,-20.65F,-4.55F,10F,4F,9F,new CubeDeformation(0F))
            .texOffs(96,123).addBox(-2.6F,-24.5F,-3.4F,5F,4F,5F,new CubeDeformation(0F)),PartPose.offset(0F,-3.9F,-18F));
        PartDefinition arm_left=base.addOrReplaceChild("arm_left",CubeListBuilder.create()
            .texOffs(0,100).addBox(-3.6F,0.5F,-2F,5F,10F,5F,new CubeDeformation(0F))
            .texOffs(22,100).addBox(-3.73F,9.5F,-2.18F,5F,4F,5F,new CubeDeformation(0F)),PartPose.offset(-12.7F,-19.78F,-2F));
        PartDefinition arm_right=base.addOrReplaceChild("arm_right",CubeListBuilder.create()
            .texOffs(44,100).addBox(-1.4F,0.5F,-2F,5F,10F,5F,new CubeDeformation(0F))
            .texOffs(66,100).addBox(-1.53F,9.5F,-2.18F,5F,4F,5F,new CubeDeformation(0F)),PartPose.offset(12.7F,-19.78F,-2F));
        return LayerDefinition.create(mesh,256,256);
    }
    public void setAnimation(float open,double time){
        openness=open; animationTime=time;
        lid.xRot=-(1F-(float)Math.pow(1F-open,3))*(float)Math.toRadians(85);
        float strength=Math.max(0F,(open-.30F)/.70F);
        arm_left.xRot=-.42F*strength;
        arm_right.xRot=-.42F*strength+.07F*(float)Math.sin(time*.24D)*strength;
        head.yRot=.07F*(float)Math.sin(time*.17D)*strength;
    }
    public void render(PoseStack pose,MultiBufferSource buffers,ResourceLocation texture,int light,int overlay){
        pose.pushPose(); pose.scale(.5F,.5F,.5F);
        VertexConsumer solid=buffers.getBuffer(RenderType.entityCutoutNoCull(texture));

        try {
            base.render(pose,solid,light,overlay);
            lid.render(pose,solid,light,overlay);
        } finally {

        }
        pose.popPose();
    }
}
