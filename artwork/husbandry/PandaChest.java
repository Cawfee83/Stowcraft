package com.cawfee83.stowcraft.husbandry.panda;
import com.cawfee83.stowcraft.Stowcraft;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.geom.*;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.resources.ResourceLocation;
public final class PandaChestModel {
    public static final ModelLayerLocation LAYER_LOCATION=new ModelLayerLocation(new ResourceLocation(Stowcraft.MODID,"panda_chest"),"main");
    private final ModelPart base,lid,head;
    public PandaChestModel(ModelPart root){base=root.getChild("base");lid=root.getChild("lid");head=lid.getChild("head");}
    public static LayerDefinition createBodyLayer(){
        MeshDefinition mesh=new MeshDefinition();PartDefinition root=mesh.getRoot();
        root.addOrReplaceChild("base",CubeListBuilder.create().texOffs(0, 0).addBox(-13F, -7.1F, -10.8F, 26F, 4F, 22F,new CubeDeformation(0F))
                .texOffs(98, 0).addBox(-13.018F, -16.56F, -10.782F, 26F, 10F, 4F,new CubeDeformation(0F))
                .texOffs(160, 0).addBox(-13.04F, -16.62F, 8.8F, 26F, 10F, 4F,new CubeDeformation(0F))
                .texOffs(0, 28).addBox(9.04F, -16.66F, -6.96F, 4F, 10F, 16F,new CubeDeformation(0F))
                .texOffs(42, 28).addBox(-13.058F, -16.7F, -6.92F, 4F, 10F, 16F,new CubeDeformation(0F))
                .texOffs(84, 28).addBox(-9.2F, -8.8F, -6.7F, 18F, 2F, 16F,new CubeDeformation(0F))
                .texOffs(154, 28).addBox(8.782F, -12.5F, 1.6F, 6F, 10F, 10F,new CubeDeformation(0F))
                .texOffs(188, 28).addBox(8.52F, -4.1F, -2.4F, 6F, 4F, 10F,new CubeDeformation(0F))
                .texOffs(222, 28).addBox(7.9F, -15F, -10.3F, 6F, 8F, 4F,new CubeDeformation(0F))
                .texOffs(0, 56).addBox(7.74F, -8.84F, -13F, 6F, 6F, 6F,new CubeDeformation(0F))
                .texOffs(26, 56).addBox(-14.8F, -12.536F, 1.6F, 6F, 10F, 10F,new CubeDeformation(0F))
                .texOffs(60, 56).addBox(-15.08F, -4.142F, -2.4F, 6F, 4F, 10F,new CubeDeformation(0F))
                .texOffs(94, 56).addBox(-13.9F, -15.042F, -10.3F, 6F, 8F, 4F,new CubeDeformation(0F))
                .texOffs(116, 56).addBox(-14.06F, -8.878F, -13F, 6F, 6F, 6F,new CubeDeformation(0F))
                .texOffs(142, 56).addBox(-8.2F, -15.4F, -11.44F, 16F, 8F, 2F,new CubeDeformation(0F))
                .texOffs(180, 56).addBox(-7F, -13.3F, -12.36F, 14F, 4F, 2F,new CubeDeformation(0F))
                .texOffs(214, 56).addBox(-3.1F, -10.3F, 11.4F, 6F, 4F, 4F,new CubeDeformation(0F)),PartPose.offset(0F, 48F, 0F));
        PartDefinition lidPart = root.addOrReplaceChild("lid",CubeListBuilder.create().texOffs(0, 78).addBox(-12.96F, -6.16F, -24F, 26F, 6F, 24F,new CubeDeformation(0F))
                .texOffs(102, 78).addBox(-13F, -5.3F, -20.2F, 26F, 4F, 6F,new CubeDeformation(0F)),PartPose.offset(0F, 31.2F, 13.2F));
        lidPart.addOrReplaceChild("head",CubeListBuilder.create().texOffs(168, 78).addBox(-8.7F, -8.8F, -9F, 18F, 10F, 10F,new CubeDeformation(0F))
                .texOffs(226, 78).addBox(8.2F, -5.4F, -7.7F, 2F, 6F, 6F,new CubeDeformation(0F))
                .texOffs(0, 110).addBox(-10.24F, -5.46F, -7.64F, 2F, 6F, 6F,new CubeDeformation(0F))
                .texOffs(18, 110).addBox(-5.1F, -3.14F, -10.44F, 10F, 4F, 4F,new CubeDeformation(0F))
                .texOffs(48, 110).addBox(-2.1F, -3.64F, -11.36F, 4F, 2F, 2F,new CubeDeformation(0F))
                .texOffs(62, 110).addBox(5.9F, -11.16F, -6.1F, 4F, 4F, 4F,new CubeDeformation(0F))
                .texOffs(80, 110).addBox(7.34F, -12.7F, -5.6F, 2F, 2F, 2F,new CubeDeformation(0F))
                .texOffs(90, 110).addBox(7.1F, -9.74F, -6.36F, 2F, 2F, 2F,new CubeDeformation(0F))
                .texOffs(100, 110).addBox(-9.9F, -11.196F, -6.1F, 4F, 4F, 4F,new CubeDeformation(0F))
                .texOffs(118, 110).addBox(-8.46F, -12.742F, -5.6F, 2F, 2F, 2F,new CubeDeformation(0F))
                .texOffs(128, 110).addBox(-8.718F, -9.778F, -6.36F, 2F, 2F, 2F,new CubeDeformation(0F)),PartPose.offset(0F, -1.8F, -17.6F));
        return LayerDefinition.create(mesh,256,256);
    }
    public void setAnimation(float open,double time){
        lid.xRot=-(1F-(float)Math.pow(1F-open,3))*(float)Math.toRadians(85);
        float strength=Math.max(0F,(open-.6F)/.4F);
        head.xRot=.055F*(float)Math.sin(time*.12D)*strength;
        head.zRot=.035F*(float)Math.sin(time*.09D+1D)*strength;
    }
    public void render(PoseStack pose,VertexConsumer v,int light,int overlay){
        pose.pushPose();pose.scale(.5F,.5F,.5F);
        base.render(pose,v,light,overlay);lid.render(pose,v,light,overlay);pose.popPose();
    }
}
