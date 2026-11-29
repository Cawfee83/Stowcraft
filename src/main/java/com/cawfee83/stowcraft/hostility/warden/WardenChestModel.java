package com.cawfee83.stowcraft.hostility.warden;
import com.cawfee83.stowcraft.Stowcraft;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.geom.*;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.resources.ResourceLocation;
public final class WardenChestModel {
    public static final ModelLayerLocation LAYER_LOCATION=new ModelLayerLocation(new ResourceLocation(Stowcraft.MODID,"warden_chest"),"main");
    private final ModelPart base,lid,arm_left,arm_right,tendril_left,tendril_right,heart_glow;
    private float openness;
    private double animationTime;
    public WardenChestModel(ModelPart root){
        base=root.getChild("base");
        lid=root.getChild("lid");
        arm_left=base.getChild("arm_left");
        arm_right=base.getChild("arm_right");
        tendril_left=lid.getChild("tendril_left");
        tendril_right=lid.getChild("tendril_right");
        heart_glow=base.getChild("heart_glow");
    }
    public static LayerDefinition createBodyLayer(){
        MeshDefinition mesh=new MeshDefinition(); PartDefinition root=mesh.getRoot();
        PartDefinition base=root.addOrReplaceChild("base",CubeListBuilder.create()
            .texOffs(0,0).addBox(-14F,-6F,-14F,28F,2F,28F,new CubeDeformation(0F))
            .texOffs(114,0).addBox(-14F,-20F,-14F,28F,14F,2F,new CubeDeformation(0F))
            .texOffs(176,0).addBox(-14F,-20F,12F,28F,14F,2F,new CubeDeformation(0F))
            .texOffs(0,32).addBox(-14F,-20F,-12F,2F,14F,24F,new CubeDeformation(0F))
            .texOffs(54,32).addBox(12F,-20F,-12F,2F,14F,24F,new CubeDeformation(0F))
            .texOffs(108,32).addBox(-11.92F,-6.96F,-11.94F,24F,1F,24F,new CubeDeformation(0F))
            .texOffs(114,72).addBox(-8F,-13F,-14.58F,16F,4F,1F,new CubeDeformation(0F))
            .texOffs(150,72).addBox(-8F,-5F,-2.5F,6F,4F,4F,new CubeDeformation(0F))
            .texOffs(172,72).addBox(-8.3F,-2.04F,-3.2F,7F,2F,6F,new CubeDeformation(0F))
            .texOffs(200,72).addBox(2F,-5F,-2.5F,6F,4F,4F,new CubeDeformation(0F))
            .texOffs(222,72).addBox(1.7F,-2.11F,-3.2F,7F,2F,6F,new CubeDeformation(0F)),PartPose.offset(0F,48F,0F));
        PartDefinition lid=root.addOrReplaceChild("lid",CubeListBuilder.create()
            .texOffs(0,72).addBox(-14F,-10F,-28F,28F,10F,28F,new CubeDeformation(0F)),PartPose.offset(0F,28F,14F));
        PartDefinition arm_left=base.addOrReplaceChild("arm_left",CubeListBuilder.create()
            .texOffs(0,112).addBox(-4.15F,-0.1F,-2F,5F,9F,4F,new CubeDeformation(0F))
            .texOffs(20,112).addBox(-4.06F,7.8F,-2.12F,5F,3F,4F,new CubeDeformation(0F)),PartPose.offset(-14.35F,-16F,-1F));
        PartDefinition arm_right=base.addOrReplaceChild("arm_right",CubeListBuilder.create()
            .texOffs(40,112).addBox(-0.85F,-0.1F,-2F,5F,9F,4F,new CubeDeformation(0F))
            .texOffs(60,112).addBox(-0.76F,7.8F,-2.12F,5F,3F,4F,new CubeDeformation(0F)),PartPose.offset(14.35F,-16F,-1F));
        PartDefinition tendril_left=lid.addOrReplaceChild("tendril_left",CubeListBuilder.create()
            .texOffs(80,112).addBox(-3.5F,-6.1F,-2.1F,4F,7F,4F,new CubeDeformation(0F))
            .texOffs(98,112).addBox(-6F,-8.7F,-1.8F,6F,3F,3F,new CubeDeformation(0F)),PartPose.offset(-13.5F,-5F,-15F));
        PartDefinition tendril_right=lid.addOrReplaceChild("tendril_right",CubeListBuilder.create()
            .texOffs(118,112).addBox(-0.5F,-6.1F,-2.1F,4F,7F,4F,new CubeDeformation(0F))
            .texOffs(136,112).addBox(0.1F,-8.7F,-1.8F,6F,3F,3F,new CubeDeformation(0F)),PartPose.offset(13.5F,-5F,-15F));
        PartDefinition heart_glow=base.addOrReplaceChild("heart_glow",CubeListBuilder.create()
            .texOffs(156,112).addBox(-11.1F,-15.1F,-14.38F,7F,1F,1F,new CubeDeformation(0F))
            .texOffs(174,112).addBox(4.1F,-15.18F,-14.48F,7F,1F,1F,new CubeDeformation(0F))
            .texOffs(192,112).addBox(-11.1F,-16.75F,-14.38F,7F,1F,1F,new CubeDeformation(0F))
            .texOffs(210,112).addBox(4.1F,-16.83F,-14.48F,7F,1F,1F,new CubeDeformation(0F))
            .texOffs(228,112).addBox(-11.1F,-18.4F,-14.38F,7F,1F,1F,new CubeDeformation(0F))
            .texOffs(0,127).addBox(4.1F,-18.48F,-14.48F,7F,1F,1F,new CubeDeformation(0F))
            .texOffs(18,127).addBox(-1.5F,-18.1F,-14.6F,3F,3F,1F,new CubeDeformation(0F)),PartPose.offset(0F,0F,0F));
        return LayerDefinition.create(mesh,256,256);
    }
    public void setAnimation(float open,double time){
        openness=open; animationTime=time;
        lid.xRot=-(1F-(float)Math.pow(1F-open,3))*(float)Math.toRadians(85);
        float strength=Math.max(0F,(open-.30F)/.70F);
        arm_left.xRot=-.65F*strength;
        arm_right.xRot=-.65F*strength+.07F*(float)Math.sin(time*.24D)*strength;
        tendril_left.zRot=-.12F*(float)Math.sin(time*.2D)*strength;
        tendril_right.zRot=.12F*(float)Math.sin(time*.2D)*strength;
        heart_glow.xScale=1F+.035F*(float)Math.sin(time*.32D)*strength;
        heart_glow.yScale=1F+.035F*(float)Math.sin(time*.32D)*strength;
    }
    public void render(PoseStack pose,MultiBufferSource buffers,ResourceLocation texture,int light,int overlay){
        pose.pushPose(); pose.scale(.5F,.5F,.5F);
        VertexConsumer solid=buffers.getBuffer(RenderType.entityCutoutNoCull(texture));
        heart_glow.visible=false;
        try {
            base.render(pose,solid,light,overlay);
            lid.render(pose,solid,light,overlay);
        } finally {
            heart_glow.visible=true;
        }
        pose.pushPose(); base.translateAndRotate(pose);
        heart_glow.render(pose,buffers.getBuffer(RenderType.entityCutoutNoCull(texture)),LightTexture.FULL_BRIGHT,overlay);
        pose.popPose();
        pose.popPose();
    }
}
