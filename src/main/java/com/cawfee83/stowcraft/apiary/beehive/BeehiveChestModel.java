package com.cawfee83.stowcraft.apiary.beehive;
import com.cawfee83.stowcraft.Stowcraft;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.geom.*;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
public final class BeehiveChestModel {
    public static final ModelLayerLocation LAYER_LOCATION=new ModelLayerLocation(new ResourceLocation(Stowcraft.MODID,"beehive_chest"),"main");
    private final ModelPart base,lid;
    private float openness;
    public BeehiveChestModel(ModelPart root){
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
            .texOffs(114,78).addBox(-14.25F,-5F,-14.5F,28F,2F,1F,new CubeDeformation(0F))
            .texOffs(174,78).addBox(-14.1F,-5F,13.6F,28F,2F,1F,new CubeDeformation(0F))
            .texOffs(0,113).addBox(-14.5F,-5.08F,-13.7F,1F,2F,27F,new CubeDeformation(0F))
            .texOffs(58,113).addBox(13.6F,-5F,-13.52F,1F,2F,27F,new CubeDeformation(0F))
            .texOffs(116,113).addBox(-14.25F,-11.04F,-14.5F,28F,2F,1F,new CubeDeformation(0F))
            .texOffs(176,113).addBox(-14.1F,-11.04F,13.6F,28F,2F,1F,new CubeDeformation(0F))
            .texOffs(0,144).addBox(-14.5F,-11.12F,-13.7F,1F,2F,27F,new CubeDeformation(0F))
            .texOffs(58,144).addBox(13.6F,-11.04F,-13.52F,1F,2F,27F,new CubeDeformation(0F))
            .texOffs(116,144).addBox(-14.25F,-17.08F,-14.5F,28F,2F,1F,new CubeDeformation(0F))
            .texOffs(176,144).addBox(-14.1F,-17.08F,13.6F,28F,2F,1F,new CubeDeformation(0F))
            .texOffs(0,175).addBox(-14.5F,-17.16F,-13.7F,1F,2F,27F,new CubeDeformation(0F))
            .texOffs(58,175).addBox(13.6F,-17.08F,-13.52F,1F,2F,27F,new CubeDeformation(0F))
            .texOffs(116,175).addBox(-8F,-18.2F,-14.67F,16F,2F,1F,new CubeDeformation(0F))
            .texOffs(152,175).addBox(-8.5F,-16.18F,-16.1F,17F,1F,3F,new CubeDeformation(0F))
            .texOffs(194,175).addBox(-6F,-15.2F,-14.63F,2F,3F,1F,new CubeDeformation(0F))
            .texOffs(202,175).addBox(5F,-15.2F,-14.54F,2F,4F,1F,new CubeDeformation(0F))
            .texOffs(0,234).addBox(-8F,-13.08F,-14.78F,16F,4F,1F,new CubeDeformation(0F))
            .texOffs(36,234).addBox(-10F,-12.45F,-14.4F,2F,3F,1F,new CubeDeformation(0F))
            .texOffs(44,234).addBox(8F,-12.45F,-14.32F,2F,3F,1F,new CubeDeformation(0F)),PartPose.offset(0F,48F,0F));
        PartDefinition lid=root.addOrReplaceChild("lid",CubeListBuilder.create()
            .texOffs(0,78).addBox(-14F,-5F,-28F,28F,5F,28F,new CubeDeformation(0F))
            .texOffs(0,206).addBox(-14.8F,-6.2F,-29.1F,30F,2F,3F,new CubeDeformation(0F))
            .texOffs(68,206).addBox(-14.7F,-6.25F,-1.8F,30F,2F,3F,new CubeDeformation(0F))
            .texOffs(136,206).addBox(-14.8F,-6.3F,-26F,3F,2F,24F,new CubeDeformation(0F))
            .texOffs(192,206).addBox(12.1F,-6.35F,-25.9F,3F,2F,24F,new CubeDeformation(0F)),PartPose.offset(0F,26F,14F));
        return LayerDefinition.create(mesh,256,256);
    }
    public void setAnimation(float open,double time){
        openness=open;
        float eased=1F-(float)Math.pow(1F-open,3);
        float strength=Math.max(0F,(open-.25F)/.75F);
        lid.y=26F-5F*eased; lid.z=14F+18F*eased; lid.xRot=-eased*(float)Math.toRadians(24);

    }
    public void render(PoseStack pose,MultiBufferSource buffers,ResourceLocation texture,int light,int overlay){
        pose.pushPose(); pose.scale(.5F,.5F,.5F);
        VertexConsumer solid=buffers.getBuffer(RenderType.entityCutoutNoCull(texture));

        try {base.render(pose,solid,light,overlay);lid.render(pose,solid,light,overlay);}
        finally {}
        pose.popPose();
    }
}
