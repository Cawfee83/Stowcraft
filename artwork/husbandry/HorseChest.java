package com.cawfee83.stowcraft.husbandry.horse;
import com.cawfee83.stowcraft.Stowcraft;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.geom.*;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.resources.ResourceLocation;
public final class HorseChestModel {
    public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation(Stowcraft.MODID,"horse_chest"),"main");
    private final ModelPart base,lid,head,leftEar,rightEar,tail;
    public HorseChestModel(ModelPart root) {
        base=root.getChild("base"); lid=root.getChild("lid"); head=lid.getChild("head");
        leftEar=head.getChild("ear_left"); rightEar=head.getChild("ear_right"); tail=base.getChild("tail");
    }
    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh=new MeshDefinition(); PartDefinition root=mesh.getRoot();
        PartDefinition base = root.addOrReplaceChild("base",CubeListBuilder.create()
            .texOffs(0,0).addBox(-9.8F,-8.8F,-9.5F,4F,7F,4F,new CubeDeformation(0F))
            .texOffs(18,0).addBox(-10.25F,-3.1F,-10F,5F,3F,5F,new CubeDeformation(0F))
            .texOffs(40,0).addBox(5.8F,-8.825F,-9.5F,4F,7F,4F,new CubeDeformation(0F))
            .texOffs(58,0).addBox(5.35F,-3.125F,-10F,5F,3F,5F,new CubeDeformation(0F))
            .texOffs(80,0).addBox(-9.8F,-8.85F,5.4F,4F,7F,4F,new CubeDeformation(0F))
            .texOffs(98,0).addBox(-10.25F,-3.15F,4.9F,5F,3F,5F,new CubeDeformation(0F))
            .texOffs(120,0).addBox(5.8F,-8.875F,5.4F,4F,7F,4F,new CubeDeformation(0F))
            .texOffs(138,0).addBox(5.35F,-3.175F,4.9F,5F,3F,5F,new CubeDeformation(0F))
            .texOffs(160,0).addBox(-12F,-10F,-12F,24F,2F,24F,new CubeDeformation(0F))
            .texOffs(0,28).addBox(-12.02F,-19.95F,-12.02F,24F,10F,2F,new CubeDeformation(0F))
            .texOffs(54,28).addBox(-11.98F,-19.96F,10.02F,24F,10F,2F,new CubeDeformation(0F))
            .texOffs(108,28).addBox(10.04F,-19.97F,-10F,2F,10F,20F,new CubeDeformation(0F))
            .texOffs(154,28).addBox(-12.04F,-19.98F,-9.98F,2F,10F,20F,new CubeDeformation(0F))
            .texOffs(0,60).addBox(-9.92F,-11.04F,-9.92F,20F,1F,20F,new CubeDeformation(0F))
            .texOffs(82,60).addBox(-9F,-18F,-12.65F,18F,6F,1F,new CubeDeformation(0F))
            .texOffs(122,60).addBox(-7.5F,-16.9F,-13.05F,15F,4F,1F,new CubeDeformation(0F))
            .texOffs(156,60).addBox(-10F,-16.3F,-12.83F,2F,3F,1F,new CubeDeformation(0F))
            .texOffs(164,60).addBox(8F,-16.33F,-12.85F,2F,3F,1F,new CubeDeformation(0F)),PartPose.offset(0F,48F,0F));
        PartDefinition lid = root.addOrReplaceChild("lid",CubeListBuilder.create()
            .texOffs(0,83).addBox(-12F,-6.15F,-24F,24F,6F,24F,new CubeDeformation(0F))
            .texOffs(98,83).addBox(-9F,-8.08F,-15F,18F,2F,13F,new CubeDeformation(0F))
            .texOffs(162,83).addBox(-6.5F,-9.8F,-13F,13F,2F,9F,new CubeDeformation(0F))
            .texOffs(208,83).addBox(-6.2F,-11.05F,-15.1F,12F,2F,3F,new CubeDeformation(0F))
            .texOffs(0,115).addBox(-6.15F,-11F,-4.85F,12F,2F,3F,new CubeDeformation(0F))
            .texOffs(32,115).addBox(-12.2F,-6.35F,-10F,2F,6F,4F,new CubeDeformation(0F))
            .texOffs(46,115).addBox(-12.65F,-3.65F,-9.5F,2F,3F,3F,new CubeDeformation(0F))
            .texOffs(58,115).addBox(10.2F,-6.35F,-10F,2F,6F,4F,new CubeDeformation(0F))
            .texOffs(72,115).addBox(10.65F,-3.65F,-9.5F,2F,3F,3F,new CubeDeformation(0F)),PartPose.offset(0F,28.15F,12F));
        PartDefinition head = lid.addOrReplaceChild("head",CubeListBuilder.create()
            .texOffs(84,115).addBox(-4.7F,-7.7F,-2F,9F,7F,8F,new CubeDeformation(0F))
            .texOffs(120,115).addBox(-4.9F,-10.05F,-5F,10F,4F,8F,new CubeDeformation(0F))
            .texOffs(158,115).addBox(-4.4F,-9.15F,-7.1F,9F,6F,6F,new CubeDeformation(0F))
            .texOffs(190,115).addBox(-4.1F,-5.6F,-9.1F,8F,4F,5F,new CubeDeformation(0F))
            .texOffs(218,115).addBox(-3.5F,-2.85F,-7.65F,7F,2F,4F,new CubeDeformation(0F))
            .texOffs(0,132).addBox(-2.1F,-11.6F,-2.5F,4F,2F,7F,new CubeDeformation(0F))
            .texOffs(24,132).addBox(-2.05F,-10F,5F,4F,8F,2F,new CubeDeformation(0F))
            .texOffs(38,132).addBox(-1.65F,-11.05F,-7.35F,3F,3F,2F,new CubeDeformation(0F))
            .texOffs(50,132).addBox(-4.58F,-5.15F,-7.8F,9F,1F,2F,new CubeDeformation(0F))
            .texOffs(74,132).addBox(-5.14F,-9.2F,-1.2F,1F,4F,2F,new CubeDeformation(0F))
            .texOffs(82,132).addBox(4.28F,-9.2F,-1.2F,1F,4F,2F,new CubeDeformation(0F)),PartPose.offset(0F,-4.15F,-20F));
        PartDefinition ear_left = head.addOrReplaceChild("ear_left",CubeListBuilder.create()
            .texOffs(90,132).addBox(-1.2F,-4F,-1.1F,3F,4F,3F,new CubeDeformation(0F)),PartPose.offset(-3.6F,-9F,-2F));
        PartDefinition ear_right = head.addOrReplaceChild("ear_right",CubeListBuilder.create()
            .texOffs(104,132).addBox(-1.8F,-4.02F,-1.12F,3F,4F,3F,new CubeDeformation(0F)),PartPose.offset(3.6F,-9F,-2F));
        PartDefinition tail = base.addOrReplaceChild("tail",CubeListBuilder.create()
            .texOffs(118,132).addBox(-2F,-0.9F,-0.3F,4F,3F,3F,new CubeDeformation(0F))
            .texOffs(134,132).addBox(-2.1F,0.2F,1.6F,4F,7F,3F,new CubeDeformation(0F))
            .texOffs(150,132).addBox(-2.45F,6F,2.1F,5F,5F,3F,new CubeDeformation(0F)),PartPose.offset(0F,-18F,12F));
        return LayerDefinition.create(mesh,256,256);
    }
    public void setAnimation(float open,double time) {
        lid.xRot=-(1F-(float)Math.pow(1F-open,3))*(float)Math.toRadians(85);
        float strength=Math.max(0F,(open-.35F)/.65F);
        head.xRot=.035F*(float)Math.sin(time*.15D)*strength;
        leftEar.zRot=(.10F+.13F*(float)Math.sin(time*.31D))*strength;
        rightEar.zRot=(-.10F+.11F*(float)Math.sin(time*.31D+1.7D))*strength;
        tail.yRot=.38F*(float)Math.sin(time*.28D)*strength;
        tail.zRot=.13F*(float)Math.sin(time*.28D)*strength;
    }
    public void render(PoseStack pose,VertexConsumer v,int light,int overlay) {
        pose.pushPose(); pose.scale(.5F,.5F,.5F);
        base.render(pose,v,light,overlay); lid.render(pose,v,light,overlay); pose.popPose();
    }
}
