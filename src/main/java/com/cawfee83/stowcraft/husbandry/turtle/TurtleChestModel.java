package com.cawfee83.stowcraft.husbandry.turtle;
import com.cawfee83.stowcraft.Stowcraft;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.geom.*;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.resources.ResourceLocation;
public final class TurtleChestModel {
    public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation(Stowcraft.MODID,"turtle_chest"),"main");
    private final ModelPart base,lid,flipper_fl,flipper_fr,flipper_rl,flipper_rr,head,tail;
    public TurtleChestModel(ModelPart root) {
        base=root.getChild("base");
        lid=root.getChild("lid");
        flipper_fl=base.getChild("flipper_fl");
        flipper_fr=base.getChild("flipper_fr");
        flipper_rl=base.getChild("flipper_rl");
        flipper_rr=base.getChild("flipper_rr");
        head=base.getChild("head");
        tail=base.getChild("tail");
    }
    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh=new MeshDefinition(); PartDefinition root=mesh.getRoot();
        PartDefinition base=root.addOrReplaceChild("base",CubeListBuilder.create()
            .texOffs(0,12).addBox(-13F,-5.15F,-12.906F,26F,2F,26F,new CubeDeformation(-0.15F))
            .texOffs(106,12).addBox(-13.02F,-11.95F,-13.03F,26F,7F,2F,new CubeDeformation(0F))
            .texOffs(164,12).addBox(-12.98F,-11.96F,11.03F,26F,7F,2F,new CubeDeformation(0F))
            .texOffs(0,42).addBox(-13.05F,-11.97F,-10.98F,2F,7F,22F,new CubeDeformation(0F))
            .texOffs(50,42).addBox(11.05F,-11.98F,-11.02F,2F,7F,22F,new CubeDeformation(0F))
            .texOffs(100,42).addBox(-10.95F,-6.03F,-10.95F,22F,1F,22F,new CubeDeformation(0F))
            .texOffs(190,42).addBox(-7.5F,-10F,-14.08F,15F,4F,1F,new CubeDeformation(0F))
            .texOffs(224,42).addBox(-9.8F,-9.35F,-13.75F,2F,3F,1F,new CubeDeformation(0F))
            .texOffs(232,42).addBox(7.8F,-9.35F,-13.75F,2F,3F,1F,new CubeDeformation(0F)),PartPose.offset(0F,48F,0F));
        PartDefinition flipper_fl=base.addOrReplaceChild("flipper_fl",CubeListBuilder.create()
            .texOffs(0,0).addBox(-6F,-0.2F,-3F,7F,3F,7F,new CubeDeformation(0F))
            .texOffs(30,0).addBox(-7F,1.4F,-4F,4F,2F,5F,new CubeDeformation(0F)),PartPose.offset(-10F,-4F,-8F));
        PartDefinition flipper_fr=base.addOrReplaceChild("flipper_fr",CubeListBuilder.create()
            .texOffs(50,0).addBox(0F,-0.2F,-3F,7F,3F,7F,new CubeDeformation(0F))
            .texOffs(80,0).addBox(4F,1.4F,-4F,4F,2F,5F,new CubeDeformation(0F)),PartPose.offset(9F,-4F,-8F));
        PartDefinition flipper_rl=base.addOrReplaceChild("flipper_rl",CubeListBuilder.create()
            .texOffs(100,0).addBox(-6F,-0.24F,-3.18F,7F,3F,7F,new CubeDeformation(0F))
            .texOffs(130,0).addBox(-7F,1.4F,-4F,4F,2F,5F,new CubeDeformation(0F)),PartPose.offset(-9F,-4F,9F));
        PartDefinition flipper_rr=base.addOrReplaceChild("flipper_rr",CubeListBuilder.create()
            .texOffs(150,0).addBox(0F,-0.24F,-3.18F,7F,3F,7F,new CubeDeformation(0F))
            .texOffs(180,0).addBox(4F,1.4F,-4F,4F,2F,5F,new CubeDeformation(0F)),PartPose.offset(9F,-4F,9F));
        PartDefinition head=base.addOrReplaceChild("head",CubeListBuilder.create()
            .texOffs(100,129).addBox(-3.6F,-3.1F,-4.4F,7F,5F,5F,new CubeDeformation(0F))
            .texOffs(126,129).addBox(-4.55F,-6.05F,-8F,9F,6F,6F,new CubeDeformation(0F))
            .texOffs(158,129).addBox(-3.65F,-2.95F,-9.4F,7F,3F,3F,new CubeDeformation(0F)),PartPose.offset(0F,-7F,-11F));
        PartDefinition tail=base.addOrReplaceChild("tail",CubeListBuilder.create()
            .texOffs(180,129).addBox(-1.6F,-1.7F,0F,3F,3F,5F,new CubeDeformation(0F)),PartPose.offset(0F,-5F,12F));
        PartDefinition lid=root.addOrReplaceChild("lid",CubeListBuilder.create()
            .texOffs(0,73).addBox(-13F,-4.24F,-26F,26F,4F,26F,new CubeDeformation(0F))
            .texOffs(106,73).addBox(-11.5F,-7.1F,-24.5F,23F,3F,23F,new CubeDeformation(0F))
            .texOffs(0,105).addBox(-9.45F,-10.05F,-22.45F,19F,3F,19F,new CubeDeformation(0F))
            .texOffs(78,105).addBox(-6.4F,-12F,-19.4F,13F,2F,13F,new CubeDeformation(0F))
            .texOffs(132,105).addBox(-13.1F,-2.7F,-26.3F,26F,2F,2F,new CubeDeformation(0F))
            .texOffs(190,105).addBox(-12.856F,-2.75F,-1.65F,26F,2F,2F,new CubeDeformation(0F))
            .texOffs(0,129).addBox(-13.3F,-2.8F,-24.1F,2F,2F,22F,new CubeDeformation(0F))
            .texOffs(50,129).addBox(11.35F,-2.85F,-24.1F,2F,2F,22F,new CubeDeformation(0F)),PartPose.offset(0F,36.2F,13F));
        return LayerDefinition.create(mesh,256,256);
    }
    public void setAnimation(float open,double time) {
        lid.xRot=-(1F-(float)Math.pow(1F-open,3))*(float)Math.toRadians(78);
        float strength=Math.max(0F,(open-.35F)/.65F);
        head.xRot=.055F*(float)Math.sin(time*.14D)*strength;
        tail.yRot=.30F*(float)Math.sin(time*.23D)*strength;
        flipper_fl.yRot=.14F*(float)Math.sin(time*.19D)*strength;
        flipper_fr.yRot=-flipper_fl.yRot;
        flipper_rl.yRot=-flipper_fl.yRot;
        flipper_rr.yRot=flipper_fl.yRot;
    }
    public void render(PoseStack pose,VertexConsumer v,int light,int overlay) {
        pose.pushPose(); pose.scale(.5F,.5F,.5F);
        base.render(pose,v,light,overlay); lid.render(pose,v,light,overlay); pose.popPose();
    }
}
