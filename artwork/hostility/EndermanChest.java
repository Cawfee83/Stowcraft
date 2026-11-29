package com.cawfee83.stowcraft.hostility.enderman;
import com.cawfee83.stowcraft.Stowcraft;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.geom.*;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.resources.ResourceLocation;
public final class EndermanChestModel {
    public static final ModelLayerLocation LAYER_LOCATION=new ModelLayerLocation(new ResourceLocation(Stowcraft.MODID,"enderman_chest"),"main");
    private final ModelPart base,lid,head,arm_left,arm_right,eye_glow;
    private float openness;
    private double animationTime;
    public EndermanChestModel(ModelPart root){
        base=root.getChild("base");
        lid=root.getChild("lid");
        head=lid.getChild("head");
        arm_left=base.getChild("arm_left");
        arm_right=base.getChild("arm_right");
        eye_glow=head.getChild("eye_glow");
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
            .texOffs(98,68).addBox(-8.8F,-7.15F,-2.3F,3F,6F,5F,new CubeDeformation(0F))
            .texOffs(116,68).addBox(-9.13F,-2.08F,-3.5F,4F,2F,7F,new CubeDeformation(0F))
            .texOffs(140,68).addBox(4.7F,-7.15F,-2.3F,3F,6F,5F,new CubeDeformation(0F))
            .texOffs(158,68).addBox(4.37F,-2.08F,-3.5F,4F,2F,7F,new CubeDeformation(0F)),PartPose.offset(0F,48F,0F));
        PartDefinition lid=root.addOrReplaceChild("lid",CubeListBuilder.create()
            .texOffs(0,68).addBox(-12F,-6.03F,-24F,24F,6F,24F,new CubeDeformation(0F)),PartPose.offset(0F,27.72F,12F));
        PartDefinition head=lid.addOrReplaceChild("head",CubeListBuilder.create()
            .texOffs(182,68).addBox(-6.96F,-13F,-8.2F,14F,13F,13F,new CubeDeformation(0F)),PartPose.offset(0F,-3.9F,-18F));
        PartDefinition arm_left=base.addOrReplaceChild("arm_left",CubeListBuilder.create()
            .texOffs(238,68).addBox(-1.6F,0.5F,-2F,3F,10F,5F,new CubeDeformation(0F))
            .texOffs(0,100).addBox(-1.73F,9.5F,-2.18F,3F,4F,5F,new CubeDeformation(0F)),PartPose.offset(-12.7F,-19.78F,-2F));
        PartDefinition arm_right=base.addOrReplaceChild("arm_right",CubeListBuilder.create()
            .texOffs(18,100).addBox(-1.4F,0.5F,-2F,3F,10F,5F,new CubeDeformation(0F))
            .texOffs(36,100).addBox(-1.53F,9.5F,-2.18F,3F,4F,5F,new CubeDeformation(0F)),PartPose.offset(12.7F,-19.78F,-2F));
        PartDefinition eye_glow=head.addOrReplaceChild("eye_glow",CubeListBuilder.create()
            .texOffs(54,100).addBox(-5.2F,-9.1F,-8.56F,3F,2F,1F,new CubeDeformation(0F))
            .texOffs(64,100).addBox(2.2F,-9.1F,-8.56F,3F,2F,1F,new CubeDeformation(0F)),PartPose.offset(0F,0F,0F));
        return LayerDefinition.create(mesh,256,256);
    }
    public void setAnimation(float open,double time){
        openness=open; animationTime=time;
        lid.xRot=-(1F-(float)Math.pow(1F-open,3))*(float)Math.toRadians(85);
        float strength=Math.max(0F,(open-.30F)/.70F);
        arm_left.xRot=-.72F*strength;
        arm_right.xRot=-.72F*strength+.07F*(float)Math.sin(time*.24D)*strength;
        head.yRot=.07F*(float)Math.sin(time*.17D)*strength;
    }
    public void render(PoseStack pose,MultiBufferSource buffers,ResourceLocation texture,int light,int overlay){
        pose.pushPose(); pose.scale(.5F,.5F,.5F);
        VertexConsumer solid=buffers.getBuffer(RenderType.entityCutoutNoCull(texture));
        eye_glow.visible=false;
        try {
            base.render(pose,solid,light,overlay);
            lid.render(pose,solid,light,overlay);
        } finally {
            eye_glow.visible=true;
        }
        pose.pushPose(); lid.translateAndRotate(pose); head.translateAndRotate(pose);
        eye_glow.render(pose,buffers.getBuffer(RenderType.entityCutoutNoCull(texture)),LightTexture.FULL_BRIGHT,overlay);
        pose.popPose();
        pose.popPose();
    }
}
