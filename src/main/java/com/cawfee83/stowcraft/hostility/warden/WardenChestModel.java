package com.cawfee83.stowcraft.hostility.warden;
import com.cawfee83.stowcraft.Stowcraft;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.geom.*;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.resources.ResourceLocation;
public final class WardenChestModel {
    public static final ModelLayerLocation LAYER_LOCATION=new ModelLayerLocation(new ResourceLocation(Stowcraft.MODID,"warden_chest"),"main");
    private final ModelPart base,lid,head,arm_left,arm_right,tendril_left,tendril_right,heart_glow;
    private float openness;
    private double animationTime;
    public WardenChestModel(ModelPart root){
        base=root.getChild("base");
        lid=root.getChild("lid");
        head=lid.getChild("head");
        arm_left=base.getChild("arm_left");
        arm_right=base.getChild("arm_right");
        tendril_left=head.getChild("tendril_left");
        tendril_right=head.getChild("tendril_right");
        heart_glow=base.getChild("heart_glow");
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
            .texOffs(128,34).addBox(-7.4F,-12.5F,-13.25F,15F,4F,1F,new CubeDeformation(0F))
            .texOffs(162,34).addBox(-9.4F,-11.85F,-12.93F,2F,3F,1F,new CubeDeformation(0F))
            .texOffs(170,34).addBox(7.63F,-11.9F,-12.87F,2F,3F,1F,new CubeDeformation(0F))
            .texOffs(98,68).addBox(-8.8F,-7.15F,-2.3F,7F,6F,5F,new CubeDeformation(0F))
            .texOffs(124,68).addBox(-9.13F,-2.08F,-3.5F,8F,2F,7F,new CubeDeformation(0F))
            .texOffs(156,68).addBox(4.7F,-7.15F,-2.3F,7F,6F,5F,new CubeDeformation(0F))
            .texOffs(182,68).addBox(4.37F,-2.08F,-3.5F,8F,2F,7F,new CubeDeformation(0F)),PartPose.offset(0F,48F,0F));
        PartDefinition lid=root.addOrReplaceChild("lid",CubeListBuilder.create()
            .texOffs(0,68).addBox(-12F,-6.03F,-24F,24F,6F,24F,new CubeDeformation(0F)),PartPose.offset(0F,27.72F,12F));
        PartDefinition head=lid.addOrReplaceChild("head",CubeListBuilder.create()
            .texOffs(0,100).addBox(-9.46F,-10F,-8.2F,19F,10F,13F,new CubeDeformation(0F)),PartPose.offset(0F,-3.9F,-18F));
        PartDefinition arm_left=base.addOrReplaceChild("arm_left",CubeListBuilder.create()
            .texOffs(66,100).addBox(-3.6F,0.5F,-2F,5F,10F,5F,new CubeDeformation(0F))
            .texOffs(88,100).addBox(-3.73F,9.5F,-2.18F,5F,4F,5F,new CubeDeformation(0F)),PartPose.offset(-12.7F,-19.78F,-2F));
        PartDefinition arm_right=base.addOrReplaceChild("arm_right",CubeListBuilder.create()
            .texOffs(110,100).addBox(-1.4F,0.5F,-2F,5F,10F,5F,new CubeDeformation(0F))
            .texOffs(132,100).addBox(-1.53F,9.5F,-2.18F,5F,4F,5F,new CubeDeformation(0F)),PartPose.offset(12.7F,-19.78F,-2F));
        PartDefinition tendril_left=head.addOrReplaceChild("tendril_left",CubeListBuilder.create()
            .texOffs(154,100).addBox(-3.8F,-5.5F,-1.2F,4F,8F,4F,new CubeDeformation(0F))
            .texOffs(172,100).addBox(-6.2F,-7.6F,-0.8F,6F,3F,3F,new CubeDeformation(0F)),PartPose.offset(-9.7F,-6F,-1F));
        PartDefinition tendril_right=head.addOrReplaceChild("tendril_right",CubeListBuilder.create()
            .texOffs(192,100).addBox(-0.2F,-5.5F,-1.2F,4F,8F,4F,new CubeDeformation(0F))
            .texOffs(210,100).addBox(0.3F,-7.6F,-0.8F,6F,3F,3F,new CubeDeformation(0F)),PartPose.offset(9.7F,-6F,-1F));
        PartDefinition heart_glow=base.addOrReplaceChild("heart_glow",CubeListBuilder.create()
            .texOffs(230,100).addBox(-8.8F,-14F,-13.02F,6F,1F,1F,new CubeDeformation(0F))
            .texOffs(0,125).addBox(2.8F,-14.12F,-13.14F,6F,1F,1F,new CubeDeformation(0F))
            .texOffs(16,125).addBox(-8.8F,-16.2F,-13.02F,6F,1F,1F,new CubeDeformation(0F))
            .texOffs(32,125).addBox(2.8F,-16.32F,-13.14F,6F,1F,1F,new CubeDeformation(0F))
            .texOffs(48,125).addBox(-8.8F,-18.4F,-13.02F,6F,1F,1F,new CubeDeformation(0F))
            .texOffs(64,125).addBox(2.8F,-18.52F,-13.14F,6F,1F,1F,new CubeDeformation(0F))
            .texOffs(80,125).addBox(-1.6F,-19F,-13.3F,3F,3F,1F,new CubeDeformation(0F)),PartPose.offset(0F,0F,0F));
        return LayerDefinition.create(mesh,256,256);
    }
    public void setAnimation(float open,double time){
        openness=open; animationTime=time;
        lid.xRot=-(1F-(float)Math.pow(1F-open,3))*(float)Math.toRadians(85);
        float strength=Math.max(0F,(open-.30F)/.70F);
        arm_left.xRot=-.65F*strength;
        arm_right.xRot=-.65F*strength+.07F*(float)Math.sin(time*.24D)*strength;
        head.yRot=.07F*(float)Math.sin(time*.17D)*strength;
        tendril_left.zRot=-.12F*(float)Math.sin(time*.20D)*strength;
        tendril_right.zRot=.12F*(float)Math.sin(time*.20D)*strength;
        heart_glow.xScale=1F+.035F*(float)Math.sin(time*.32D)*strength;
        heart_glow.yScale=1F+.035F*(float)Math.sin(time*.32D)*strength;
    }
    public void render(PoseStack pose,MultiBufferSource buffers,ResourceLocation texture,int light,int overlay){
        pose.pushPose(); pose.scale(.5F,.5F,.5F);
        VertexConsumer solid=buffers.getBuffer(RenderType.entityCutoutNoCull(texture));
        heart_glow.visible=false;
        try {
            base.render(pose,solid,light,overlay);
            lid.render(pose,solid,light,overlay);
        } finally {
            heart_glow.visible=true;
        }
        pose.pushPose(); base.translateAndRotate(pose);
        heart_glow.render(pose,buffers.getBuffer(RenderType.entityCutoutNoCull(texture)),LightTexture.FULL_BRIGHT,overlay);
        pose.popPose();
        pose.popPose();
    }
}
