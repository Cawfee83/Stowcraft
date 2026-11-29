package com.cawfee83.stowcraft.hostility.creeper;
import com.cawfee83.stowcraft.Stowcraft;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.geom.*;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.resources.ResourceLocation;
public final class CreeperChestModel {
    public static final ModelLayerLocation LAYER_LOCATION=new ModelLayerLocation(new ResourceLocation(Stowcraft.MODID,"creeper_chest"),"main");
    private final ModelPart base,lid,head;
    private float openness;
    private double animationTime;
    public CreeperChestModel(ModelPart root){
        base=root.getChild("base");
        lid=root.getChild("lid");
        head=lid.getChild("head");
    }
    public static LayerDefinition createBodyLayer(){
        MeshDefinition mesh=new MeshDefinition(); PartDefinition root=mesh.getRoot();
        PartDefinition base=root.addOrReplaceChild("base",CubeListBuilder.create()
            .texOffs(0,0).addBox(-11.82F,-8F,-11.8F,23F,2F,23F,new CubeDeformation(0F))
            .texOffs(94,0).addBox(-12.1F,-20.31F,-12.13F,24F,12.54F,2F,new CubeDeformation(0F))
            .texOffs(148,0).addBox(-11.9F,-20.31F,10.12F,24F,12.49F,2F,new CubeDeformation(0F))
            .texOffs(202,0).addBox(-12.2F,-20.31F,-10.23F,2F,12.44F,20F,new CubeDeformation(0F))
            .texOffs(0,34).addBox(10.2F,-20.31F,-9.95F,2F,12.39F,20F,new CubeDeformation(0F))
            .texOffs(46,34).addBox(-10.15F,-9.15F,-10.14F,20F,1F,20F,new CubeDeformation(0F))
            .texOffs(128,34).addBox(-7.4F,-16F,-13.25F,15F,4F,1F,new CubeDeformation(0F))
            .texOffs(162,34).addBox(-9.4F,-15.35F,-12.93F,2F,3F,1F,new CubeDeformation(0F))
            .texOffs(170,34).addBox(7.63F,-15.4F,-12.87F,2F,3F,1F,new CubeDeformation(0F))
            .texOffs(98,68).addBox(-10F,-7.12F,-10F,5F,7F,6F,new CubeDeformation(0F))
            .texOffs(122,68).addBox(5F,-7.24F,-10F,5F,7F,6F,new CubeDeformation(0F))
            .texOffs(146,68).addBox(-10F,-7.36F,5F,5F,7F,6F,new CubeDeformation(0F))
            .texOffs(170,68).addBox(5F,-7.48F,5F,5F,7F,6F,new CubeDeformation(0F)),PartPose.offset(0F,48F,0F));
        PartDefinition lid=root.addOrReplaceChild("lid",CubeListBuilder.create()
            .texOffs(0,68).addBox(-12F,-6.03F,-24F,24F,6F,24F,new CubeDeformation(0F)),PartPose.offset(0F,27.72F,12F));
        PartDefinition head=lid.addOrReplaceChild("head",CubeListBuilder.create()
            .texOffs(0,100).addBox(-9.8F,-9.7F,-6.8F,20F,11F,18F,new CubeDeformation(0F)),PartPose.offset(0F,-6F,-19F));
        return LayerDefinition.create(mesh,256,256);
    }
    public void setAnimation(float open,double time){
        openness=open; animationTime=time;
        lid.xRot=-(1F-(float)Math.pow(1F-open,3))*(float)Math.toRadians(85);
        float strength=Math.max(0F,(open-.30F)/.70F);

    }
    public void render(PoseStack pose,MultiBufferSource buffers,ResourceLocation texture,int light,int overlay){
        pose.pushPose(); pose.scale(.5F,.5F,.5F);
        VertexConsumer solid=buffers.getBuffer(RenderType.entityCutoutNoCull(texture));

        try {
            base.render(pose,solid,light,overlay);
            boolean flash=openness>.2F && ((int)(animationTime/5D))%2==0;
            ResourceLocation lidTexture=flash?new ResourceLocation(Stowcraft.MODID,"textures/block/creeper_chest_flash.png"):texture;
            lid.render(pose,buffers.getBuffer(RenderType.entityCutoutNoCull(lidTexture)),flash?LightTexture.FULL_BRIGHT:light,overlay);
        } finally {

        }
        pose.popPose();
    }
}
