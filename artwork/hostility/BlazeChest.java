package com.cawfee83.stowcraft.hostility.blaze;
import com.cawfee83.stowcraft.Stowcraft;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.geom.*;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.resources.ResourceLocation;
public final class BlazeChestModel {
    public static final ModelLayerLocation LAYER_LOCATION=new ModelLayerLocation(new ResourceLocation(Stowcraft.MODID,"blaze_chest"),"main");
    private final ModelPart base,lid,head,eye_glow,orbit_0,orbit_1,orbit_2;
    private float openness;
    private double animationTime;
    public BlazeChestModel(ModelPart root){
        base=root.getChild("base");
        lid=root.getChild("lid");
        head=lid.getChild("head");
        eye_glow=head.getChild("eye_glow");
        orbit_0=base.getChild("orbit_0");
        orbit_1=base.getChild("orbit_1");
        orbit_2=base.getChild("orbit_2");
    }
    public static LayerDefinition createBodyLayer(){
        MeshDefinition mesh=new MeshDefinition(); PartDefinition root=mesh.getRoot();
        PartDefinition base=root.addOrReplaceChild("base",CubeListBuilder.create()
            .texOffs(0,0).addBox(-11.82F,-5F,-11.8F,23F,2F,23F,new CubeDeformation(0F))
            .texOffs(94,0).addBox(-12.1F,-19.31F,-12.13F,24F,14.54F,2F,new CubeDeformation(0F))
            .texOffs(148,0).addBox(-11.9F,-19.31F,10.12F,24F,14.49F,2F,new CubeDeformation(0F))
            .texOffs(202,0).addBox(-12.2F,-19.31F,-10.23F,2F,14.44F,20F,new CubeDeformation(0F))
            .texOffs(0,36).addBox(10.2F,-19.31F,-9.95F,2F,14.39F,20F,new CubeDeformation(0F))
            .texOffs(46,36).addBox(-10.15F,-6.15F,-10.14F,20F,1F,20F,new CubeDeformation(0F))
            .texOffs(128,36).addBox(-7.4F,-16F,-13.25F,15F,4F,1F,new CubeDeformation(0F))
            .texOffs(162,36).addBox(-9.4F,-15.35F,-12.93F,2F,3F,1F,new CubeDeformation(0F))
            .texOffs(170,36).addBox(7.63F,-15.4F,-12.87F,2F,3F,1F,new CubeDeformation(0F)),PartPose.offset(0F,48F,0F));
        PartDefinition lid=root.addOrReplaceChild("lid",CubeListBuilder.create()
            .texOffs(0,72).addBox(-12F,-6.03F,-24F,24F,6F,24F,new CubeDeformation(0F)),PartPose.offset(0F,28.72F,12F));
        PartDefinition head=lid.addOrReplaceChild("head",CubeListBuilder.create()
            .texOffs(98,72).addBox(-8.2F,-11.6F,-6.6F,16F,12F,15F,new CubeDeformation(0F)),PartPose.offset(0F,-6F,-17F));
        PartDefinition eye_glow=head.addOrReplaceChild("eye_glow",CubeListBuilder.create()
            .texOffs(162,72).addBox(-5.8F,-8.2F,-6.96F,3F,2F,1F,new CubeDeformation(0F))
            .texOffs(172,72).addBox(2.3F,-8.2F,-6.96F,3F,2F,1F,new CubeDeformation(0F)),PartPose.offset(0F,0F,0F));
        PartDefinition orbit_0=base.addOrReplaceChild("orbit_0",CubeListBuilder.create()
            .texOffs(182,72).addBox(13.3492F,-2F,13.3492F,3F,6F,3F,new CubeDeformation(0F))
            .texOffs(196,72).addBox(-16.3492F,-2.13F,13.3492F,3F,6F,3F,new CubeDeformation(0F))
            .texOffs(210,72).addBox(-16.3492F,-2.26F,-16.3492F,3F,6F,3F,new CubeDeformation(0F))
            .texOffs(224,72).addBox(13.3492F,-2.39F,-16.3492F,3F,6F,3F,new CubeDeformation(0F)),PartPose.offset(0F,-8F,0F));
        PartDefinition orbit_1=base.addOrReplaceChild("orbit_1",CubeListBuilder.create()
            .texOffs(238,72).addBox(9.4725F,-2F,16.4054F,3F,6F,3F,new CubeDeformation(0F))
            .texOffs(0,104).addBox(-19.4054F,-2.13F,9.4725F,3F,6F,3F,new CubeDeformation(0F))
            .texOffs(14,104).addBox(-12.4725F,-2.26F,-19.4054F,3F,6F,3F,new CubeDeformation(0F))
            .texOffs(28,104).addBox(16.4054F,-2.39F,-12.4725F,3F,6F,3F,new CubeDeformation(0F)),PartPose.offset(0F,-15F,0F));
        PartDefinition orbit_2=base.addOrReplaceChild("orbit_2",CubeListBuilder.create()
            .texOffs(42,104).addBox(4.9894F,-2F,18.4722F,3F,6F,3F,new CubeDeformation(0F))
            .texOffs(56,104).addBox(-21.4722F,-2.13F,4.9894F,3F,6F,3F,new CubeDeformation(0F))
            .texOffs(70,104).addBox(-7.9894F,-2.26F,-21.4722F,3F,6F,3F,new CubeDeformation(0F))
            .texOffs(84,104).addBox(18.4722F,-2.39F,-7.9894F,3F,6F,3F,new CubeDeformation(0F)),PartPose.offset(0F,-22F,0F));
        return LayerDefinition.create(mesh,256,256);
    }
    public void setAnimation(float open,double time){
        openness=open; animationTime=time;
        lid.xRot=-(1F-(float)Math.pow(1F-open,3))*(float)Math.toRadians(85);
        float strength=Math.max(0F,(open-.30F)/.70F);
        orbit_0.yRot=(float)(time*.055D)*strength;
        orbit_1.yRot=(float)(time*-.075D)*strength;
        orbit_2.yRot=(float)(time*.055D)*strength;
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
