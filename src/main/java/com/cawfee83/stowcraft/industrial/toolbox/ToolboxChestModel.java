package com.cawfee83.stowcraft.industrial.toolbox;
import com.cawfee83.stowcraft.Stowcraft;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.geom.*;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.resources.ResourceLocation;
public final class ToolboxChestModel {
    public static final ModelLayerLocation LAYER_LOCATION=new ModelLayerLocation(new ResourceLocation(Stowcraft.MODID,"toolbox_chest"),"main");
    private final ModelPart base,lid,clip_0,clip_1;
    public ToolboxChestModel(ModelPart root){
        base=root.getChild("base");
        lid=root.getChild("lid");
        clip_0=lid.getChild("clip_0");
        clip_1=lid.getChild("clip_1");
    }
    public static LayerDefinition createBodyLayer(){
        MeshDefinition mesh=new MeshDefinition(); PartDefinition root=mesh.getRoot();
        PartDefinition base=root.addOrReplaceChild("base",CubeListBuilder.create()
            .texOffs(0,0).addBox(-13F,-2F,-13F,26F,2F,26F,new CubeDeformation(0F))
            .texOffs(106,0).addBox(-13F,-18F,-13F,26F,16F,2F,new CubeDeformation(0F))
            .texOffs(164,0).addBox(-13F,-18F,11F,26F,16F,2F,new CubeDeformation(0F))
            .texOffs(0,30).addBox(-13F,-18F,-11F,2F,16F,22F,new CubeDeformation(0F))
            .texOffs(50,30).addBox(11F,-18F,-11F,2F,16F,22F,new CubeDeformation(0F))
            .texOffs(100,30).addBox(-10.9F,-2.94F,-10.9F,22F,1F,22F,new CubeDeformation(0F))
            .texOffs(106,70).addBox(-7.5F,-12F,-14.15F,15F,4F,1F,new CubeDeformation(0F))
            .texOffs(140,70).addBox(-9.5F,-11.45F,-13.85F,2F,3F,1F,new CubeDeformation(0F))
            .texOffs(148,70).addBox(7.55F,-11.45F,-13.78F,2F,3F,1F,new CubeDeformation(0F))
            .texOffs(0,105).addBox(-10F,-6F,-13.42F,20F,1F,1F,new CubeDeformation(0F))
            .texOffs(44,105).addBox(-4F,-5.1F,-13.78F,8F,2F,1F,new CubeDeformation(0F)),PartPose.offset(0F,48F,0F));
        PartDefinition lid=root.addOrReplaceChild("lid",CubeListBuilder.create()
            .texOffs(0,70).addBox(-13F,-7F,-26F,26F,7F,26F,new CubeDeformation(0F))
            .texOffs(180,70).addBox(-6F,-10.9F,-14.5F,2F,4F,3F,new CubeDeformation(0F))
            .texOffs(192,70).addBox(4F,-10.96F,-14.42F,2F,4F,3F,new CubeDeformation(0F))
            .texOffs(204,70).addBox(-6.1F,-12.2F,-14.65F,12F,2F,3F,new CubeDeformation(0F)),PartPose.offset(0F,30F,13F));
        PartDefinition clip_0=lid.addOrReplaceChild("clip_0",CubeListBuilder.create()
            .texOffs(156,70).addBox(-1.5F,-1F,-0.6F,3F,5F,2F,new CubeDeformation(0F)),PartPose.offset(-7.5F,-1F,-26.8F));
        PartDefinition clip_1=lid.addOrReplaceChild("clip_1",CubeListBuilder.create()
            .texOffs(168,70).addBox(-1.5F,-1F,-0.6F,3F,5F,2F,new CubeDeformation(0F)),PartPose.offset(7.5F,-1F,-26.8F));
        return LayerDefinition.create(mesh,256,256);
    }
    public void setAnimation(float open,double time){
        float unlock=Math.min(1F,open*4F);
        float lift=Math.max(0F,(open-.20F)/.80F);
        float eased=1F-(float)Math.pow(1F-lift,3);
        float strength=Math.max(0F,(open-.25F)/.75F);
        lid.xRot=-eased*(float)Math.toRadians(88);
        clip_0.xRot=-.65F*unlock;
        clip_1.xRot=-.65F*unlock;
    }
    public void render(PoseStack pose,MultiBufferSource buffers,ResourceLocation texture,int light,int overlay){
        pose.pushPose(); pose.scale(.5F,.5F,.5F);
        VertexConsumer solid=buffers.getBuffer(RenderType.entityCutoutNoCull(texture));

        try {base.render(pose,solid,light,overlay);lid.render(pose,solid,light,overlay);}
        finally {}
        pose.popPose();
    }
}
