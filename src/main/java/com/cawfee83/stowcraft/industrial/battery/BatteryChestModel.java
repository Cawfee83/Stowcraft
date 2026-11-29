package com.cawfee83.stowcraft.industrial.battery;
import com.cawfee83.stowcraft.Stowcraft;
import com.mojang.blaze3d.vertex.*;
import net.minecraft.client.model.geom.*;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.client.renderer.*;
import net.minecraft.resources.ResourceLocation;
public final class BatteryChestModel {
    public static final ModelLayerLocation LAYER_LOCATION=new ModelLayerLocation(new ResourceLocation(Stowcraft.MODID,"battery_chest"),"main");
    private final ModelPart base,indicator,extra_charge,breaker,lid;
    private float openness;
    public BatteryChestModel(ModelPart root){
        base=root.getChild("base");
        indicator=base.getChild("indicator");
        extra_charge=base.getChild("extra_charge");
        breaker=base.getChild("breaker");
        lid=root.getChild("lid");
    }
    public static LayerDefinition createBodyLayer(){
        MeshDefinition mesh=new MeshDefinition(); PartDefinition root=mesh.getRoot();
        PartDefinition base=root.addOrReplaceChild("base",CubeListBuilder.create()
            .texOffs(0,0).addBox(-13F,-2F,-13F,26F,2F,26F,new CubeDeformation(0F))
            .texOffs(106,0).addBox(-13F,-22F,11F,26F,20F,2F,new CubeDeformation(0F))
            .texOffs(164,0).addBox(-13F,-22F,-11F,2F,20F,22F,new CubeDeformation(0F))
            .texOffs(0,44).addBox(11F,-22F,-11F,2F,20F,22F,new CubeDeformation(0F))
            .texOffs(50,44).addBox(-13F,-22F,-13F,26F,20F,2F,new CubeDeformation(0F))
            .texOffs(214,44).addBox(-7F,-10F,-13.62F,14F,4F,1F,new CubeDeformation(0F))
            .texOffs(128,88).addBox(-10F,-19F,-13.44F,18F,5F,1F,new CubeDeformation(0F)),PartPose.offset(0F,48F,0F));
        PartDefinition indicator=base.addOrReplaceChild("indicator",CubeListBuilder.create()
            .texOffs(168,88).addBox(-8.8F,-18F,-13.83F,2F,3F,1F,new CubeDeformation(0F))
            .texOffs(176,88).addBox(-5.25F,-18F,-13.83F,2F,3F,1F,new CubeDeformation(0F))
            .texOffs(184,88).addBox(-1.7F,-18F,-13.83F,2F,3F,1F,new CubeDeformation(0F))
            .texOffs(192,88).addBox(1.85F,-18F,-13.83F,2F,3F,1F,new CubeDeformation(0F)),PartPose.offset(0F,0F,0F));
        PartDefinition extra_charge=base.addOrReplaceChild("extra_charge",CubeListBuilder.create()
            .texOffs(200,88).addBox(5.4F,-18F,-13.83F,2F,3F,1F,new CubeDeformation(0F)),PartPose.offset(0F,0F,0F));
        PartDefinition breaker=base.addOrReplaceChild("breaker",CubeListBuilder.create()
            .texOffs(216,88).addBox(-1.4F,-1.5F,-1.15F,3F,3F,2F,new CubeDeformation(0F))
            .texOffs(228,88).addBox(-1F,-5F,-1.8F,2F,5F,2F,new CubeDeformation(0F)),PartPose.offset(10F,-15F,-13F));
        PartDefinition lid=root.addOrReplaceChild("lid",CubeListBuilder.create()
            .texOffs(108,44).addBox(-13F,-5F,-26F,26F,5F,26F,new CubeDeformation(0F))
            .texOffs(0,88).addBox(-9F,-6.8F,-18F,4F,2F,6F,new CubeDeformation(0F))
            .texOffs(22,88).addBox(-8.5F,-8.6F,-16.9F,3F,2F,4F,new CubeDeformation(0F))
            .texOffs(38,88).addBox(5F,-6.8F,-18F,4F,2F,6F,new CubeDeformation(0F))
            .texOffs(60,88).addBox(5.5F,-8.6F,-16.9F,3F,2F,4F,new CubeDeformation(0F))
            .texOffs(76,88).addBox(-10F,-5.8F,-9F,20F,1F,5F,new CubeDeformation(0F)),PartPose.offset(0F,26F,13F));
        return LayerDefinition.create(mesh,256,256);
    }
    public void setAnimation(float open,double time){
        openness=open;
        float unlock=Math.min(1F,open*4F);
        float strength=Math.max(0F,(open-.25F)/.75F);
        float eased=1F-(float)Math.pow(1F-strength,3);
        lid.xRot=-eased*(float)Math.toRadians(82);
        breaker.xRot=-unlock*1.15F;
    }
    public void render(PoseStack pose,MultiBufferSource buffers,ResourceLocation texture,int light,int overlay){
        pose.pushPose(); pose.scale(.5F,.5F,.5F);
        VertexConsumer solid=buffers.getBuffer(RenderType.entityCutoutNoCull(texture));
        indicator.visible=false;extra_charge.visible=false;
        try{base.render(pose,solid,light,overlay);lid.render(pose,solid,light,overlay);}finally{indicator.visible=true;extra_charge.visible=true;}
        pose.pushPose();base.translateAndRotate(pose);indicator.render(pose,solid,LightTexture.FULL_BRIGHT,overlay);if(openness>.35F)extra_charge.render(pose,solid,LightTexture.FULL_BRIGHT,overlay);pose.popPose();
        pose.popPose();
    }
}
