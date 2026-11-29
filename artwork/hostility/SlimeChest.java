package com.cawfee83.stowcraft.hostility.slime;
import com.cawfee83.stowcraft.Stowcraft;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.geom.*;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.resources.ResourceLocation;
public final class SlimeChestModel {
    public static final ModelLayerLocation LAYER_LOCATION=new ModelLayerLocation(new ResourceLocation(Stowcraft.MODID,"slime_chest"),"main");
    private final ModelPart base,lid,glass_base,core,glass_lid;
    private float openness;
    private double animationTime;
    public SlimeChestModel(ModelPart root){
        base=root.getChild("base");
        lid=root.getChild("lid");
        glass_base=base.getChild("glass_base");
        core=base.getChild("core");
        glass_lid=lid.getChild("glass_lid");
    }
    public static LayerDefinition createBodyLayer(){
        MeshDefinition mesh=new MeshDefinition(); PartDefinition root=mesh.getRoot();
        PartDefinition base=root.addOrReplaceChild("base",CubeListBuilder.create()
            .texOffs(0,0).addBox(-12.82F,-3F,-12.8F,25F,2F,25F,new CubeDeformation(0F))
            .texOffs(158,29).addBox(-7.4F,-11F,-15.4F,15F,4F,1F,new CubeDeformation(0F))
            .texOffs(192,29).addBox(-9.4F,-10.35F,-15.08F,2F,3F,1F,new CubeDeformation(0F))
            .texOffs(200,29).addBox(7.63F,-10.4F,-15.02F,2F,3F,1F,new CubeDeformation(0F)),PartPose.offset(0F,48F,0F));
        PartDefinition lid=root.addOrReplaceChild("lid",CubeListBuilder.create()
            .texOffs(0,75).addBox(-13F,-3.03F,-26F,26F,3F,26F,new CubeDeformation(0F)),PartPose.offset(0F,27.72F,13F));
        PartDefinition glass_base=base.addOrReplaceChild("glass_base",CubeListBuilder.create()
            .texOffs(102,0).addBox(-14.2F,-20.7F,-14.18F,28F,18F,1F,new CubeDeformation(0F))
            .texOffs(162,0).addBox(-13.97F,-20.76F,13.18F,28F,18F,1F,new CubeDeformation(0F))
            .texOffs(0,29).addBox(-14.23F,-20.82F,-13.05F,1F,18F,26F,new CubeDeformation(0F))
            .texOffs(56,29).addBox(13.22F,-20.88F,-12.91F,1F,18F,26F,new CubeDeformation(0F)),PartPose.offset(0F,0F,0F));
        PartDefinition core=base.addOrReplaceChild("core",CubeListBuilder.create()
            .texOffs(112,29).addBox(-5.5F,-5F,-5.5F,11F,10F,11F,new CubeDeformation(0F)),PartPose.offset(0F,-9F,0F));
        PartDefinition glass_lid=lid.addOrReplaceChild("glass_lid",CubeListBuilder.create()
            .texOffs(106,75).addBox(-14.34F,-6.24F,-27.31F,28F,6F,28F,new CubeDeformation(0F)),PartPose.offset(0F,0F,0F));
        return LayerDefinition.create(mesh,256,256);
    }
    public void setAnimation(float open,double time){
        openness=open; animationTime=time;
        lid.xRot=-(1F-(float)Math.pow(1F-open,3))*(float)Math.toRadians(85);
        float strength=Math.max(0F,(open-.30F)/.70F);
        core.y=-18F-1F*(float)Math.sin(time*.29D)*strength;
        core.xScale=1F-.06F*(float)Math.sin(time*.29D)*strength;
        core.yScale=1F+.12F*(float)Math.sin(time*.29D)*strength;
        core.zScale=core.xScale;
    }
    public void render(PoseStack pose,MultiBufferSource buffers,ResourceLocation texture,int light,int overlay){
        pose.pushPose(); pose.scale(.5F,.5F,.5F);
        VertexConsumer solid=buffers.getBuffer(RenderType.entityCutoutNoCull(texture));
        glass_base.visible=false;
        glass_lid.visible=false;
        try {
            base.render(pose,solid,light,overlay);
            lid.render(pose,solid,light,overlay);
        } finally {
            glass_base.visible=true;
            glass_lid.visible=true;
        }
        pose.pushPose(); base.translateAndRotate(pose);
        glass_base.render(pose,buffers.getBuffer(RenderType.entityTranslucent(texture)),light,overlay);
        pose.popPose();
        pose.pushPose(); lid.translateAndRotate(pose);
        glass_lid.render(pose,buffers.getBuffer(RenderType.entityTranslucent(texture)),light,overlay);
        pose.popPose();
        pose.popPose();
    }
}
