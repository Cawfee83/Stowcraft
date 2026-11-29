package com.cawfee83.stowcraft.hostility.witch;
import com.cawfee83.stowcraft.Stowcraft;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.geom.*;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.resources.ResourceLocation;
public final class WitchChestModel {
    public static final ModelLayerLocation LAYER_LOCATION=new ModelLayerLocation(new ResourceLocation(Stowcraft.MODID,"witch_chest"),"main");
    private final ModelPart base,lid,arm_left,arm_right;
    private float openness;
    private double animationTime;
    public WitchChestModel(ModelPart root){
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
            .texOffs(106,68).addBox(-1.5F,-20F,-16.2F,3F,7F,4F,new CubeDeformation(0F))
            .texOffs(122,68).addBox(0.35F,-15.1F,-16.65F,1F,1F,1F,new CubeDeformation(0F))
            .texOffs(128,68).addBox(-7F,-14F,-13.58F,14F,4F,1F,new CubeDeformation(0F))
            .texOffs(160,68).addBox(-8F,-5F,-2.5F,5F,4F,4F,new CubeDeformation(0F))
            .texOffs(180,68).addBox(-8.3F,-2.04F,-3.2F,6F,2F,6F,new CubeDeformation(0F))
            .texOffs(206,68).addBox(3F,-5F,-2.5F,5F,4F,4F,new CubeDeformation(0F))
            .texOffs(226,68).addBox(2.7F,-2.11F,-3.2F,6F,2F,6F,new CubeDeformation(0F)),PartPose.offset(0F,48F,0F));
        PartDefinition lid=root.addOrReplaceChild("lid",CubeListBuilder.create()
            .texOffs(0,68).addBox(-13F,-10F,-26F,26F,10F,26F,new CubeDeformation(0F))
            .texOffs(72,106).addBox(-14.9F,-11.8F,-27.8F,30F,2F,30F,new CubeDeformation(0F))
            .texOffs(0,140).addBox(-8.3F,-16.65F,-21.1F,17F,5F,17F,new CubeDeformation(0F))
            .texOffs(70,140).addBox(-8.6F,-14F,-21.4F,18F,2F,18F,new CubeDeformation(0F))
            .texOffs(144,140).addBox(-6.1F,-20.5F,-19.2F,12F,4F,12F,new CubeDeformation(0F))
            .texOffs(194,140).addBox(-2.8F,-24.3F,-16.1F,6F,4F,6F,new CubeDeformation(0F)),PartPose.offset(0F,28F,13F));
        PartDefinition arm_left=base.addOrReplaceChild("arm_left",CubeListBuilder.create()
            .texOffs(0,106).addBox(-3.15F,-0.1F,-2F,4F,9F,4F,new CubeDeformation(0F))
            .texOffs(18,106).addBox(-3.06F,7.8F,-2.12F,4F,3F,4F,new CubeDeformation(0F)),PartPose.offset(-13.35F,-16F,-1F));
        PartDefinition arm_right=base.addOrReplaceChild("arm_right",CubeListBuilder.create()
            .texOffs(36,106).addBox(-0.85F,-0.1F,-2F,4F,9F,4F,new CubeDeformation(0F))
            .texOffs(54,106).addBox(-0.76F,7.8F,-2.12F,4F,3F,4F,new CubeDeformation(0F)),PartPose.offset(13.35F,-16F,-1F));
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
