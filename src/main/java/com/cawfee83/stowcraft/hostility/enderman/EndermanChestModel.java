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
    private final ModelPart base,lid,arm_left,arm_right,eye_glow;
    private float openness;
    private double animationTime;
    public EndermanChestModel(ModelPart root){
        base=root.getChild("base");
        lid=root.getChild("lid");
        arm_left=base.getChild("arm_left");
        arm_right=base.getChild("arm_right");
        eye_glow=lid.getChild("eye_glow");
    }
    public static LayerDefinition createBodyLayer(){
        MeshDefinition mesh=new MeshDefinition(); PartDefinition root=mesh.getRoot();
        PartDefinition base=root.addOrReplaceChild("base",CubeListBuilder.create()
            .texOffs(0,0).addBox(-12F,-6F,-12F,24F,2F,24F,new CubeDeformation(0F))
            .texOffs(98,0).addBox(-12F,-20F,-12F,24F,14F,2F,new CubeDeformation(0F))
            .texOffs(152,0).addBox(-12F,-20F,10F,24F,14F,2F,new CubeDeformation(0F))
            .texOffs(206,0).addBox(-12F,-20F,-10F,2F,14F,20F,new CubeDeformation(0F))
            .texOffs(0,36).addBox(10F,-20F,-10F,2F,14F,20F,new CubeDeformation(0F))
            .texOffs(46,36).addBox(-9.92F,-6.96F,-9.94F,20F,1F,20F,new CubeDeformation(0F))
            .texOffs(226,36).addBox(-7F,-14F,-12.58F,14F,4F,1F,new CubeDeformation(0F))
            .texOffs(0,72).addBox(-8F,-5F,-2.5F,3F,4F,4F,new CubeDeformation(0F))
            .texOffs(16,72).addBox(-8.3F,-2.04F,-3.2F,4F,2F,6F,new CubeDeformation(0F))
            .texOffs(38,72).addBox(5F,-5F,-2.5F,3F,4F,4F,new CubeDeformation(0F))
            .texOffs(54,72).addBox(4.7F,-2.11F,-3.2F,4F,2F,6F,new CubeDeformation(0F)),PartPose.offset(0F,48F,0F));
        PartDefinition lid=root.addOrReplaceChild("lid",CubeListBuilder.create()
            .texOffs(128,36).addBox(-12F,-10F,-24F,24F,10F,24F,new CubeDeformation(0F)),PartPose.offset(0F,28F,12F));
        PartDefinition arm_left=base.addOrReplaceChild("arm_left",CubeListBuilder.create()
            .texOffs(76,72).addBox(-2.15F,-0.1F,-2F,3F,9F,4F,new CubeDeformation(0F)),PartPose.offset(-12.35F,-16F,-1F));
        PartDefinition arm_right=base.addOrReplaceChild("arm_right",CubeListBuilder.create()
            .texOffs(92,72).addBox(-0.85F,-0.1F,-2F,3F,9F,4F,new CubeDeformation(0F)),PartPose.offset(12.35F,-16F,-1F));
        PartDefinition eye_glow=lid.addOrReplaceChild("eye_glow",CubeListBuilder.create()
            .texOffs(108,72).addBox(-9F,-5.1F,-24.39F,6F,3F,1F,new CubeDeformation(0F))
            .texOffs(124,72).addBox(3F,-5.1F,-24.39F,6F,3F,1F,new CubeDeformation(0F)),PartPose.offset(0F,0F,0F));
        return LayerDefinition.create(mesh,256,256);
    }
    public void setAnimation(float open,double time){
        openness=open; animationTime=time;
        lid.xRot=-(1F-(float)Math.pow(1F-open,3))*(float)Math.toRadians(85);
        float strength=Math.max(0F,(open-.30F)/.70F);
        arm_left.xRot=-.72F*strength;
        arm_right.xRot=-.72F*strength+.07F*(float)Math.sin(time*.24D)*strength;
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
