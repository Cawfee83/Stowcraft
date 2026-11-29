package com.cawfee83.stowcraft.apiary.honeycomb;
import com.cawfee83.stowcraft.Stowcraft;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.geom.*;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
public final class HoneycombChestModel {
    public static final ModelLayerLocation LAYER_LOCATION=new ModelLayerLocation(new ResourceLocation(Stowcraft.MODID,"honeycomb_chest"),"main");
    private final ModelPart base,lid;
    private float openness;
    public HoneycombChestModel(ModelPart root){
        base=root.getChild("base");
        lid=root.getChild("lid");
    }
    public static LayerDefinition createBodyLayer(){
        MeshDefinition mesh=new MeshDefinition(); PartDefinition root=mesh.getRoot();
        PartDefinition base=root.addOrReplaceChild("base",CubeListBuilder.create()
            .texOffs(0,0).addBox(-14F,-2F,-14F,28F,2F,28F,new CubeDeformation(0F))
            .texOffs(114,0).addBox(-14F,-22F,-14F,28F,20F,2F,new CubeDeformation(0F))
            .texOffs(176,0).addBox(-14F,-22F,12F,28F,20F,2F,new CubeDeformation(0F))
            .texOffs(0,32).addBox(-14F,-22F,-12F,2F,20F,24F,new CubeDeformation(0F))
            .texOffs(54,32).addBox(12F,-22F,-12F,2F,20F,24F,new CubeDeformation(0F))
            .texOffs(108,32).addBox(-11.93F,-2.94F,-11.93F,24F,1F,24F,new CubeDeformation(0F))
            .texOffs(202,113).addBox(-8F,-13F,-14.78F,16F,4F,1F,new CubeDeformation(0F))
            .texOffs(238,113).addBox(-10F,-12.45F,-14.4F,2F,3F,1F,new CubeDeformation(0F))
            .texOffs(246,113).addBox(8F,-12.45F,-14.32F,2F,3F,1F,new CubeDeformation(0F)),PartPose.offset(0F,48F,0F));
        PartDefinition lid=root.addOrReplaceChild("lid",CubeListBuilder.create()
            .texOffs(0,78).addBox(-14F,-5F,-28F,28F,5F,28F,new CubeDeformation(0F))
            .texOffs(114,78).addBox(-10F,-5.8F,-23F,5F,1F,5F,new CubeDeformation(0F))
            .texOffs(136,78).addBox(-9.5F,-6.65F,-22.5F,4F,1F,4F,new CubeDeformation(0F))
            .texOffs(154,78).addBox(-1F,-5.8F,-23F,5F,1F,5F,new CubeDeformation(0F))
            .texOffs(176,78).addBox(-0.5F,-6.65F,-22.5F,4F,1F,4F,new CubeDeformation(0F))
            .texOffs(194,78).addBox(8F,-5.8F,-23F,5F,1F,5F,new CubeDeformation(0F))
            .texOffs(216,78).addBox(8.5F,-6.65F,-22.5F,4F,1F,4F,new CubeDeformation(0F))
            .texOffs(234,78).addBox(-6F,-5.8F,-15F,5F,1F,5F,new CubeDeformation(0F))
            .texOffs(0,113).addBox(-5.5F,-6.65F,-14.5F,4F,1F,4F,new CubeDeformation(0F))
            .texOffs(18,113).addBox(3F,-5.8F,-15F,5F,1F,5F,new CubeDeformation(0F))
            .texOffs(40,113).addBox(3.5F,-6.65F,-14.5F,4F,1F,4F,new CubeDeformation(0F))
            .texOffs(58,113).addBox(-10F,-5.8F,-7F,5F,1F,5F,new CubeDeformation(0F))
            .texOffs(80,113).addBox(-9.5F,-6.65F,-6.5F,4F,1F,4F,new CubeDeformation(0F))
            .texOffs(98,113).addBox(-1F,-5.8F,-7F,5F,1F,5F,new CubeDeformation(0F))
            .texOffs(120,113).addBox(-0.5F,-6.65F,-6.5F,4F,1F,4F,new CubeDeformation(0F))
            .texOffs(138,113).addBox(8F,-5.8F,-7F,5F,1F,5F,new CubeDeformation(0F))
            .texOffs(160,113).addBox(8.5F,-6.65F,-6.5F,4F,1F,4F,new CubeDeformation(0F))
            .texOffs(178,113).addBox(-10F,-1F,-28.5F,3F,5F,2F,new CubeDeformation(0F))
            .texOffs(190,113).addBox(7F,-1F,-28.38F,3F,4F,2F,new CubeDeformation(0F)),PartPose.offset(0F,26F,14F));
        return LayerDefinition.create(mesh,256,256);
    }
    public void setAnimation(float open,double time){
        openness=open;
        float eased=1F-(float)Math.pow(1F-open,3);
        float strength=Math.max(0F,(open-.25F)/.75F);
        lid.y=26F-2F*eased; lid.xRot=-eased*(float)Math.toRadians(78);

    }
    public void render(PoseStack pose,MultiBufferSource buffers,ResourceLocation texture,int light,int overlay){
        pose.pushPose(); pose.scale(.5F,.5F,.5F);
        VertexConsumer solid=buffers.getBuffer(RenderType.entityCutoutNoCull(texture));

        try {base.render(pose,solid,light,overlay);lid.render(pose,solid,light,overlay);}
        finally {}
        pose.popPose();
    }
}
