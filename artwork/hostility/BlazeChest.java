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
    private final ModelPart base,lid,eye_glow,orbit_0,orbit_1,orbit_2;
    private float openness;
    private double animationTime;
    public BlazeChestModel(ModelPart root){
        base=root.getChild("base");
        lid=root.getChild("lid");
        eye_glow=lid.getChild("eye_glow");
        orbit_0=base.getChild("orbit_0");
        orbit_1=base.getChild("orbit_1");
        orbit_2=base.getChild("orbit_2");
    }
    public static LayerDefinition createBodyLayer(){
        MeshDefinition mesh=new MeshDefinition(); PartDefinition root=mesh.getRoot();
        PartDefinition base=root.addOrReplaceChild("base",CubeListBuilder.create()
            .texOffs(0,0).addBox(-13F,-6F,-13F,26F,2F,26F,new CubeDeformation(0F))
            .texOffs(106,0).addBox(-13F,-20F,-13F,26F,14F,2F,new CubeDeformation(0F))
            .texOffs(164,0).addBox(-13F,-20F,11F,26F,14F,2F,new CubeDeformation(0F))
            .texOffs(0,30).addBox(-13F,-20F,-11F,2F,14F,22F,new CubeDeformation(0F))
            .texOffs(50,30).addBox(11F,-20F,-11F,2F,14F,22F,new CubeDeformation(0F))
            .texOffs(100,30).addBox(-10.92F,-6.96F,-10.94F,22F,1F,22F,new CubeDeformation(0F))
            .texOffs(106,68).addBox(-7F,-14F,-13.58F,14F,4F,1F,new CubeDeformation(0F)),PartPose.offset(0F,48F,0F));
        PartDefinition lid=root.addOrReplaceChild("lid",CubeListBuilder.create()
            .texOffs(0,68).addBox(-13F,-10F,-26F,26F,10F,26F,new CubeDeformation(0F)),PartPose.offset(0F,28F,13F));
        PartDefinition eye_glow=lid.addOrReplaceChild("eye_glow",CubeListBuilder.create()
            .texOffs(138,68).addBox(-9F,-5.1F,-26.39F,6F,3F,1F,new CubeDeformation(0F))
            .texOffs(154,68).addBox(3F,-5.1F,-26.39F,6F,3F,1F,new CubeDeformation(0F)),PartPose.offset(0F,0F,0F));
        PartDefinition orbit_0=base.addOrReplaceChild("orbit_0",CubeListBuilder.create()
            .texOffs(170,68).addBox(13.3492F,-2F,13.3492F,3F,6F,3F,new CubeDeformation(0F))
            .texOffs(184,68).addBox(-16.3492F,-2.13F,13.3492F,3F,6F,3F,new CubeDeformation(0F))
            .texOffs(198,68).addBox(-16.3492F,-2.26F,-16.3492F,3F,6F,3F,new CubeDeformation(0F))
            .texOffs(212,68).addBox(13.3492F,-2.39F,-16.3492F,3F,6F,3F,new CubeDeformation(0F)),PartPose.offset(0F,-8F,0F));
        PartDefinition orbit_1=base.addOrReplaceChild("orbit_1",CubeListBuilder.create()
            .texOffs(226,68).addBox(9.4724F,-2F,16.4054F,3F,6F,3F,new CubeDeformation(0F))
            .texOffs(240,68).addBox(-19.4054F,-2.13F,9.4724F,3F,6F,3F,new CubeDeformation(0F))
            .texOffs(0,106).addBox(-12.4724F,-2.26F,-19.4054F,3F,6F,3F,new CubeDeformation(0F))
            .texOffs(14,106).addBox(16.4054F,-2.39F,-12.4724F,3F,6F,3F,new CubeDeformation(0F)),PartPose.offset(0F,-15F,0F));
        PartDefinition orbit_2=base.addOrReplaceChild("orbit_2",CubeListBuilder.create()
            .texOffs(28,106).addBox(4.9894F,-2F,18.4722F,3F,6F,3F,new CubeDeformation(0F))
            .texOffs(42,106).addBox(-21.4722F,-2.13F,4.9894F,3F,6F,3F,new CubeDeformation(0F))
            .texOffs(56,106).addBox(-7.9894F,-2.26F,-21.4722F,3F,6F,3F,new CubeDeformation(0F))
            .texOffs(70,106).addBox(18.4722F,-2.39F,-7.9894F,3F,6F,3F,new CubeDeformation(0F)),PartPose.offset(0F,-22F,0F));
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
        pose.pushPose(); lid.translateAndRotate(pose);
        eye_glow.render(pose,buffers.getBuffer(RenderType.entityCutoutNoCull(texture)),LightTexture.FULL_BRIGHT,overlay);
        pose.popPose();
        pose.popPose();
    }
}
