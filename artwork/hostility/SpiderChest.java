package com.cawfee83.stowcraft.hostility.spider;
import com.cawfee83.stowcraft.Stowcraft;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.geom.*;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.resources.ResourceLocation;
public final class SpiderChestModel {
    public static final ModelLayerLocation LAYER_LOCATION=new ModelLayerLocation(new ResourceLocation(Stowcraft.MODID,"spider_chest"),"main");
    private final ModelPart base,lid,head,leg_l0,leg_r0,leg_l1,leg_r1,leg_l2,leg_r2,leg_l3,leg_r3,eye_glow;
    private float openness;
    private double animationTime;
    public SpiderChestModel(ModelPart root){
        base=root.getChild("base");
        lid=root.getChild("lid");
        head=lid.getChild("head");
        leg_l0=base.getChild("leg_l0");
        leg_r0=base.getChild("leg_r0");
        leg_l1=base.getChild("leg_l1");
        leg_r1=base.getChild("leg_r1");
        leg_l2=base.getChild("leg_l2");
        leg_r2=base.getChild("leg_r2");
        leg_l3=base.getChild("leg_l3");
        leg_r3=base.getChild("leg_r3");
        eye_glow=head.getChild("eye_glow");
    }
    public static LayerDefinition createBodyLayer(){
        MeshDefinition mesh=new MeshDefinition(); PartDefinition root=mesh.getRoot();
        PartDefinition base=root.addOrReplaceChild("base",CubeListBuilder.create()
            .texOffs(0,0).addBox(-12.82F,-5F,-12.8F,25F,2F,25F,new CubeDeformation(0F))
            .texOffs(102,0).addBox(-13.1F,-14.31F,-13.13F,26F,9.54F,2F,new CubeDeformation(0F))
            .texOffs(160,0).addBox(-12.9F,-14.31F,11.12F,26F,9.49F,2F,new CubeDeformation(0F))
            .texOffs(0,29).addBox(-13.2F,-14.31F,-11.23F,2F,9.44F,22F,new CubeDeformation(0F))
            .texOffs(50,29).addBox(11.2F,-14.31F,-10.95F,2F,9.39F,22F,new CubeDeformation(0F))
            .texOffs(100,29).addBox(-11.15F,-6.15F,-11.14F,22F,1F,22F,new CubeDeformation(0F))
            .texOffs(190,29).addBox(-7.4F,-11F,-14.25F,15F,4F,1F,new CubeDeformation(0F))
            .texOffs(224,29).addBox(-9.4F,-10.35F,-13.93F,2F,3F,1F,new CubeDeformation(0F))
            .texOffs(232,29).addBox(7.63F,-10.4F,-13.87F,2F,3F,1F,new CubeDeformation(0F)),PartPose.offset(0F,48F,0F));
        PartDefinition leg_l0=base.addOrReplaceChild("leg_l0",CubeListBuilder.create()
            .texOffs(156,62).addBox(-6.5F,-2.3F,-1.5F,7F,3F,3F,new CubeDeformation(0F))
            .texOffs(178,62).addBox(-9.5F,-0.1F,-1.64F,5F,5F,3F,new CubeDeformation(0F))
            .texOffs(196,62).addBox(-10.5F,3.65F,-1.78F,3F,3F,3F,new CubeDeformation(0F)),PartPose.offset(-12.5F,-7F,-8.5F));
        PartDefinition leg_r0=base.addOrReplaceChild("leg_r0",CubeListBuilder.create()
            .texOffs(210,62).addBox(-0.6F,-2.3F,-1.5F,7F,3F,3F,new CubeDeformation(0F))
            .texOffs(232,62).addBox(4.5F,-0.1F,-1.64F,5F,5F,3F,new CubeDeformation(0F))
            .texOffs(0,95).addBox(6.4F,3.65F,-1.78F,3F,3F,3F,new CubeDeformation(0F)),PartPose.offset(12.5F,-7F,-8.5F));
        PartDefinition leg_l1=base.addOrReplaceChild("leg_l1",CubeListBuilder.create()
            .texOffs(14,95).addBox(-6.5F,-2.41F,-1.5F,7F,3F,3F,new CubeDeformation(0F))
            .texOffs(36,95).addBox(-9.5F,-0.22F,-1.64F,5F,5F,3F,new CubeDeformation(0F))
            .texOffs(54,95).addBox(-10.5F,3.53F,-1.78F,3F,3F,3F,new CubeDeformation(0F)),PartPose.offset(-12.5F,-7F,-2.7F));
        PartDefinition leg_r1=base.addOrReplaceChild("leg_r1",CubeListBuilder.create()
            .texOffs(68,95).addBox(-0.6F,-2.41F,-1.5F,7F,3F,3F,new CubeDeformation(0F))
            .texOffs(90,95).addBox(4.5F,-0.22F,-1.64F,5F,5F,3F,new CubeDeformation(0F))
            .texOffs(108,95).addBox(6.4F,3.53F,-1.78F,3F,3F,3F,new CubeDeformation(0F)),PartPose.offset(12.5F,-7F,-2.7F));
        PartDefinition leg_l2=base.addOrReplaceChild("leg_l2",CubeListBuilder.create()
            .texOffs(122,95).addBox(-6.5F,-2.52F,-1.5F,7F,3F,3F,new CubeDeformation(0F))
            .texOffs(144,95).addBox(-9.5F,-0.34F,-1.64F,5F,5F,3F,new CubeDeformation(0F))
            .texOffs(162,95).addBox(-10.5F,3.41F,-1.78F,3F,3F,3F,new CubeDeformation(0F)),PartPose.offset(-12.5F,-7F,3.1F));
        PartDefinition leg_r2=base.addOrReplaceChild("leg_r2",CubeListBuilder.create()
            .texOffs(176,95).addBox(-0.6F,-2.52F,-1.5F,7F,3F,3F,new CubeDeformation(0F))
            .texOffs(198,95).addBox(4.5F,-0.34F,-1.64F,5F,5F,3F,new CubeDeformation(0F))
            .texOffs(216,95).addBox(6.4F,3.41F,-1.78F,3F,3F,3F,new CubeDeformation(0F)),PartPose.offset(12.5F,-7F,3.1F));
        PartDefinition leg_l3=base.addOrReplaceChild("leg_l3",CubeListBuilder.create()
            .texOffs(230,95).addBox(-6.5F,-2.63F,-1.5F,7F,3F,3F,new CubeDeformation(0F))
            .texOffs(0,105).addBox(-9.5F,-0.46F,-1.64F,5F,5F,3F,new CubeDeformation(0F))
            .texOffs(18,105).addBox(-10.5F,3.29F,-1.78F,3F,3F,3F,new CubeDeformation(0F)),PartPose.offset(-12.5F,-7F,8.9F));
        PartDefinition leg_r3=base.addOrReplaceChild("leg_r3",CubeListBuilder.create()
            .texOffs(32,105).addBox(-0.6F,-2.63F,-1.5F,7F,3F,3F,new CubeDeformation(0F))
            .texOffs(54,105).addBox(4.5F,-0.46F,-1.64F,5F,5F,3F,new CubeDeformation(0F))
            .texOffs(72,105).addBox(6.4F,3.29F,-1.78F,3F,3F,3F,new CubeDeformation(0F)),PartPose.offset(12.5F,-7F,8.9F));
        PartDefinition lid=root.addOrReplaceChild("lid",CubeListBuilder.create()
            .texOffs(0,62).addBox(-13F,-5.03F,-26F,26F,5F,26F,new CubeDeformation(0F)),PartPose.offset(0F,33.72F,13F));
        PartDefinition head=lid.addOrReplaceChild("head",CubeListBuilder.create()
            .texOffs(106,62).addBox(-7.5F,-8.9F,-5.2F,15F,9F,9F,new CubeDeformation(0F)),PartPose.offset(0F,-1F,-26F));
        PartDefinition eye_glow=head.addOrReplaceChild("eye_glow",CubeListBuilder.create()
            .texOffs(86,105).addBox(-6.2F,-6.5F,-5.55F,2F,2F,1F,new CubeDeformation(0F))
            .texOffs(94,105).addBox(-3.3F,-7.9F,-5.55F,3F,2F,1F,new CubeDeformation(0F))
            .texOffs(104,105).addBox(0.4F,-7.9F,-5.55F,3F,2F,1F,new CubeDeformation(0F))
            .texOffs(114,105).addBox(4.4F,-6.5F,-5.55F,2F,2F,1F,new CubeDeformation(0F))
            .texOffs(122,105).addBox(-2.7F,-4.3F,-5.55F,2F,2F,1F,new CubeDeformation(0F))
            .texOffs(130,105).addBox(0.7F,-4.3F,-5.55F,2F,2F,1F,new CubeDeformation(0F))
            .texOffs(138,105).addBox(-6.2F,-4F,-5.55F,1F,2F,1F,new CubeDeformation(0F))
            .texOffs(144,105).addBox(5.3F,-4F,-5.55F,1F,2F,1F,new CubeDeformation(0F)),PartPose.offset(0F,0F,0F));
        return LayerDefinition.create(mesh,256,256);
    }
    public void setAnimation(float open,double time){
        openness=open; animationTime=time;
        lid.xRot=-(1F-(float)Math.pow(1F-open,3))*(float)Math.toRadians(76);
        float strength=Math.max(0F,(open-.30F)/.70F);
        leg_l0.yRot=-.14F*(float)Math.sin(time*.25D+0D)*strength;
        leg_r0.yRot=.14F*(float)Math.sin(time*.25D+0D)*strength;
        leg_l1.yRot=-.14F*(float)Math.sin(time*.25D+2D)*strength;
        leg_r1.yRot=.14F*(float)Math.sin(time*.25D+2D)*strength;
        leg_l2.yRot=-.14F*(float)Math.sin(time*.25D+4D)*strength;
        leg_r2.yRot=.14F*(float)Math.sin(time*.25D+4D)*strength;
        leg_l3.yRot=-.14F*(float)Math.sin(time*.25D+6D)*strength;
        leg_r3.yRot=.14F*(float)Math.sin(time*.25D+6D)*strength;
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
