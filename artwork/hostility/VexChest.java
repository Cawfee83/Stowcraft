package com.cawfee83.stowcraft.hostility.vex;
import com.cawfee83.stowcraft.Stowcraft;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.geom.*;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.resources.ResourceLocation;
public final class VexChestModel {
    public static final ModelLayerLocation LAYER_LOCATION=new ModelLayerLocation(new ResourceLocation(Stowcraft.MODID,"vex_chest"),"main");
    private final ModelPart base,lid,head,sword_arm,eye_glow,wing_left,wing_right;
    public VexChestModel(ModelPart root){
        base=root.getChild("base");
        lid=root.getChild("lid");
        head=lid.getChild("head");
        sword_arm=base.getChild("sword_arm");
        eye_glow=head.getChild("eye_glow");
        wing_left=base.getChild("wing_left");
        wing_right=base.getChild("wing_right");
    }
    public static LayerDefinition createBodyLayer(){
        MeshDefinition mesh=new MeshDefinition(); PartDefinition root=mesh.getRoot();
        PartDefinition base=root.addOrReplaceChild("base",CubeListBuilder.create()
            .texOffs(0,0).addBox(-12F,-5F,-12F,24F,2F,24F,new CubeDeformation(0F))
            .texOffs(98,0).addBox(-12F,-17F,-12F,24F,12F,2F,new CubeDeformation(0F))
            .texOffs(152,0).addBox(-12F,-17F,10F,24F,12F,2F,new CubeDeformation(0F))
            .texOffs(206,0).addBox(-12F,-17F,-10F,2F,12F,20F,new CubeDeformation(0F))
            .texOffs(0,34).addBox(10F,-17F,-10F,2F,12F,20F,new CubeDeformation(0F))
            .texOffs(46,34).addBox(-9.93F,-5.93F,-9.94F,20F,1F,20F,new CubeDeformation(0F))
            .texOffs(226,34).addBox(-7F,-10F,-12.48F,14F,4F,1F,new CubeDeformation(0F))
            .texOffs(52,69).addBox(-3.9F,-4.15F,-3F,3F,4F,5F,new CubeDeformation(0F))
            .texOffs(70,69).addBox(1.9F,-4.21F,-3F,3F,4F,5F,new CubeDeformation(0F)),PartPose.offset(0F,48F,0F));
        PartDefinition lid=root.addOrReplaceChild("lid",CubeListBuilder.create()
            .texOffs(128,34).addBox(-12F,-9F,-24F,24F,9F,24F,new CubeDeformation(0F)),PartPose.offset(0F,31F,12F));
        PartDefinition head=lid.addOrReplaceChild("head",CubeListBuilder.create()
            .texOffs(0,69).addBox(-7F,-9F,-6.9F,14F,9F,11F,new CubeDeformation(0F)),PartPose.offset(0F,-7.5F,-18F));
        PartDefinition sword_arm=base.addOrReplaceChild("sword_arm",CubeListBuilder.create()
            .texOffs(88,69).addBox(-1.4F,-2F,-2F,4F,7F,4F,new CubeDeformation(0F))
            .texOffs(106,69).addBox(0.2F,4F,-3.4F,2F,4F,2F,new CubeDeformation(0F))
            .texOffs(116,69).addBox(-1.9F,3.8F,-4F,6F,1F,3F,new CubeDeformation(0F))
            .texOffs(136,69).addBox(0F,-7F,-3.6F,2F,11F,1F,new CubeDeformation(0F)),PartPose.offset(13F,-11F,-2F));
        PartDefinition eye_glow=head.addOrReplaceChild("eye_glow",CubeListBuilder.create()
            .texOffs(144,69).addBox(-5F,-6.5F,-7.28F,3F,2F,1F,new CubeDeformation(0F))
            .texOffs(154,69).addBox(2F,-6.5F,-7.28F,3F,2F,1F,new CubeDeformation(0F)),PartPose.offset(0F,0F,0F));
        PartDefinition wing_left=base.addOrReplaceChild("wing_left",CubeListBuilder.create()
            .texOffs(164,69).addBox(-8.8F,-1.5F,-3F,9F,2F,9F,new CubeDeformation(0F))
            .texOffs(202,69).addBox(-13.65F,-1.15F,-1F,6F,2F,8F,new CubeDeformation(0F))
            .texOffs(232,69).addBox(-17.35F,-0.75F,2.07F,4F,2F,5F,new CubeDeformation(0F)),PartPose.offset(-12F,-12F,2F));
        PartDefinition wing_right=base.addOrReplaceChild("wing_right",CubeListBuilder.create()
            .texOffs(0,91).addBox(-0.2F,-1.5F,-3F,9F,2F,9F,new CubeDeformation(0F))
            .texOffs(38,91).addBox(8.45F,-1.15F,-1F,6F,2F,8F,new CubeDeformation(0F))
            .texOffs(68,91).addBox(14.1F,-0.75F,2.07F,4F,2F,5F,new CubeDeformation(0F)),PartPose.offset(12F,-12F,2F));
        return LayerDefinition.create(mesh,256,256);
    }
    public void setAnimation(float open,double time){
        lid.xRot=-(1F-(float)Math.pow(1F-open,3))*(float)Math.toRadians(82);
        float strength=Math.max(0F,(open-.25F)/.75F);
        sword_arm.xRot=-.38F*strength;
        wing_left.zRot=-(.42F+.46F*(float)Math.sin(time*.5D)*strength);
        wing_left.yRot=-.16F*(float)Math.sin(time*.19D)*strength;
        wing_right.zRot=(.42F+.46F*(float)Math.sin(time*.5D)*strength);
        wing_right.yRot=.16F*(float)Math.sin(time*.19D)*strength;
    }
    public void render(PoseStack pose,MultiBufferSource buffers,ResourceLocation texture,int light,int overlay){
        pose.pushPose(); pose.scale(.5F,.5F,.5F);
        VertexConsumer solid=buffers.getBuffer(RenderType.entityCutoutNoCull(texture));
        eye_glow.visible=false;
        wing_left.visible=false;
        wing_right.visible=false;
        try {base.render(pose,solid,light,overlay);lid.render(pose,solid,light,overlay);}
        finally {eye_glow.visible=true;wing_left.visible=true;wing_right.visible=true;}
        pose.pushPose();lid.translateAndRotate(pose);head.translateAndRotate(pose);
        eye_glow.render(pose,buffers.getBuffer(RenderType.entityCutoutNoCull(texture)),LightTexture.FULL_BRIGHT,overlay);pose.popPose();
        pose.pushPose();base.translateAndRotate(pose);
        wing_left.render(pose,buffers.getBuffer(RenderType.entityTranslucent(texture)),light,overlay);pose.popPose();
        pose.pushPose();base.translateAndRotate(pose);
        wing_right.render(pose,buffers.getBuffer(RenderType.entityTranslucent(texture)),light,overlay);pose.popPose();
        pose.popPose();
    }
}
