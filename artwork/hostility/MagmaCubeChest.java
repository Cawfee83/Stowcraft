package com.cawfee83.stowcraft.hostility.magma_cube;
import com.cawfee83.stowcraft.Stowcraft;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.geom.*;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.resources.ResourceLocation;
public final class MagmaCubeChestModel {
    public static final ModelLayerLocation LAYER_LOCATION=new ModelLayerLocation(new ResourceLocation(Stowcraft.MODID,"magma_cube_chest"),"main");
    private final ModelPart base,lid,band_0,band_1,band_2,eye_glow,seam_glow;
    private float openness;
    private double animationTime;
    public MagmaCubeChestModel(ModelPart root){
        base=root.getChild("base");
        lid=root.getChild("lid");
        band_0=base.getChild("band_0");
        band_1=base.getChild("band_1");
        band_2=base.getChild("band_2");
        eye_glow=lid.getChild("eye_glow");
        seam_glow=base.getChild("seam_glow");
    }
    public static LayerDefinition createBodyLayer(){
        MeshDefinition mesh=new MeshDefinition(); PartDefinition root=mesh.getRoot();
        PartDefinition base=root.addOrReplaceChild("base",CubeListBuilder.create()
            .texOffs(0,0).addBox(-12.82F,-3F,-12.8F,25F,2F,25F,new CubeDeformation(0F))
            .texOffs(102,0).addBox(-13.1F,-20.31F,-13.13F,26F,17.54F,2F,new CubeDeformation(0F))
            .texOffs(160,0).addBox(-12.9F,-20.31F,11.12F,26F,17.49F,2F,new CubeDeformation(0F))
            .texOffs(0,29).addBox(-13.2F,-20.31F,-11.23F,2F,17.44F,22F,new CubeDeformation(0F))
            .texOffs(50,29).addBox(11.2F,-20.31F,-10.95F,2F,17.39F,22F,new CubeDeformation(0F))
            .texOffs(100,29).addBox(-11.15F,-4.15F,-11.14F,22F,1F,22F,new CubeDeformation(0F))
            .texOffs(190,29).addBox(-7.4F,-10F,-14.25F,15F,4F,1F,new CubeDeformation(0F))
            .texOffs(224,29).addBox(-9.4F,-9.35F,-13.93F,2F,3F,1F,new CubeDeformation(0F))
            .texOffs(232,29).addBox(7.63F,-9.4F,-13.87F,2F,3F,1F,new CubeDeformation(0F)),PartPose.offset(0F,48F,0F));
        PartDefinition band_0=base.addOrReplaceChild("band_0",CubeListBuilder.create()
            .texOffs(106,70).addBox(-13.3F,-2F,-13.68F,26F,2F,1F,new CubeDeformation(0F))
            .texOffs(162,70).addBox(-13.1F,-2.12F,12.77F,26F,2F,1F,new CubeDeformation(0F))
            .texOffs(0,103).addBox(-13.77F,-2.24F,-12.63F,1F,2F,25F,new CubeDeformation(0F))
            .texOffs(54,103).addBox(12.88F,-2.36F,-12.58F,1F,2F,25F,new CubeDeformation(0F)),PartPose.offset(0F,-4.1F,0F));
        PartDefinition band_1=base.addOrReplaceChild("band_1",CubeListBuilder.create()
            .texOffs(108,103).addBox(-13.2F,-2F,-13.68F,26F,2F,1F,new CubeDeformation(0F))
            .texOffs(164,103).addBox(-13.1F,-2.12F,12.77F,26F,2F,1F,new CubeDeformation(0F))
            .texOffs(0,132).addBox(-13.77F,-2.24F,-12.63F,1F,2F,25F,new CubeDeformation(0F))
            .texOffs(54,132).addBox(12.88F,-2.36F,-12.58F,1F,2F,25F,new CubeDeformation(0F)),PartPose.offset(0F,-8.6F,0F));
        PartDefinition band_2=base.addOrReplaceChild("band_2",CubeListBuilder.create()
            .texOffs(108,132).addBox(-13.01F,-2F,-13.68F,26F,2F,1F,new CubeDeformation(0F))
            .texOffs(164,132).addBox(-13.1F,-2.12F,12.77F,26F,2F,1F,new CubeDeformation(0F))
            .texOffs(0,161).addBox(-13.77F,-2.24F,-12.63F,1F,2F,25F,new CubeDeformation(0F))
            .texOffs(54,161).addBox(12.88F,-2.36F,-12.58F,1F,2F,25F,new CubeDeformation(0F)),PartPose.offset(0F,-13.1F,0F));
        PartDefinition seam_glow=base.addOrReplaceChild("seam_glow",CubeListBuilder.create()
            .texOffs(136,161).addBox(-12.1F,-4.4F,-13.39F,24F,1F,1F,new CubeDeformation(0F))
            .texOffs(188,161).addBox(-12.1F,-8.95F,-13.39F,24F,1F,1F,new CubeDeformation(0F))
            .texOffs(0,190).addBox(-12.1F,-13.5F,-13.39F,24F,1F,1F,new CubeDeformation(0F)),PartPose.offset(0F,0F,0F));
        PartDefinition lid=root.addOrReplaceChild("lid",CubeListBuilder.create()
            .texOffs(0,70).addBox(-13F,-5.03F,-26F,26F,5F,26F,new CubeDeformation(0F)),PartPose.offset(0F,27.72F,13F));
        PartDefinition eye_glow=lid.addOrReplaceChild("eye_glow",CubeListBuilder.create()
            .texOffs(108,161).addBox(-8F,-4F,-26.47F,5F,2F,1F,new CubeDeformation(0F))
            .texOffs(122,161).addBox(3F,-4F,-26.47F,5F,2F,1F,new CubeDeformation(0F)),PartPose.offset(0F,0F,0F));
        return LayerDefinition.create(mesh,256,256);
    }
    public void setAnimation(float open,double time){
        openness=open; animationTime=time;
        lid.xRot=-(1F-(float)Math.pow(1F-open,3))*(float)Math.toRadians(85);
        float strength=Math.max(0F,(open-.30F)/.70F);
        band_0.y=-4.1F-0F*(.5F+.5F*(float)Math.sin(time*.2D))*strength;
        band_1.y=-8.6F-0.9F*(.5F+.5F*(float)Math.sin(time*.2D))*strength;
        band_2.y=-13.1F-1.8F*(.5F+.5F*(float)Math.sin(time*.2D))*strength;
    }
    public void render(PoseStack pose,MultiBufferSource buffers,ResourceLocation texture,int light,int overlay){
        pose.pushPose(); pose.scale(.5F,.5F,.5F);
        VertexConsumer solid=buffers.getBuffer(RenderType.entityCutoutNoCull(texture));
        eye_glow.visible=false;
        seam_glow.visible=false;
        try {
            base.render(pose,solid,light,overlay);
            lid.render(pose,solid,light,overlay);
        } finally {
            eye_glow.visible=true;
            seam_glow.visible=true;
        }
        pose.pushPose(); lid.translateAndRotate(pose);
        eye_glow.render(pose,buffers.getBuffer(RenderType.entityCutoutNoCull(texture)),LightTexture.FULL_BRIGHT,overlay);
        pose.popPose();
        pose.pushPose(); base.translateAndRotate(pose);
        seam_glow.render(pose,buffers.getBuffer(RenderType.entityCutoutNoCull(texture)),LightTexture.FULL_BRIGHT,overlay);
        pose.popPose();
        pose.popPose();
    }
}
