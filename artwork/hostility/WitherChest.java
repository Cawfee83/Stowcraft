package com.cawfee83.stowcraft.hostility.wither;
import com.cawfee83.stowcraft.Stowcraft;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.geom.*;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.resources.ResourceLocation;
public final class WitherChestModel {
    public static final ModelLayerLocation LAYER_LOCATION=new ModelLayerLocation(new ResourceLocation(Stowcraft.MODID,"wither_chest"),"main");
    private final ModelPart base,lid,eye_glow,side_left,side_right,left_glow,right_glow;
    public WitherChestModel(ModelPart root){
        base=root.getChild("base");
        lid=root.getChild("lid");
        eye_glow=lid.getChild("eye_glow");
        side_left=base.getChild("side_left");
        side_right=base.getChild("side_right");
        left_glow=side_left.getChild("left_glow");
        right_glow=side_right.getChild("right_glow");
    }
    public static LayerDefinition createBodyLayer(){
        MeshDefinition mesh=new MeshDefinition(); PartDefinition root=mesh.getRoot();
        PartDefinition base=root.addOrReplaceChild("base",CubeListBuilder.create()
            .texOffs(0,0).addBox(-12F,-6F,-12F,24F,2F,24F,new CubeDeformation(0F))
            .texOffs(98,0).addBox(-12F,-16F,-12F,24F,10F,2F,new CubeDeformation(0F))
            .texOffs(152,0).addBox(-12F,-16F,10F,24F,10F,2F,new CubeDeformation(0F))
            .texOffs(206,0).addBox(-12F,-16F,-10F,2F,10F,20F,new CubeDeformation(0F))
            .texOffs(0,32).addBox(10F,-16F,-10F,2F,10F,20F,new CubeDeformation(0F))
            .texOffs(46,32).addBox(-9.94F,-6.94F,-9.94F,20F,1F,20F,new CubeDeformation(0F))
            .texOffs(128,32).addBox(-8F,-11F,-12.48F,16F,4F,1F,new CubeDeformation(0F))
            .texOffs(164,32).addBox(-3F,-4.6F,-3F,6F,3F,6F,new CubeDeformation(0F))
            .texOffs(190,32).addBox(-9F,-4.04F,-5F,4F,4F,10F,new CubeDeformation(0F))
            .texOffs(220,32).addBox(5F,-4.11F,-5F,4F,4F,10F,new CubeDeformation(0F))
            .texOffs(0,64).addBox(-18F,-14.15F,2.3F,36F,3F,4F,new CubeDeformation(0F))
            .texOffs(82,64).addBox(-15.3F,-10.9F,3.1F,30F,2F,3F,new CubeDeformation(0F)),PartPose.offset(0F,48F,0F));
        PartDefinition lid=root.addOrReplaceChild("lid",CubeListBuilder.create()
            .texOffs(150,64).addBox(-12F,-13F,-24F,24F,13F,24F,new CubeDeformation(0F)),PartPose.offset(0F,32F,12F));
        PartDefinition eye_glow=lid.addOrReplaceChild("eye_glow",CubeListBuilder.create()
            .texOffs(0,103).addBox(-9.6F,-8.2F,-24.38F,6F,3F,1F,new CubeDeformation(0F))
            .texOffs(16,103).addBox(3.6F,-8.2F,-24.38F,6F,3F,1F,new CubeDeformation(0F)),PartPose.offset(0F,0F,0F));
        PartDefinition side_left=base.addOrReplaceChild("side_left",CubeListBuilder.create()
            .texOffs(32,103).addBox(-6.5F,-11.5F,-7.2F,13F,12F,13F,new CubeDeformation(0F)),PartPose.offset(-18F,-14F,2F));
        PartDefinition side_right=base.addOrReplaceChild("side_right",CubeListBuilder.create()
            .texOffs(110,103).addBox(-6.5F,-11.5F,-7.2F,13F,12F,13F,new CubeDeformation(0F)),PartPose.offset(18F,-14F,2F));
        PartDefinition left_glow=side_left.addOrReplaceChild("left_glow",CubeListBuilder.create()
            .texOffs(86,103).addBox(-5F,-8.1F,-7.58F,4F,2F,1F,new CubeDeformation(0F))
            .texOffs(98,103).addBox(1F,-8.1F,-7.58F,4F,2F,1F,new CubeDeformation(0F)),PartPose.offset(0F,0F,0F));
        PartDefinition right_glow=side_right.addOrReplaceChild("right_glow",CubeListBuilder.create()
            .texOffs(164,103).addBox(-5F,-8.1F,-7.58F,4F,2F,1F,new CubeDeformation(0F))
            .texOffs(176,103).addBox(1F,-8.1F,-7.58F,4F,2F,1F,new CubeDeformation(0F)),PartPose.offset(0F,0F,0F));
        return LayerDefinition.create(mesh,256,256);
    }
    public void setAnimation(float open,double time){
        lid.xRot=-(1F-(float)Math.pow(1F-open,3))*(float)Math.toRadians(78);
        float strength=Math.max(0F,(open-.25F)/.75F);
        side_left.yRot=.14F*(float)Math.sin(time*.13D)*strength;
        side_right.yRot=.14F*(float)Math.sin(time*.16D+1.7D)*strength;
        side_left.xRot=.06F*(float)Math.cos(time*.12D)*strength;
        side_right.xRot=.06F*(float)Math.cos(time*.15D+2D)*strength;
    }
    public void render(PoseStack pose,MultiBufferSource buffers,ResourceLocation texture,int light,int overlay){
        pose.pushPose(); pose.scale(.5F,.5F,.5F);
        VertexConsumer solid=buffers.getBuffer(RenderType.entityCutoutNoCull(texture));
        eye_glow.visible=false; left_glow.visible=false; right_glow.visible=false;
        try {base.render(pose,solid,light,overlay);lid.render(pose,solid,light,overlay);}
        finally {eye_glow.visible=true;left_glow.visible=true;right_glow.visible=true;}
        VertexConsumer glow=buffers.getBuffer(RenderType.entityCutoutNoCull(texture));
        pose.pushPose();lid.translateAndRotate(pose);eye_glow.render(pose,glow,LightTexture.FULL_BRIGHT,overlay);pose.popPose();
        pose.pushPose();base.translateAndRotate(pose);side_left.translateAndRotate(pose);left_glow.render(pose,glow,LightTexture.FULL_BRIGHT,overlay);pose.popPose();
        pose.pushPose();base.translateAndRotate(pose);side_right.translateAndRotate(pose);right_glow.render(pose,glow,LightTexture.FULL_BRIGHT,overlay);pose.popPose();
        pose.popPose();
    }
}
