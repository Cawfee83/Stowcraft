package com.cawfee83.stowcraft.hostility.ghast;
import com.cawfee83.stowcraft.Stowcraft;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.geom.*;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.resources.ResourceLocation;
public final class GhastChestModel {
    public static final ModelLayerLocation LAYER_LOCATION=new ModelLayerLocation(new ResourceLocation(Stowcraft.MODID,"ghast_chest"),"main");
    private final ModelPart base,lid,head,tentacle_00,tentacle_01,tentacle_02,tentacle_10,tentacle_11,tentacle_12,tentacle_20,tentacle_21,tentacle_22;
    private float openness;
    private double animationTime;
    public GhastChestModel(ModelPart root){
        base=root.getChild("base");
        lid=root.getChild("lid");
        head=lid.getChild("head");
        tentacle_00=base.getChild("tentacle_00");
        tentacle_01=base.getChild("tentacle_01");
        tentacle_02=base.getChild("tentacle_02");
        tentacle_10=base.getChild("tentacle_10");
        tentacle_11=base.getChild("tentacle_11");
        tentacle_12=base.getChild("tentacle_12");
        tentacle_20=base.getChild("tentacle_20");
        tentacle_21=base.getChild("tentacle_21");
        tentacle_22=base.getChild("tentacle_22");
    }
    public static LayerDefinition createBodyLayer(){
        MeshDefinition mesh=new MeshDefinition(); PartDefinition root=mesh.getRoot();
        PartDefinition base=root.addOrReplaceChild("base",CubeListBuilder.create()
            .texOffs(0,0).addBox(-12.82F,-9F,-12.8F,25F,2F,25F,new CubeDeformation(0F))
            .texOffs(102,0).addBox(-13.1F,-22.77F,-13.13F,26F,14F,2F,new CubeDeformation(0F))
            .texOffs(160,0).addBox(-12.9F,-22.82F,11.12F,26F,14F,2F,new CubeDeformation(0F))
            .texOffs(0,29).addBox(-13.2F,-22.87F,-11.23F,2F,14F,22F,new CubeDeformation(0F))
            .texOffs(50,29).addBox(11.2F,-22.92F,-10.95F,2F,14F,22F,new CubeDeformation(0F))
            .texOffs(100,29).addBox(-11.15F,-10.15F,-11.14F,22F,1F,22F,new CubeDeformation(0F))
            .texOffs(190,29).addBox(-7.4F,-16F,-14.25F,15F,4F,1F,new CubeDeformation(0F))
            .texOffs(224,29).addBox(-9.4F,-15.35F,-13.93F,2F,3F,1F,new CubeDeformation(0F))
            .texOffs(232,29).addBox(7.63F,-15.4F,-13.87F,2F,3F,1F,new CubeDeformation(0F)),PartPose.offset(0F,48F,0F));
        PartDefinition lid=root.addOrReplaceChild("lid",CubeListBuilder.create()
            .texOffs(0,67).addBox(-13F,-6.03F,-26F,26F,6F,26F,new CubeDeformation(0F)),PartPose.offset(0F,24.72F,13F));
        PartDefinition head=lid.addOrReplaceChild("head",CubeListBuilder.create()
            .texOffs(106,67).addBox(-12.4F,-8F,-27.3F,25F,9F,3F,new CubeDeformation(0F)),PartPose.offset(0F,0F,0F));
        PartDefinition tentacle_00=base.addOrReplaceChild("tentacle_00",CubeListBuilder.create()
            .texOffs(164,67).addBox(-1.5F,-1.3F,-1.5F,3F,8F,3F,new CubeDeformation(0F)),PartPose.offset(-6.5F,-7.2F,-6.5F));
        PartDefinition tentacle_01=base.addOrReplaceChild("tentacle_01",CubeListBuilder.create()
            .texOffs(178,67).addBox(-1.5F,-0.8F,-1.5F,3F,7F,3F,new CubeDeformation(0F)),PartPose.offset(-6.5F,-7.2F,0.7F));
        PartDefinition tentacle_02=base.addOrReplaceChild("tentacle_02",CubeListBuilder.create()
            .texOffs(192,67).addBox(-1.5F,-0.3F,-1.5F,3F,6F,3F,new CubeDeformation(0F)),PartPose.offset(-6.5F,-7.2F,7.9F));
        PartDefinition tentacle_10=base.addOrReplaceChild("tentacle_10",CubeListBuilder.create()
            .texOffs(206,67).addBox(-1.5F,-0.8F,-1.5F,3F,7F,3F,new CubeDeformation(0F)),PartPose.offset(0.7F,-7.2F,-6.5F));
        PartDefinition tentacle_11=base.addOrReplaceChild("tentacle_11",CubeListBuilder.create()
            .texOffs(220,67).addBox(-1.5F,-0.3F,-1.5F,3F,6F,3F,new CubeDeformation(0F)),PartPose.offset(0.7F,-7.2F,0.7F));
        PartDefinition tentacle_12=base.addOrReplaceChild("tentacle_12",CubeListBuilder.create()
            .texOffs(234,67).addBox(-1.5F,-1.3F,-1.5F,3F,8F,3F,new CubeDeformation(0F)),PartPose.offset(0.7F,-7.2F,7.9F));
        PartDefinition tentacle_20=base.addOrReplaceChild("tentacle_20",CubeListBuilder.create()
            .texOffs(0,101).addBox(-1.5F,-0.3F,-1.5F,3F,6F,3F,new CubeDeformation(0F)),PartPose.offset(7.9F,-7.2F,-6.5F));
        PartDefinition tentacle_21=base.addOrReplaceChild("tentacle_21",CubeListBuilder.create()
            .texOffs(14,101).addBox(-1.5F,-1.3F,-1.5F,3F,8F,3F,new CubeDeformation(0F)),PartPose.offset(7.9F,-7.2F,0.7F));
        PartDefinition tentacle_22=base.addOrReplaceChild("tentacle_22",CubeListBuilder.create()
            .texOffs(28,101).addBox(-1.5F,-0.8F,-1.5F,3F,7F,3F,new CubeDeformation(0F)),PartPose.offset(7.9F,-7.2F,7.9F));
        return LayerDefinition.create(mesh,256,256);
    }
    public void setAnimation(float open,double time){
        openness=open; animationTime=time;
        lid.xRot=-(1F-(float)Math.pow(1F-open,3))*(float)Math.toRadians(85);
        float strength=Math.max(0F,(open-.30F)/.70F);
        tentacle_00.xRot=.17F*(float)Math.sin(time*.20D+0D)*strength;
        tentacle_00.zRot=.09F*(float)Math.cos(time*.17D+0D)*strength;
        tentacle_01.xRot=.17F*(float)Math.sin(time*.20D+1.4D)*strength;
        tentacle_01.zRot=.09F*(float)Math.cos(time*.17D+1D)*strength;
        tentacle_02.xRot=.17F*(float)Math.sin(time*.20D+2.8D)*strength;
        tentacle_02.zRot=.09F*(float)Math.cos(time*.17D+2D)*strength;
        tentacle_10.xRot=.17F*(float)Math.sin(time*.20D+1D)*strength;
        tentacle_10.zRot=.09F*(float)Math.cos(time*.17D+1.2D)*strength;
        tentacle_11.xRot=.17F*(float)Math.sin(time*.20D+2.4D)*strength;
        tentacle_11.zRot=.09F*(float)Math.cos(time*.17D+2.2D)*strength;
        tentacle_12.xRot=.17F*(float)Math.sin(time*.20D+3.8D)*strength;
        tentacle_12.zRot=.09F*(float)Math.cos(time*.17D+3.2D)*strength;
        tentacle_20.xRot=.17F*(float)Math.sin(time*.20D+2D)*strength;
        tentacle_20.zRot=.09F*(float)Math.cos(time*.17D+2.4D)*strength;
        tentacle_21.xRot=.17F*(float)Math.sin(time*.20D+3.4D)*strength;
        tentacle_21.zRot=.09F*(float)Math.cos(time*.17D+3.4D)*strength;
        tentacle_22.xRot=.17F*(float)Math.sin(time*.20D+4.8D)*strength;
        tentacle_22.zRot=.09F*(float)Math.cos(time*.17D+4.4D)*strength;
    }
    public void render(PoseStack pose,MultiBufferSource buffers,ResourceLocation texture,int light,int overlay){
        pose.pushPose(); pose.scale(.5F,.5F,.5F);
        VertexConsumer solid=buffers.getBuffer(RenderType.entityCutoutNoCull(texture));

        try {
            base.render(pose,solid,light,overlay);
            lid.render(pose,solid,light,overlay);
        } finally {

        }
        pose.popPose();
    }
}
