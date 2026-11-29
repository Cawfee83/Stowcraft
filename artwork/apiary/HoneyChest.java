package com.cawfee83.stowcraft.apiary.honey;
import com.cawfee83.stowcraft.Stowcraft;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.geom.*;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
public final class HoneyChestModel {
    public static final ModelLayerLocation LAYER_LOCATION=new ModelLayerLocation(new ResourceLocation(Stowcraft.MODID,"honey_chest"),"main");
    private final ModelPart base,lid,amber_base,amber_lid,liquid,drip;
    private float openness;
    public HoneyChestModel(ModelPart root){
        base=root.getChild("base");
        lid=root.getChild("lid");
        amber_base=base.getChild("amber_base");
        amber_lid=lid.getChild("amber_lid");
        liquid=base.getChild("liquid");
        drip=lid.getChild("drip");
    }
    public static LayerDefinition createBodyLayer(){
        MeshDefinition mesh=new MeshDefinition(); PartDefinition root=mesh.getRoot();
        PartDefinition base=root.addOrReplaceChild("base",CubeListBuilder.create()
            .texOffs(0,0).addBox(-14F,-2F,-14F,28F,2F,28F,new CubeDeformation(0F))
            .texOffs(202,32).addBox(-14.4F,-21.95F,-14.35F,3F,20F,3F,new CubeDeformation(0F))
            .texOffs(216,32).addBox(11.4F,-22.11F,-14.3F,3F,20F,3F,new CubeDeformation(0F))
            .texOffs(230,32).addBox(-14.35F,-22.11F,11.35F,3F,20F,3F,new CubeDeformation(0F))
            .texOffs(244,32).addBox(11.35F,-22.11F,11.4F,3F,20F,3F,new CubeDeformation(0F))
            .texOffs(0,78).addBox(-14.2F,-21.86F,-14.2F,28F,2F,2F,new CubeDeformation(0F))
            .texOffs(62,78).addBox(-14.18F,-21.94F,12.2F,28F,2F,2F,new CubeDeformation(0F))
            .texOffs(124,78).addBox(-14.18F,-21.86F,-12.05F,2F,2F,24F,new CubeDeformation(0F))
            .texOffs(178,78).addBox(12.18F,-21.94F,-12F,2F,2F,24F,new CubeDeformation(0F))
            .texOffs(164,141).addBox(-8F,-13F,-14.78F,16F,4F,1F,new CubeDeformation(0F))
            .texOffs(200,141).addBox(-10F,-12.45F,-14.4F,2F,3F,1F,new CubeDeformation(0F))
            .texOffs(208,141).addBox(8F,-12.45F,-14.32F,2F,3F,1F,new CubeDeformation(0F)),PartPose.offset(0F,48F,0F));
        PartDefinition lid=root.addOrReplaceChild("lid",CubeListBuilder.create()
            .texOffs(114,106).addBox(-14.25F,-5.12F,-28.2F,28F,5F,2F,new CubeDeformation(0F))
            .texOffs(176,106).addBox(-14.15F,-5.12F,-1.8F,28F,5F,2F,new CubeDeformation(0F))
            .texOffs(0,141).addBox(-14.2F,-5.12F,-26.05F,2F,5F,24F,new CubeDeformation(0F))
            .texOffs(54,141).addBox(12.2F,-5.12F,-26F,2F,5F,24F,new CubeDeformation(0F))
            .texOffs(108,141).addBox(-4F,-6.8F,-16F,8F,2F,4F,new CubeDeformation(0F)),PartPose.offset(0F,26F,14F));
        PartDefinition amber_base=base.addOrReplaceChild("amber_base",CubeListBuilder.create()
            .texOffs(114,0).addBox(-13.94F,-22F,-13.94F,28F,20F,2F,new CubeDeformation(0F))
            .texOffs(176,0).addBox(-14.06F,-22F,12.06F,28F,20F,2F,new CubeDeformation(0F))
            .texOffs(0,32).addBox(-14F,-22F,-11.94F,2F,20F,24F,new CubeDeformation(0F))
            .texOffs(54,32).addBox(12F,-22F,-11.92F,2F,20F,24F,new CubeDeformation(0F)),PartPose.offset(0F,0F,0F));
        PartDefinition amber_lid=lid.addOrReplaceChild("amber_lid",CubeListBuilder.create()
            .texOffs(0,106).addBox(-14F,-5F,-28F,28F,5F,28F,new CubeDeformation(0F)),PartPose.offset(0F,0F,0F));
        PartDefinition liquid=base.addOrReplaceChild("liquid",CubeListBuilder.create()
            .texOffs(108,32).addBox(-11.65F,-3.1F,-11.65F,23F,4F,23F,new CubeDeformation(0F)),PartPose.offset(0F,-3F,0F));
        PartDefinition drip=lid.addOrReplaceChild("drip",CubeListBuilder.create()
            .texOffs(134,141).addBox(-7F,-0.08F,-0.6F,2F,3F,2F,new CubeDeformation(0F))
            .texOffs(144,141).addBox(0F,-0.08F,-0.49F,2F,5F,2F,new CubeDeformation(0F))
            .texOffs(154,141).addBox(6F,-0.08F,-0.38F,2F,2F,2F,new CubeDeformation(0F)),PartPose.offset(0F,0F,-26F));
        return LayerDefinition.create(mesh,256,256);
    }
    public void setAnimation(float open,double time){
        openness=open;
        float eased=1F-(float)Math.pow(1F-open,3);
        float strength=Math.max(0F,(open-.25F)/.75F);
        lid.xRot=-eased*(float)Math.toRadians(83);
        liquid.y=-3F-.35F*(float)Math.sin(time*.23D)*strength;
        liquid.yScale=1F+.08F*(float)Math.sin(time*.23D)*strength;
        drip.visible=open>.35F;
        drip.yScale=.55F+.45F*(float)Math.sin(time*.20D)*strength;
    }
    public void render(PoseStack pose,MultiBufferSource buffers,ResourceLocation texture,int light,int overlay){
        pose.pushPose(); pose.scale(.5F,.5F,.5F);
        VertexConsumer solid=buffers.getBuffer(RenderType.entityCutoutNoCull(texture));
        amber_base.visible=false;
        amber_lid.visible=false;
        liquid.visible=false;
        drip.visible=false;
        try {base.render(pose,solid,light,overlay);lid.render(pose,solid,light,overlay);}
        finally {amber_base.visible=true;amber_lid.visible=true;liquid.visible=true;drip.visible=true;}
        pose.pushPose();base.translateAndRotate(pose);
        amber_base.render(pose,buffers.getBuffer(RenderType.entityTranslucent(texture)),light,overlay);pose.popPose();
        pose.pushPose();lid.translateAndRotate(pose);
        amber_lid.render(pose,buffers.getBuffer(RenderType.entityTranslucent(texture)),light,overlay);pose.popPose();
        pose.pushPose();base.translateAndRotate(pose);
        liquid.render(pose,buffers.getBuffer(RenderType.entityTranslucent(texture)),light,overlay);pose.popPose();
        if(openness>.35F){pose.pushPose();lid.translateAndRotate(pose);
        drip.render(pose,buffers.getBuffer(RenderType.entityTranslucent(texture)),light,overlay);pose.popPose();}
        pose.popPose();
    }
}
