package com.cawfee83.stowcraft.husbandry.llama;
import com.cawfee83.stowcraft.Stowcraft;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.geom.*;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.resources.ResourceLocation;
public final class LlamaChestModel {
    public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation(Stowcraft.MODID,"llama_chest"),"main");
    private final ModelPart base,lid,head,ear_left,ear_right,tail;
    public LlamaChestModel(ModelPart root) {
        base=root.getChild("base");
        lid=root.getChild("lid");
        head=lid.getChild("head");
        ear_left=head.getChild("ear_left");
        ear_right=head.getChild("ear_right");
        tail=base.getChild("tail");
    }
    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh=new MeshDefinition(); PartDefinition root=mesh.getRoot();
        PartDefinition base=root.addOrReplaceChild("base",CubeListBuilder.create()
            .texOffs(0,0).addBox(-9.6F,-9.7F,-9.3F,4F,8F,4F,new CubeDeformation(0F))
            .texOffs(18,0).addBox(-9.95F,-3.1F,-9.7F,5F,3F,5F,new CubeDeformation(0F))
            .texOffs(40,0).addBox(5.6F,-9.73F,-9.3F,4F,8F,4F,new CubeDeformation(0F))
            .texOffs(58,0).addBox(5.25F,-3.13F,-9.7F,5F,3F,5F,new CubeDeformation(0F))
            .texOffs(80,0).addBox(-9.6F,-9.76F,5.3F,4F,8F,4F,new CubeDeformation(0F))
            .texOffs(98,0).addBox(-9.95F,-3.16F,4.9F,5F,3F,5F,new CubeDeformation(0F))
            .texOffs(120,0).addBox(5.6F,-9.79F,5.3F,4F,8F,4F,new CubeDeformation(0F))
            .texOffs(138,0).addBox(5.25F,-3.19F,4.9F,5F,3F,5F,new CubeDeformation(0F))
            .texOffs(160,0).addBox(-12F,-10.15F,-12F,24F,2F,24F,new CubeDeformation(-0.15F))
            .texOffs(0,28).addBox(-12.02F,-19.95F,-12.03F,24F,10F,2F,new CubeDeformation(0F))
            .texOffs(54,28).addBox(-11.98F,-19.96F,10.03F,24F,10F,2F,new CubeDeformation(0F))
            .texOffs(108,28).addBox(-12.05F,-19.97F,-9.98F,2F,10F,20F,new CubeDeformation(0F))
            .texOffs(154,28).addBox(10.05F,-19.98F,-10.02F,2F,10F,20F,new CubeDeformation(0F))
            .texOffs(0,60).addBox(-9.95F,-11.03F,-9.95F,20F,1F,20F,new CubeDeformation(0F))
            .texOffs(82,60).addBox(-7.5F,-16.9F,-13.08F,15F,4F,1F,new CubeDeformation(0F))
            .texOffs(116,60).addBox(-9.8F,-16.25F,-12.75F,2F,3F,1F,new CubeDeformation(0F))
            .texOffs(124,60).addBox(7.8F,-16.25F,-12.75F,2F,3F,1F,new CubeDeformation(0F))
            .texOffs(32,115).addBox(-15.3F,-18.5F,0F,4F,8F,11F,new CubeDeformation(0F))
            .texOffs(64,115).addBox(-15.5F,-18.9F,-0.25F,4F,2F,12F,new CubeDeformation(0F))
            .texOffs(98,115).addBox(11.3F,-18.5F,0F,4F,8F,11F,new CubeDeformation(0F))
            .texOffs(130,115).addBox(11.5F,-18.9F,-0.25F,4F,2F,12F,new CubeDeformation(0F)),PartPose.offset(0F,48F,0F));
        PartDefinition tail=base.addOrReplaceChild("tail",CubeListBuilder.create()
            .texOffs(164,115).addBox(-1.5F,-2.3F,-0.5F,3F,4F,4F,new CubeDeformation(0F))
            .texOffs(180,115).addBox(-1.25F,0.8F,1.6F,2F,5F,3F,new CubeDeformation(0F)),PartPose.offset(0F,-18F,12F));
        PartDefinition lid=root.addOrReplaceChild("lid",CubeListBuilder.create()
            .texOffs(132,60).addBox(-12F,-6.14F,-24F,24F,6F,24F,new CubeDeformation(0F))
            .texOffs(154,92).addBox(-10F,-8F,-14F,20F,2F,13F,new CubeDeformation(0F))
            .texOffs(222,92).addBox(-12.2F,-6.3F,-14F,2F,6F,13F,new CubeDeformation(0F))
            .texOffs(0,115).addBox(10.2F,-6.3F,-14F,2F,6F,13F,new CubeDeformation(0F)),PartPose.offset(0F,28.1F,12F));
        PartDefinition head=lid.addOrReplaceChild("head",CubeListBuilder.create()
            .texOffs(0,92).addBox(-4.5F,-14F,-2F,9F,14F,7F,new CubeDeformation(0F))
            .texOffs(34,92).addBox(-3.6F,-13.8F,-4F,7F,9F,5F,new CubeDeformation(0F))
            .texOffs(60,92).addBox(-4.7F,-17F,-7F,9F,7F,9F,new CubeDeformation(0F))
            .texOffs(98,92).addBox(-4F,-12.8F,-9.5F,8F,4F,5F,new CubeDeformation(0F)),PartPose.offset(0F,-4.1F,-20F));
        PartDefinition ear_left=head.addOrReplaceChild("ear_left",CubeListBuilder.create()
            .texOffs(126,92).addBox(-1.6F,-5F,-0.8F,3F,5F,3F,new CubeDeformation(0F)),PartPose.offset(-4.1F,-14F,-2F));
        PartDefinition ear_right=head.addOrReplaceChild("ear_right",CubeListBuilder.create()
            .texOffs(140,92).addBox(-1.4F,-5.03F,-0.83F,3F,5F,3F,new CubeDeformation(0F)),PartPose.offset(4.1F,-14F,-2F));
        return LayerDefinition.create(mesh,256,256);
    }
    public void setAnimation(float open,double time) {
        lid.xRot=-(1F-(float)Math.pow(1F-open,3))*(float)Math.toRadians(85);
        float strength=Math.max(0F,(open-.35F)/.65F);
        head.xRot=.055F*(float)Math.sin(time*.14D)*strength;
        tail.yRot=.30F*(float)Math.sin(time*.23D)*strength;
        ear_left.zRot=.14F*(float)Math.sin(time*.24D)*strength;
        ear_right.zRot=-.14F*(float)Math.sin(time*.24D+1.4D)*strength;
    }
    public void render(PoseStack pose,VertexConsumer v,int light,int overlay) {
        pose.pushPose(); pose.scale(.5F,.5F,.5F);
        base.render(pose,v,light,overlay); lid.render(pose,v,light,overlay); pose.popPose();
    }
}
