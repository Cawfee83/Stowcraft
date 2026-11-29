package com.cawfee83.stowcraft.hostility.phantom;
import com.cawfee83.stowcraft.Stowcraft;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.geom.*;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.resources.ResourceLocation;
public final class PhantomChestModel {
    public static final ModelLayerLocation LAYER_LOCATION=new ModelLayerLocation(new ResourceLocation(Stowcraft.MODID,"phantom_chest"),"main");
    private final ModelPart base,lid,head,tail,eye_glow,wing_left,wing_right;
    public PhantomChestModel(ModelPart root){
        base=root.getChild("base");
        lid=root.getChild("lid");
        head=lid.getChild("head");
        tail=base.getChild("tail");
        eye_glow=head.getChild("eye_glow");
        wing_left=base.getChild("wing_left");
        wing_right=base.getChild("wing_right");
    }
    public static LayerDefinition createBodyLayer(){
        MeshDefinition mesh=new MeshDefinition(); PartDefinition root=mesh.getRoot();
        PartDefinition base=root.addOrReplaceChild("base",CubeListBuilder.create()
            .texOffs(0,0).addBox(-12F,-4F,-12F,24F,2F,24F,new CubeDeformation(0F))
            .texOffs(98,0).addBox(-12F,-12F,-12F,24F,8F,2F,new CubeDeformation(0F))
            .texOffs(152,0).addBox(-12F,-12F,10F,24F,8F,2F,new CubeDeformation(0F))
            .texOffs(206,0).addBox(-12F,-12F,-10F,2F,8F,20F,new CubeDeformation(0F))
            .texOffs(0,30).addBox(10F,-12F,-10F,2F,8F,20F,new CubeDeformation(0F))
            .texOffs(46,30).addBox(-9.93F,-4.93F,-9.94F,20F,1F,20F,new CubeDeformation(0F))
            .texOffs(226,30).addBox(-7F,-9F,-12.48F,14F,4F,1F,new CubeDeformation(0F))
            .texOffs(56,62).addBox(-7F,-3.07F,-4F,3F,3F,6F,new CubeDeformation(0F))
            .texOffs(76,62).addBox(4F,-3.16F,-4F,3F,3F,6F,new CubeDeformation(0F)),PartPose.offset(0F,48F,0F));
        PartDefinition lid=root.addOrReplaceChild("lid",CubeListBuilder.create()
            .texOffs(128,30).addBox(-12F,-6F,-24F,24F,6F,24F,new CubeDeformation(0F)),PartPose.offset(0F,36F,12F));
        PartDefinition head=lid.addOrReplaceChild("head",CubeListBuilder.create()
            .texOffs(0,62).addBox(-8F,-6F,-6.9F,16F,6F,11F,new CubeDeformation(0F)),PartPose.offset(0F,-5F,-18F));
        PartDefinition tail=base.addOrReplaceChild("tail",CubeListBuilder.create()
            .texOffs(96,62).addBox(-3F,-1F,0F,6F,2F,10F,new CubeDeformation(0F))
            .texOffs(130,62).addBox(-2F,-0.7F,9.5F,4F,2F,6F,new CubeDeformation(0F)),PartPose.offset(0F,-6F,11F));
        PartDefinition eye_glow=head.addOrReplaceChild("eye_glow",CubeListBuilder.create()
            .texOffs(152,62).addBox(-6F,-4.5F,-7.28F,4F,2F,1F,new CubeDeformation(0F))
            .texOffs(164,62).addBox(2F,-4.5F,-7.28F,4F,2F,1F,new CubeDeformation(0F)),PartPose.offset(0F,0F,0F));
        PartDefinition wing_left=base.addOrReplaceChild("wing_left",CubeListBuilder.create()
            .texOffs(176,62).addBox(-10.8F,-1.5F,-3F,11F,2F,9F,new CubeDeformation(0F))
            .texOffs(218,62).addBox(-15.65F,-1.15F,-1F,6F,2F,8F,new CubeDeformation(0F))
            .texOffs(0,81).addBox(-19.35F,-0.75F,2.07F,4F,2F,5F,new CubeDeformation(0F))
            .texOffs(20,81).addBox(-1F,-2.05F,-2.9F,2F,1F,7F,new CubeDeformation(0F))
            .texOffs(40,81).addBox(-6F,-1.88F,-0.7F,2F,1F,6F,new CubeDeformation(0F))
            .texOffs(58,81).addBox(-11F,-1.71F,1.5F,2F,1F,5F,new CubeDeformation(0F)),PartPose.offset(-12F,-10F,2F));
        PartDefinition wing_right=base.addOrReplaceChild("wing_right",CubeListBuilder.create()
            .texOffs(74,81).addBox(-0.2F,-1.5F,-3F,11F,2F,9F,new CubeDeformation(0F))
            .texOffs(116,81).addBox(10.45F,-1.15F,-1F,6F,2F,8F,new CubeDeformation(0F))
            .texOffs(146,81).addBox(16.1F,-0.75F,2.07F,4F,2F,5F,new CubeDeformation(0F))
            .texOffs(166,81).addBox(0F,-2.05F,-2.9F,2F,1F,7F,new CubeDeformation(0F))
            .texOffs(186,81).addBox(5F,-1.88F,-0.7F,2F,1F,6F,new CubeDeformation(0F))
            .texOffs(204,81).addBox(10F,-1.71F,1.5F,2F,1F,5F,new CubeDeformation(0F)),PartPose.offset(12F,-10F,2F));
        return LayerDefinition.create(mesh,256,256);
    }
    public void setAnimation(float open,double time){
        lid.xRot=-(1F-(float)Math.pow(1F-open,3))*(float)Math.toRadians(74);
        float strength=Math.max(0F,(open-.25F)/.75F);
        tail.xRot=.13F*(float)Math.sin(time*.2D)*strength;
        wing_left.zRot=-(.22F+.46F*(float)Math.sin(time*.3D)*strength);
        wing_left.yRot=-.16F*(float)Math.sin(time*.19D)*strength;
        wing_right.zRot=(.22F+.46F*(float)Math.sin(time*.3D)*strength);
        wing_right.yRot=.16F*(float)Math.sin(time*.19D)*strength;
    }
    public void render(PoseStack pose,MultiBufferSource buffers,ResourceLocation texture,int light,int overlay){
        pose.pushPose(); pose.scale(.5F,.5F,.5F);
        VertexConsumer solid=buffers.getBuffer(RenderType.entityCutoutNoCull(texture));
        eye_glow.visible=false;
        try {base.render(pose,solid,light,overlay);lid.render(pose,solid,light,overlay);}
        finally {eye_glow.visible=true;}
        pose.pushPose();lid.translateAndRotate(pose);head.translateAndRotate(pose);
        eye_glow.render(pose,buffers.getBuffer(RenderType.entityCutoutNoCull(texture)),LightTexture.FULL_BRIGHT,overlay);pose.popPose();
        pose.popPose();
    }
}
