package com.cawfee83.stowcraft.industrial.compressor;
import com.cawfee83.stowcraft.Stowcraft;
import com.mojang.blaze3d.vertex.*;
import net.minecraft.client.model.geom.*;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.client.renderer.*;
import net.minecraft.resources.ResourceLocation;
public final class CompressorChestModel {
    public static final ModelLayerLocation LAYER_LOCATION=new ModelLayerLocation(new ResourceLocation(Stowcraft.MODID,"compressor_chest"),"main");
    private final ModelPart base,fan,needle,lid;
    private float openness;
    public CompressorChestModel(ModelPart root){
        base=root.getChild("base");
        fan=base.getChild("fan");
        needle=base.getChild("needle");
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
            .texOffs(0,88).addBox(-14.3F,-6F,-8F,2F,1F,15F,new CubeDeformation(0F))
            .texOffs(36,88).addBox(-14.3F,-8.9F,-8F,2F,1F,15F,new CubeDeformation(0F))
            .texOffs(72,88).addBox(-14.3F,-11.8F,-8F,2F,1F,15F,new CubeDeformation(0F))
            .texOffs(108,88).addBox(-14.3F,-14.7F,-8F,2F,1F,15F,new CubeDeformation(0F))
            .texOffs(144,88).addBox(-14.3F,-17.6F,-8F,2F,1F,15F,new CubeDeformation(0F))
            .texOffs(180,88).addBox(12.3F,-6F,-8F,2F,1F,15F,new CubeDeformation(0F))
            .texOffs(216,88).addBox(12.3F,-8.9F,-8F,2F,1F,15F,new CubeDeformation(0F))
            .texOffs(0,106).addBox(12.3F,-11.8F,-8F,2F,1F,15F,new CubeDeformation(0F))
            .texOffs(36,106).addBox(12.3F,-14.7F,-8F,2F,1F,15F,new CubeDeformation(0F))
            .texOffs(72,106).addBox(12.3F,-17.6F,-8F,2F,1F,15F,new CubeDeformation(0F))
            .texOffs(108,106).addBox(-6.5F,-21F,-13.48F,13F,11F,1F,new CubeDeformation(0F))
            .texOffs(198,106).addBox(-11.9F,-21.8F,-13.8F,5F,5F,1F,new CubeDeformation(0F)),PartPose.offset(0F,48F,0F));
        PartDefinition fan=base.addOrReplaceChild("fan",CubeListBuilder.create()
            .texOffs(138,106).addBox(-1.5F,-1.5F,-1.3F,3F,3F,2F,new CubeDeformation(0F))
            .texOffs(150,106).addBox(-1.58F,-4.5F,-0.83F,3F,4F,1F,new CubeDeformation(0F))
            .texOffs(160,106).addBox(1F,-0.58F,-0.75F,5F,2F,1F,new CubeDeformation(0F))
            .texOffs(174,106).addBox(-1.58F,0.5F,-0.67F,3F,4F,1F,new CubeDeformation(0F))
            .texOffs(184,106).addBox(-6F,-0.6F,-0.59F,5F,2F,1F,new CubeDeformation(0F)),PartPose.offset(0F,-15.5F,-13.8F));
        PartDefinition needle=base.addOrReplaceChild("needle",CubeListBuilder.create()
            .texOffs(212,106).addBox(-0.45F,-1.9F,-0.25F,1F,2F,1F,new CubeDeformation(0F)),PartPose.offset(-9.4F,-19.3F,-14.2F));
        PartDefinition lid=root.addOrReplaceChild("lid",CubeListBuilder.create()
            .texOffs(108,44).addBox(-13F,-5F,-26F,26F,5F,26F,new CubeDeformation(0F))
            .texOffs(0,124).addBox(-5F,-7.8F,-19F,10F,3F,12F,new CubeDeformation(0F))
            .texOffs(46,124).addBox(-4F,-8.5F,-18.5F,1F,1F,11F,new CubeDeformation(0F))
            .texOffs(72,124).addBox(-1F,-8.5F,-18.5F,1F,1F,11F,new CubeDeformation(0F))
            .texOffs(98,124).addBox(2F,-8.5F,-18.5F,1F,1F,11F,new CubeDeformation(0F)),PartPose.offset(0F,26F,13F));
        return LayerDefinition.create(mesh,256,256);
    }
    public void setAnimation(float open,double time){
        openness=open;
        float unlock=Math.min(1F,open*4F);
        float strength=Math.max(0F,(open-.25F)/.75F);
        float eased=1F-(float)Math.pow(1F-strength,3);
        lid.xRot=-eased*(float)Math.toRadians(82);
        fan.zRot=(float)(time*.27D)*strength;
        needle.zRot=-.8F+1.4F*strength;
    }
    public void render(PoseStack pose,MultiBufferSource buffers,ResourceLocation texture,int light,int overlay){
        pose.pushPose(); pose.scale(.5F,.5F,.5F);
        VertexConsumer solid=buffers.getBuffer(RenderType.entityCutoutNoCull(texture));
        base.render(pose,solid,light,overlay);lid.render(pose,solid,light,overlay);
        pose.popPose();
    }
}
