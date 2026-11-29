package com.cawfee83.stowcraft.husbandry.strider;
import com.cawfee83.stowcraft.Stowcraft;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.geom.*;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.resources.ResourceLocation;
public final class StriderChestModel {
    public static final ModelLayerLocation LAYER_LOCATION=new ModelLayerLocation(new ResourceLocation(Stowcraft.MODID,"strider_chest"),"main");
    private final ModelPart base,lid,leg_0,leg_1;
    public StriderChestModel(ModelPart root){
        base=root.getChild("base");
        lid=root.getChild("lid");
        leg_0=base.getChild("leg_0");
        leg_1=base.getChild("leg_1");
    }
    public static LayerDefinition createBodyLayer(){
        MeshDefinition mesh=new MeshDefinition(); PartDefinition root=mesh.getRoot();
        PartDefinition base=root.addOrReplaceChild("base",CubeListBuilder.create()
            .texOffs(0,0).addBox(-12F,-11F,-12F,24F,2F,24F,new CubeDeformation(0F))
            .texOffs(98,0).addBox(-12F,-21F,-12F,24F,10F,2F,new CubeDeformation(0F))
            .texOffs(152,0).addBox(-12F,-21F,10F,24F,10F,2F,new CubeDeformation(0F))
            .texOffs(206,0).addBox(-12F,-21F,-10F,2F,10F,20F,new CubeDeformation(0F))
            .texOffs(0,32).addBox(10F,-21F,-10F,2F,10F,20F,new CubeDeformation(0F))
            .texOffs(46,32).addBox(-9.93F,-11.93F,-9.94F,20F,1F,20F,new CubeDeformation(0F))
            .texOffs(226,32).addBox(-7F,-16F,-12.48F,14F,4F,1F,new CubeDeformation(0F))
            .texOffs(88,66).addBox(-14.6F,-21.2F,-9F,3F,5F,1F,new CubeDeformation(0F))
            .texOffs(98,66).addBox(-14.6F,-21.48F,-5F,3F,6F,1F,new CubeDeformation(0F))
            .texOffs(108,66).addBox(-14.6F,-19.76F,-1F,3F,5F,1F,new CubeDeformation(0F))
            .texOffs(118,66).addBox(-14.6F,-20.04F,3F,3F,6F,1F,new CubeDeformation(0F))
            .texOffs(128,66).addBox(-14.6F,-18.32F,7F,3F,5F,1F,new CubeDeformation(0F))
            .texOffs(138,66).addBox(11.6F,-21.2F,-9F,3F,5F,1F,new CubeDeformation(0F))
            .texOffs(148,66).addBox(11.6F,-21.48F,-5F,3F,6F,1F,new CubeDeformation(0F))
            .texOffs(158,66).addBox(11.6F,-19.76F,-1F,3F,5F,1F,new CubeDeformation(0F))
            .texOffs(168,66).addBox(11.6F,-20.04F,3F,3F,6F,1F,new CubeDeformation(0F))
            .texOffs(178,66).addBox(11.6F,-18.32F,7F,3F,5F,1F,new CubeDeformation(0F)),PartPose.offset(0F,48F,0F));
        PartDefinition lid=root.addOrReplaceChild("lid",CubeListBuilder.create()
            .texOffs(128,32).addBox(-12F,-8F,-24F,24F,8F,24F,new CubeDeformation(0F)),PartPose.offset(0F,27F,12F));
        PartDefinition leg_0=base.addOrReplaceChild("leg_0",CubeListBuilder.create()
            .texOffs(0,66).addBox(-2F,-1.1F,-1F,4F,9F,4F,new CubeDeformation(0F))
            .texOffs(18,66).addBox(-2.4F,6.94F,-3F,5F,2F,7F,new CubeDeformation(0F)),PartPose.offset(-6.3F,-9F,-1F));
        PartDefinition leg_1=base.addOrReplaceChild("leg_1",CubeListBuilder.create()
            .texOffs(44,66).addBox(-2F,-1.1F,-1F,4F,9F,4F,new CubeDeformation(0F))
            .texOffs(62,66).addBox(-2.4F,6.86F,-3F,5F,2F,7F,new CubeDeformation(0F)),PartPose.offset(6.3F,-9F,-1F));
        return LayerDefinition.create(mesh,256,256);
    }
    public void setAnimation(float open,double time){
        lid.xRot=-(1F-(float)Math.pow(1F-open,3))*(float)Math.toRadians(82);
        float strength=Math.max(0F,(open-.25F)/.75F);
        leg_0.xRot=.13F*(float)Math.sin(time*.21D)*strength;
        leg_1.xRot=-.13F*(float)Math.sin(time*.21D)*strength;
    }
    public void render(PoseStack pose,MultiBufferSource buffers,ResourceLocation texture,int light,int overlay){
        pose.pushPose(); pose.scale(.5F,.5F,.5F);
        VertexConsumer solid=buffers.getBuffer(RenderType.entityCutoutNoCull(texture));

        try {base.render(pose,solid,light,overlay);lid.render(pose,solid,light,overlay);}
        finally {}
        pose.popPose();
    }
}
