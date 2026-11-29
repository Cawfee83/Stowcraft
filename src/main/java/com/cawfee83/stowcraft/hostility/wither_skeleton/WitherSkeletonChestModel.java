package com.cawfee83.stowcraft.hostility.wither_skeleton;
import com.cawfee83.stowcraft.Stowcraft;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.geom.*;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.resources.ResourceLocation;
public final class WitherSkeletonChestModel {
    public static final ModelLayerLocation LAYER_LOCATION=new ModelLayerLocation(new ResourceLocation(Stowcraft.MODID,"wither_skeleton_chest"),"main");
    private final ModelPart base,lid,arm_left,arm_right;
    private float openness;
    private double animationTime;
    public WitherSkeletonChestModel(ModelPart root){
        base=root.getChild("base");
        lid=root.getChild("lid");
        arm_left=base.getChild("arm_left");
        arm_right=base.getChild("arm_right");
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
            .texOffs(106,68).addBox(-8F,-12F,-13.58F,16F,4F,1F,new CubeDeformation(0F))
            .texOffs(142,68).addBox(-8F,-5F,-2.5F,3F,4F,4F,new CubeDeformation(0F))
            .texOffs(158,68).addBox(-8.3F,-2.04F,-3.2F,4F,2F,6F,new CubeDeformation(0F))
            .texOffs(180,68).addBox(5F,-5F,-2.5F,3F,4F,4F,new CubeDeformation(0F))
            .texOffs(196,68).addBox(4.7F,-2.11F,-3.2F,4F,2F,6F,new CubeDeformation(0F)),PartPose.offset(0F,48F,0F));
        PartDefinition lid=root.addOrReplaceChild("lid",CubeListBuilder.create()
            .texOffs(0,68).addBox(-13F,-10F,-26F,26F,10F,26F,new CubeDeformation(0F)),PartPose.offset(0F,28F,13F));
        PartDefinition arm_left=base.addOrReplaceChild("arm_left",CubeListBuilder.create()
            .texOffs(218,68).addBox(-2.15F,-0.1F,-2F,3F,9F,4F,new CubeDeformation(0F)),PartPose.offset(-13.35F,-16F,-1F));
        PartDefinition arm_right=base.addOrReplaceChild("arm_right",CubeListBuilder.create()
            .texOffs(234,68).addBox(-0.85F,-0.1F,-2F,3F,9F,4F,new CubeDeformation(0F)),PartPose.offset(13.35F,-16F,-1F));
        return LayerDefinition.create(mesh,256,256);
    }
    public void setAnimation(float open,double time){
        openness=open; animationTime=time;
        lid.xRot=-(1F-(float)Math.pow(1F-open,3))*(float)Math.toRadians(85);
        float strength=Math.max(0F,(open-.30F)/.70F);
        arm_left.xRot=-.42F*strength;
        arm_right.xRot=-.42F*strength+.07F*(float)Math.sin(time*.24D)*strength;
    }
    public void render(PoseStack pose,MultiBufferSource buffers,ResourceLocation texture,int light,int overlay){
        pose.pushPose(); pose.scale(.5F,.5F,.5F);
        VertexConsumer solid=buffers.getBuffer(RenderType.entityCutoutNoCull(texture));

        try {
            base.render(pose,solid,light,overlay);
            lid.render(pose,solid,light,overlay);
        } finally {

        }
        pose.popPose();
    }
}
