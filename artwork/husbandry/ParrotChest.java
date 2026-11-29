package com.cawfee83.stowcraft.husbandry.parrot;
import com.cawfee83.stowcraft.Stowcraft;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.geom.*;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.resources.ResourceLocation;
public final class ParrotChestModel {
    public static final ModelLayerLocation LAYER_LOCATION=new ModelLayerLocation(new ResourceLocation(Stowcraft.MODID,"parrot_chest"),"main");
    private final ModelPart base,lid,head,tail,wing_left,wing_right;
    public ParrotChestModel(ModelPart root){
        base=root.getChild("base");
        lid=root.getChild("lid");
        head=lid.getChild("head");
        tail=base.getChild("tail");
        wing_left=base.getChild("wing_left");
        wing_right=base.getChild("wing_right");
    }
    public static LayerDefinition createBodyLayer(){
        MeshDefinition mesh=new MeshDefinition(); PartDefinition root=mesh.getRoot();
        PartDefinition base=root.addOrReplaceChild("base",CubeListBuilder.create()
            .texOffs(0,0).addBox(-12F,-6F,-12F,24F,2F,24F,new CubeDeformation(0F))
            .texOffs(98,0).addBox(-12F,-19F,-12F,24F,13F,2F,new CubeDeformation(0F))
            .texOffs(152,0).addBox(-12F,-19F,10F,24F,13F,2F,new CubeDeformation(0F))
            .texOffs(206,0).addBox(-12F,-19F,-10F,2F,13F,20F,new CubeDeformation(0F))
            .texOffs(0,35).addBox(10F,-19F,-10F,2F,13F,20F,new CubeDeformation(0F))
            .texOffs(46,35).addBox(-9.93F,-6.93F,-9.94F,20F,1F,20F,new CubeDeformation(0F))
            .texOffs(226,35).addBox(-7F,-13F,-12.48F,14F,4F,1F,new CubeDeformation(0F))
            .texOffs(0,70).addBox(-7F,-4.12F,-6F,3F,4F,7F,new CubeDeformation(0F))
            .texOffs(22,70).addBox(4F,-4.19F,-6F,3F,4F,7F,new CubeDeformation(0F)),PartPose.offset(0F,48F,0F));
        PartDefinition lid=root.addOrReplaceChild("lid",CubeListBuilder.create()
            .texOffs(128,35).addBox(-12F,-5F,-24F,24F,5F,24F,new CubeDeformation(0F)),PartPose.offset(0F,29F,12F));
        PartDefinition head=lid.addOrReplaceChild("head",CubeListBuilder.create()
            .texOffs(44,70).addBox(-6F,-8.6F,-5.8F,12F,9F,11F,new CubeDeformation(0F))
            .texOffs(92,70).addBox(-2.1F,-6.6F,-8.4F,4F,5F,4F,new CubeDeformation(0F))
            .texOffs(110,70).addBox(-2.5F,-10.2F,-0.5F,5F,2F,5F,new CubeDeformation(0F)),PartPose.offset(0F,-5F,-17F));
        PartDefinition tail=base.addOrReplaceChild("tail",CubeListBuilder.create()
            .texOffs(132,70).addBox(-2.2F,1.8F,0F,4F,3F,12F,new CubeDeformation(0F))
            .texOffs(166,70).addBox(-5.5F,1.7F,0.2F,3F,2F,9F,new CubeDeformation(0F))
            .texOffs(192,70).addBox(2.5F,1.58F,0.3F,3F,2F,9F,new CubeDeformation(0F)),PartPose.offset(0F,-10F,11F));
        PartDefinition wing_left=base.addOrReplaceChild("wing_left",CubeListBuilder.create()
            .texOffs(218,70).addBox(-2.8F,-5.07F,-9F,3F,9F,12F,new CubeDeformation(0F))
            .texOffs(0,93).addBox(-3.6F,-0.5F,-4F,3F,8F,11F,new CubeDeformation(0F))
            .texOffs(30,93).addBox(-4.2F,3.4F,1F,3F,5F,10F,new CubeDeformation(0F)),PartPose.offset(-12F,-14F,2F));
        PartDefinition wing_right=base.addOrReplaceChild("wing_right",CubeListBuilder.create()
            .texOffs(58,93).addBox(-0.2F,-5.07F,-9F,3F,9F,12F,new CubeDeformation(0F))
            .texOffs(90,93).addBox(0.6F,-0.5F,-4F,3F,8F,11F,new CubeDeformation(0F))
            .texOffs(120,93).addBox(1.2F,3.4F,1F,3F,5F,10F,new CubeDeformation(0F)),PartPose.offset(12F,-14F,2F));
        return LayerDefinition.create(mesh,256,256);
    }
    public void setAnimation(float open,double time){
        lid.xRot=-(1F-(float)Math.pow(1F-open,3))*(float)Math.toRadians(82);
        float strength=Math.max(0F,(open-.25F)/.75F);
        head.yRot=.16F*(float)Math.sin(time*.19D)*strength;
        tail.xRot=.18F*(float)Math.sin(time*.2D)*strength;
        wing_left.zRot=-.36F*(.55F+.45F*(float)Math.sin(time*.38D))*strength;
        wing_right.zRot=.36F*(.55F+.45F*(float)Math.sin(time*.38D))*strength;
    }
    public void render(PoseStack pose,MultiBufferSource buffers,ResourceLocation texture,int light,int overlay){
        pose.pushPose(); pose.scale(.5F,.5F,.5F);
        VertexConsumer solid=buffers.getBuffer(RenderType.entityCutoutNoCull(texture));

        try {base.render(pose,solid,light,overlay);lid.render(pose,solid,light,overlay);}
        finally {}
        pose.popPose();
    }
}
