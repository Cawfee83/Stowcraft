package com.cawfee83.stowcraft.husbandry.bee;
import com.cawfee83.stowcraft.Stowcraft;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.geom.*;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
public final class BeeChestModel {
    public static final ModelLayerLocation LAYER_LOCATION=new ModelLayerLocation(new ResourceLocation(Stowcraft.MODID,"bee_chest"),"main");
    private final ModelPart base,lid,leftWing,rightWing;
    public BeeChestModel(ModelPart root){base=root.getChild("base");lid=root.getChild("lid");leftWing=lid.getChild("wing_left");rightWing=lid.getChild("wing_right");}
    public static LayerDefinition createBodyLayer(){
        MeshDefinition mesh=new MeshDefinition();PartDefinition root=mesh.getRoot();
        root.addOrReplaceChild("base",CubeListBuilder.create().texOffs(0, 0).addBox(7.4F, -6.16F, -7.6F, 2F, 6F, 2F,new CubeDeformation(0F))
                .texOffs(10, 0).addBox(6F, -2.1F, -8.2F, 4F, 2F, 4F,new CubeDeformation(0F))
                .texOffs(28, 0).addBox(-9.4F, -6.194F, -7.6F, 2F, 6F, 2F,new CubeDeformation(0F))
                .texOffs(38, 0).addBox(-10.8F, -2.126F, -8.2F, 4F, 2F, 4F,new CubeDeformation(0F))
                .texOffs(56, 0).addBox(7.4F, -6.206F, -0.2F, 2F, 6F, 2F,new CubeDeformation(0F))
                .texOffs(66, 0).addBox(6F, -2.138F, -0.8F, 4F, 2F, 4F,new CubeDeformation(0F))
                .texOffs(84, 0).addBox(-9.4F, -6.24F, -0.2F, 2F, 6F, 2F,new CubeDeformation(0F))
                .texOffs(94, 0).addBox(-10.8F, -2.164F, -0.8F, 4F, 2F, 4F,new CubeDeformation(0F))
                .texOffs(112, 0).addBox(7.4F, -6.252F, 7.2F, 2F, 6F, 2F,new CubeDeformation(0F))
                .texOffs(122, 0).addBox(6F, -2.176F, 6.6F, 4F, 2F, 4F,new CubeDeformation(0F))
                .texOffs(140, 0).addBox(-9.4F, -6.286F, 7.2F, 2F, 6F, 2F,new CubeDeformation(0F))
                .texOffs(150, 0).addBox(-10.8F, -2.202F, 6.6F, 4F, 2F, 4F,new CubeDeformation(0F))
                .texOffs(168, 0).addBox(-11F, -7.4F, -10F, 22F, 2F, 22F,new CubeDeformation(0F))
                .texOffs(0, 26).addBox(-11.018F, -16.8F, -9.982F, 22F, 10F, 2F,new CubeDeformation(0F))
                .texOffs(50, 26).addBox(-11.04F, -16.86F, 10.018F, 22F, 10F, 2F,new CubeDeformation(0F))
                .texOffs(100, 26).addBox(9.04F, -16.9F, -8.1F, 2F, 10F, 18F,new CubeDeformation(0F))
                .texOffs(142, 26).addBox(-11.04F, -16.94F, -8.06F, 2F, 10F, 18F,new CubeDeformation(0F))
                .texOffs(184, 26).addBox(-9.1F, -9.02F, -8F, 18F, 2F, 18F,new CubeDeformation(0F))
                .texOffs(0, 56).addBox(-8.5F, -15.2F, -11.4F, 18F, 8F, 2F,new CubeDeformation(0F))
                .texOffs(42, 56).addBox(-7F, -12.7F, -12.24F, 14F, 4F, 2F,new CubeDeformation(0F))
                .texOffs(76, 56).addBox(-3.2F, -15.3F, 11.3F, 6F, 4F, 2F,new CubeDeformation(0F))
                .texOffs(94, 56).addBox(-1F, -14.2F, 13.12F, 2F, 2F, 2F,new CubeDeformation(0F)),PartPose.offset(0F, 48F, 0F));
        PartDefinition lidPart = root.addOrReplaceChild("lid",CubeListBuilder.create().texOffs(104, 56).addBox(-10.96F, -6.16F, -22F, 22F, 6F, 22F,new CubeDeformation(0F))
                .texOffs(194, 56).addBox(-8.46F, -7.66F, -25.5F, 18F, 8F, 6F,new CubeDeformation(0F))
                .texOffs(244, 56).addBox(5.6F, -10.76F, -23.8F, 2F, 4F, 2F,new CubeDeformation(0F))
                .texOffs(0, 86).addBox(4.1F, -11.86F, -24.3F, 4F, 2F, 2F,new CubeDeformation(0F))
                .texOffs(14, 86).addBox(-7.6F, -10.798F, -23.8F, 2F, 4F, 2F,new CubeDeformation(0F))
                .texOffs(24, 86).addBox(-9.1F, -11.902F, -24.3F, 4F, 2F, 2F,new CubeDeformation(0F)),PartPose.offset(0F, 30.96F, 12F));
        lidPart.addOrReplaceChild("wing_left",CubeListBuilder.create().texOffs(38, 86).addBox(-0.6F, -1.9F, -1.6F, 6F, 2F, 4F,new CubeDeformation(0F))
                .texOffs(60, 86).addBox(1.4F, -3.04F, 0.9F, 10F, 2F, 10F,new CubeDeformation(0F))
                .texOffs(102, 86).addBox(3F, -3.06F, 9.8F, 8F, 2F, 2F,new CubeDeformation(0F)),PartPose.offset(3F, -6.16F, -12F));
        lidPart.addOrReplaceChild("wing_right",CubeListBuilder.create().texOffs(124, 86).addBox(-5.4F, -1.95F, -1.6F, 6F, 2F, 4F,new CubeDeformation(0F))
                .texOffs(146, 86).addBox(-11.4F, -3.09F, 0.9F, 10F, 2F, 10F,new CubeDeformation(0F))
                .texOffs(188, 86).addBox(-11F, -3.11F, 9.8F, 8F, 2F, 2F,new CubeDeformation(0F)),PartPose.offset(-3F, -6.16F, -12F));
        return LayerDefinition.create(mesh,256,256);
    }
    public void setAnimation(float open,double time){
        lid.xRot=-(1F-(float)Math.pow(1F-open,3))*(float)Math.toRadians(85);
        float strength=Math.max(0F,(open-.35F)/.65F);
        float flap=(.40F+.34F*(float)Math.sin(time*2.3D))*strength;
        leftWing.zRot=-flap;rightWing.zRot=flap;
    }
    public void render(PoseStack pose,MultiBufferSource buffers,ResourceLocation texture,int light,int overlay){
        pose.pushPose();pose.scale(.5F,.5F,.5F);
        leftWing.visible=false;rightWing.visible=false;
        try {VertexConsumer solid=buffers.getBuffer(RenderType.entityCutoutNoCull(texture));base.render(pose,solid,light,overlay);lid.render(pose,solid,light,overlay);}
        finally {leftWing.visible=true;rightWing.visible=true;}
        pose.pushPose();lid.translateAndRotate(pose);
        VertexConsumer translucent=buffers.getBuffer(RenderType.entityTranslucent(texture));
        leftWing.render(pose,translucent,light,overlay);rightWing.render(pose,translucent,light,overlay);
        pose.popPose();pose.popPose();
    }
}
