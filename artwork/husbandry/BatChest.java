package com.cawfee83.stowcraft.husbandry.bat;
import com.cawfee83.stowcraft.Stowcraft;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.geom.*;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.resources.ResourceLocation;
public final class BatChestModel {
    public static final ModelLayerLocation LAYER_LOCATION=new ModelLayerLocation(new ResourceLocation(Stowcraft.MODID,"bat_chest"),"main");
    private final ModelPart base,lid,head,wing_left,wing_right;
    public BatChestModel(ModelPart root){
        base=root.getChild("base");
        lid=root.getChild("lid");
        head=lid.getChild("head");
        wing_left=base.getChild("wing_left");
        wing_right=base.getChild("wing_right");
    }
    public static LayerDefinition createBodyLayer(){
        MeshDefinition mesh=new MeshDefinition(); PartDefinition root=mesh.getRoot();
        PartDefinition base=root.addOrReplaceChild("base",CubeListBuilder.create()
            .texOffs(0,0).addBox(-12F,-5F,-12F,24F,2F,24F,new CubeDeformation(0F))
            .texOffs(98,0).addBox(-12F,-16F,-12F,24F,11F,2F,new CubeDeformation(0F))
            .texOffs(152,0).addBox(-12F,-16F,10F,24F,11F,2F,new CubeDeformation(0F))
            .texOffs(206,0).addBox(-12F,-16F,-10F,2F,11F,20F,new CubeDeformation(0F))
            .texOffs(0,33).addBox(10F,-16F,-10F,2F,11F,20F,new CubeDeformation(0F))
            .texOffs(46,33).addBox(-9.93F,-5.93F,-9.94F,20F,1F,20F,new CubeDeformation(0F))
            .texOffs(226,33).addBox(-7F,-11F,-12.48F,14F,4F,1F,new CubeDeformation(0F))
            .texOffs(76,66).addBox(-7F,-3.07F,-4F,3F,3F,6F,new CubeDeformation(0F))
            .texOffs(96,66).addBox(4F,-3.16F,-4F,3F,3F,6F,new CubeDeformation(0F)),PartPose.offset(0F,48F,0F));
        PartDefinition lid=root.addOrReplaceChild("lid",CubeListBuilder.create()
            .texOffs(128,33).addBox(-12F,-6F,-24F,24F,6F,24F,new CubeDeformation(0F)),PartPose.offset(0F,32F,12F));
        PartDefinition head=lid.addOrReplaceChild("head",CubeListBuilder.create()
            .texOffs(0,66).addBox(-6F,-8F,-6.9F,12F,8F,11F,new CubeDeformation(0F))
            .texOffs(48,66).addBox(-6.8F,-13.5F,-3F,3F,6F,3F,new CubeDeformation(0F))
            .texOffs(62,66).addBox(3.8F,-13.5F,-2.9F,3F,6F,3F,new CubeDeformation(0F)),PartPose.offset(0F,-4F,-18F));
        PartDefinition wing_left=base.addOrReplaceChild("wing_left",CubeListBuilder.create()
            .texOffs(116,66).addBox(-8.8F,-1.5F,-3F,9F,2F,9F,new CubeDeformation(0F))
            .texOffs(154,66).addBox(-13.65F,-1.15F,-1F,6F,2F,8F,new CubeDeformation(0F))
            .texOffs(184,66).addBox(-17.35F,-0.75F,2.07F,4F,2F,5F,new CubeDeformation(0F))
            .texOffs(204,66).addBox(-1F,-2.05F,-2.9F,2F,1F,7F,new CubeDeformation(0F))
            .texOffs(224,66).addBox(-6F,-1.88F,-0.7F,2F,1F,6F,new CubeDeformation(0F))
            .texOffs(242,66).addBox(-11F,-1.71F,1.5F,2F,1F,5F,new CubeDeformation(0F)),PartPose.offset(-12F,-11F,2F));
        PartDefinition wing_right=base.addOrReplaceChild("wing_right",CubeListBuilder.create()
            .texOffs(0,87).addBox(-0.2F,-1.5F,-3F,9F,2F,9F,new CubeDeformation(0F))
            .texOffs(38,87).addBox(8.45F,-1.15F,-1F,6F,2F,8F,new CubeDeformation(0F))
            .texOffs(68,87).addBox(14.1F,-0.75F,2.07F,4F,2F,5F,new CubeDeformation(0F))
            .texOffs(88,87).addBox(0F,-2.05F,-2.9F,2F,1F,7F,new CubeDeformation(0F))
            .texOffs(108,87).addBox(5F,-1.88F,-0.7F,2F,1F,6F,new CubeDeformation(0F))
            .texOffs(126,87).addBox(10F,-1.71F,1.5F,2F,1F,5F,new CubeDeformation(0F)),PartPose.offset(12F,-11F,2F));
        return LayerDefinition.create(mesh,256,256);
    }
    public void setAnimation(float open,double time){
        lid.xRot=-(1F-(float)Math.pow(1F-open,3))*(float)Math.toRadians(82);
        float strength=Math.max(0F,(open-.25F)/.75F);
        wing_left.zRot=-(.32F+.46F*(float)Math.sin(time*.42D)*strength);
        wing_left.yRot=-.16F*(float)Math.sin(time*.19D)*strength;
        wing_right.zRot=(.32F+.46F*(float)Math.sin(time*.42D)*strength);
        wing_right.yRot=.16F*(float)Math.sin(time*.19D)*strength;
    }
    public void render(PoseStack pose,MultiBufferSource buffers,ResourceLocation texture,int light,int overlay){
        pose.pushPose(); pose.scale(.5F,.5F,.5F);
        VertexConsumer solid=buffers.getBuffer(RenderType.entityCutoutNoCull(texture));

        try {base.render(pose,solid,light,overlay);lid.render(pose,solid,light,overlay);}
        finally {}
        pose.popPose();
    }
}
