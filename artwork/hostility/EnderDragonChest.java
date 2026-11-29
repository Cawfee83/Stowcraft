package com.cawfee83.stowcraft.hostility.ender_dragon;
import com.cawfee83.stowcraft.Stowcraft;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.geom.*;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.resources.ResourceLocation;
public final class EnderDragonChestModel {
    public static final ModelLayerLocation LAYER_LOCATION=new ModelLayerLocation(new ResourceLocation(Stowcraft.MODID,"ender_dragon_chest"),"main");
    private final ModelPart base,lid,eye_glow;
    private float openness;
    private double animationTime;
    public EnderDragonChestModel(ModelPart root){
        base=root.getChild("base");
        lid=root.getChild("lid");
        eye_glow=lid.getChild("eye_glow");
    }
    public static LayerDefinition createBodyLayer(){
        MeshDefinition mesh=new MeshDefinition(); PartDefinition root=mesh.getRoot();
        PartDefinition base=root.addOrReplaceChild("base",CubeListBuilder.create()
            .texOffs(0,0).addBox(-12F,-2F,-8F,24F,2F,24F,new CubeDeformation(0F))
            .texOffs(98,0).addBox(-12F,-12F,-8F,24F,10F,2F,new CubeDeformation(0F))
            .texOffs(152,0).addBox(-12F,-12F,14F,24F,10F,2F,new CubeDeformation(0F))
            .texOffs(206,0).addBox(-12F,-12F,-6F,2F,10F,20F,new CubeDeformation(0F))
            .texOffs(0,32).addBox(10F,-12F,-6F,2F,10F,20F,new CubeDeformation(0F))
            .texOffs(46,32).addBox(-9.96F,-2.91F,-5.96F,20F,1F,20F,new CubeDeformation(0F))
            .texOffs(128,32).addBox(-9F,-11.4F,-18F,18F,10F,10F,new CubeDeformation(0F))
            .texOffs(186,32).addBox(-7F,-8F,-18.45F,14F,4F,1F,new CubeDeformation(0F)),PartPose.offset(0F,48F,0F));
        PartDefinition lid=root.addOrReplaceChild("lid",CubeListBuilder.create()
            .texOffs(0,64).addBox(-12F,-14F,-24F,24F,14F,24F,new CubeDeformation(0F))
            .texOffs(98,64).addBox(-9.05F,-8F,-34.1F,18F,8F,10F,new CubeDeformation(0F))
            .texOffs(156,64).addBox(-9.6F,-17.6F,-10.3F,3F,4F,5F,new CubeDeformation(0F))
            .texOffs(174,64).addBox(-9.52F,-20.1F,-9F,3F,3F,4F,new CubeDeformation(0F))
            .texOffs(190,64).addBox(-12.1F,-14.05F,-24.4F,12F,2F,2F,new CubeDeformation(0F))
            .texOffs(220,64).addBox(6.6F,-17.6F,-10.18F,3F,4F,5F,new CubeDeformation(0F))
            .texOffs(238,64).addBox(6.68F,-20.1F,-8.88F,3F,3F,4F,new CubeDeformation(0F))
            .texOffs(0,104).addBox(0.1F,-14.05F,-24.4F,12F,2F,2F,new CubeDeformation(0F))
            .texOffs(66,104).addBox(-7.1F,-8.7F,-32.4F,2F,1F,3F,new CubeDeformation(0F))
            .texOffs(78,104).addBox(5.1F,-8.7F,-32.4F,2F,1F,3F,new CubeDeformation(0F))
            .texOffs(90,104).addBox(-8.1F,-0.95F,-32.8F,2F,2F,2F,new CubeDeformation(0F))
            .texOffs(100,104).addBox(-8.06F,-0.95F,-30.15F,2F,2F,2F,new CubeDeformation(0F))
            .texOffs(110,104).addBox(-8.02F,-0.95F,-27.5F,2F,2F,2F,new CubeDeformation(0F))
            .texOffs(120,104).addBox(6.1F,-0.95F,-32.8F,2F,2F,2F,new CubeDeformation(0F))
            .texOffs(130,104).addBox(6.14F,-0.95F,-30.15F,2F,2F,2F,new CubeDeformation(0F))
            .texOffs(140,104).addBox(6.18F,-0.95F,-27.5F,2F,2F,2F,new CubeDeformation(0F)),PartPose.offset(0F,36F,16F));
        PartDefinition eye_glow=lid.addOrReplaceChild("eye_glow",CubeListBuilder.create()
            .texOffs(30,104).addBox(-10.3F,-12F,-24.34F,7F,3F,1F,new CubeDeformation(0F))
            .texOffs(48,104).addBox(3.3F,-12F,-24.34F,7F,3F,1F,new CubeDeformation(0F)),PartPose.offset(0F,0F,0F));
        return LayerDefinition.create(mesh,256,256);
    }
    public void setAnimation(float open,double time){
        openness=open; animationTime=time;
        lid.xRot=-(1F-(float)Math.pow(1F-open,3))*(float)Math.toRadians(70);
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
