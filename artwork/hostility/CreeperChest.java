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
    private final ModelPart base,lid;
    private float openness;
    private double animationTime;
    public CreeperChestModel(ModelPart root){
        base=root.getChild("base");
        lid=root.getChild("lid");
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
            .texOffs(106,68).addBox(-6F,-13F,-13.58F,12F,4F,1F,new CubeDeformation(0F))
            .texOffs(134,68).addBox(-10F,-4.04F,-10F,5F,4F,6F,new CubeDeformation(0F))
            .texOffs(158,68).addBox(5F,-4.1F,-10F,5F,4F,6F,new CubeDeformation(0F))
            .texOffs(182,68).addBox(-10F,-4.16F,5F,5F,4F,6F,new CubeDeformation(0F))
            .texOffs(206,68).addBox(5F,-4.22F,5F,5F,4F,6F,new CubeDeformation(0F)),PartPose.offset(0F,48F,0F));
        PartDefinition lid=root.addOrReplaceChild("lid",CubeListBuilder.create()
            .texOffs(0,68).addBox(-13F,-10F,-26F,26F,10F,26F,new CubeDeformation(0F)),PartPose.offset(0F,28F,13F));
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
