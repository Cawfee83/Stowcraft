package com.cawfee83.stowcraft.industrial.steel_crate;
import com.cawfee83.stowcraft.Stowcraft;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.geom.*;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.resources.ResourceLocation;
public final class SteelCrateChestModel {
    public static final ModelLayerLocation LAYER_LOCATION=new ModelLayerLocation(new ResourceLocation(Stowcraft.MODID,"steel_crate_chest"),"main");
    private final ModelPart base,lid,clip_0,clip_1;
    public SteelCrateChestModel(ModelPart root){
        base=root.getChild("base");
        lid=root.getChild("lid");
        clip_0=lid.getChild("clip_0");
        clip_1=lid.getChild("clip_1");
    }
    public static LayerDefinition createBodyLayer(){
        MeshDefinition mesh=new MeshDefinition(); PartDefinition root=mesh.getRoot();
        PartDefinition base=root.addOrReplaceChild("base",CubeListBuilder.create()
            .texOffs(0,0).addBox(-13F,-2F,-13F,26F,2F,26F,new CubeDeformation(0F))
            .texOffs(106,0).addBox(-13F,-21F,-13F,26F,19F,2F,new CubeDeformation(0F))
            .texOffs(164,0).addBox(-13F,-21F,11F,26F,19F,2F,new CubeDeformation(0F))
            .texOffs(0,30).addBox(-13F,-21F,-11F,2F,19F,22F,new CubeDeformation(0F))
            .texOffs(50,30).addBox(11F,-21F,-11F,2F,19F,22F,new CubeDeformation(0F))
            .texOffs(100,30).addBox(-10.9F,-2.94F,-10.9F,22F,1F,22F,new CubeDeformation(0F))
            .texOffs(106,73).addBox(-13.45F,-21.12F,-13.4F,2F,21F,2F,new CubeDeformation(0F))
            .texOffs(126,73).addBox(11.45F,-21.175F,-13.35F,2F,21F,2F,new CubeDeformation(0F))
            .texOffs(146,73).addBox(-13.38F,-21.23F,11.4F,2F,21F,2F,new CubeDeformation(0F))
            .texOffs(166,73).addBox(11.38F,-21.285F,11.35F,2F,21F,2F,new CubeDeformation(0F))
            .texOffs(186,73).addBox(-7.5F,-14F,-14.15F,15F,4F,1F,new CubeDeformation(0F))
            .texOffs(220,73).addBox(-9.5F,-13.45F,-13.85F,2F,3F,1F,new CubeDeformation(0F))
            .texOffs(228,73).addBox(7.55F,-13.45F,-13.78F,2F,3F,1F,new CubeDeformation(0F))
            .texOffs(0,107).addBox(-13.15F,-4.1F,-13.55F,26F,3F,1F,new CubeDeformation(0F))
            .texOffs(112,107).addBox(-12.85F,-4.1F,12.55F,26F,3F,1F,new CubeDeformation(0F))
            .texOffs(0,113).addBox(-13.55F,-4.18F,-12.75F,1F,3F,26F,new CubeDeformation(0F))
            .texOffs(112,113).addBox(12.55F,-4.18F,-12.57F,1F,3F,26F,new CubeDeformation(0F)),PartPose.offset(0F,48F,0F));
        PartDefinition lid=root.addOrReplaceChild("lid",CubeListBuilder.create()
            .texOffs(0,73).addBox(-13F,-6F,-26F,26F,6F,26F,new CubeDeformation(0F))
            .texOffs(116,73).addBox(-13.53F,-6.08F,-26.47F,2F,6F,2F,new CubeDeformation(0F))
            .texOffs(136,73).addBox(11.37F,-6.14F,-26.42F,2F,6F,2F,new CubeDeformation(0F))
            .texOffs(156,73).addBox(-13.46F,-6.2F,-1.67F,2F,6F,2F,new CubeDeformation(0F))
            .texOffs(176,73).addBox(11.3F,-6.26F,-1.72F,2F,6F,2F,new CubeDeformation(0F))
            .texOffs(56,107).addBox(-13.07F,-6.25F,-26.56F,26F,3F,1F,new CubeDeformation(0F))
            .texOffs(168,107).addBox(-12.77F,-6.33F,-0.38F,26F,3F,1F,new CubeDeformation(0F))
            .texOffs(56,113).addBox(-13.39F,-6.25F,-25.6F,1F,3F,26F,new CubeDeformation(0F))
            .texOffs(168,113).addBox(12.63F,-6.41F,-25.58F,1F,3F,26F,new CubeDeformation(0F)),PartPose.offset(0F,27F,13F));
        PartDefinition clip_0=lid.addOrReplaceChild("clip_0",CubeListBuilder.create()
            .texOffs(224,113).addBox(-1.5F,-1F,-0.6F,3F,5F,2F,new CubeDeformation(0F)),PartPose.offset(-7.5F,-1F,-26.8F));
        PartDefinition clip_1=lid.addOrReplaceChild("clip_1",CubeListBuilder.create()
            .texOffs(236,113).addBox(-1.5F,-1F,-0.6F,3F,5F,2F,new CubeDeformation(0F)),PartPose.offset(7.5F,-1F,-26.8F));
        return LayerDefinition.create(mesh,256,256);
    }
    public void setAnimation(float open,double time){
        float unlock=Math.min(1F,open*4F);
        float lift=Math.max(0F,(open-.20F)/.80F);
        float eased=1F-(float)Math.pow(1F-lift,3);
        float strength=Math.max(0F,(open-.25F)/.75F);
        lid.xRot=-eased*(float)Math.toRadians(82);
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
