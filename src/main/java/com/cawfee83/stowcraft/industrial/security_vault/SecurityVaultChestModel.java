package com.cawfee83.stowcraft.industrial.security_vault;
import com.cawfee83.stowcraft.Stowcraft;
import com.mojang.blaze3d.vertex.*;
import net.minecraft.client.model.geom.*;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.client.renderer.*;
import net.minecraft.resources.ResourceLocation;
public final class SecurityVaultChestModel {
    public static final ModelLayerLocation LAYER_LOCATION=new ModelLayerLocation(new ResourceLocation(Stowcraft.MODID,"security_vault_chest"),"main");
    private final ModelPart base,lid,wheel,bolt_0,bolt_1;
    private float openness;
    public SecurityVaultChestModel(ModelPart root){
        base=root.getChild("base");
        lid=root.getChild("lid");
        wheel=lid.getChild("wheel");
        bolt_0=lid.getChild("bolt_0");
        bolt_1=lid.getChild("bolt_1");
    }
    public static LayerDefinition createBodyLayer(){
        MeshDefinition mesh=new MeshDefinition(); PartDefinition root=mesh.getRoot();
        PartDefinition base=root.addOrReplaceChild("base",CubeListBuilder.create()
            .texOffs(0,0).addBox(-13F,-2F,-13F,26F,2F,26F,new CubeDeformation(0F))
            .texOffs(106,0).addBox(-13F,-28F,11F,26F,26F,2F,new CubeDeformation(0F))
            .texOffs(164,0).addBox(-13F,-28F,-11F,2F,26F,22F,new CubeDeformation(0F))
            .texOffs(0,50).addBox(11F,-28F,-11F,2F,26F,22F,new CubeDeformation(0F))
            .texOffs(50,50).addBox(-13F,-30F,-13F,26F,2F,26F,new CubeDeformation(0F))
            .texOffs(156,50).addBox(-13F,-28F,-13F,3F,26F,2F,new CubeDeformation(0F))
            .texOffs(168,50).addBox(10F,-28F,-13F,3F,26F,2F,new CubeDeformation(0F))
            .texOffs(180,50).addBox(-10F,-28F,-13F,20F,3F,2F,new CubeDeformation(0F))
            .texOffs(0,100).addBox(-10F,-5F,-13F,20F,3F,2F,new CubeDeformation(0F))
            .texOffs(202,124).addBox(-13.7F,-12F,-13.92F,3F,4F,3F,new CubeDeformation(0F))
            .texOffs(216,124).addBox(-13.7F,-24F,-13.92F,3F,4F,3F,new CubeDeformation(0F))
            .texOffs(0,141).addBox(-7F,-28.08F,-13.62F,14F,2F,1F,new CubeDeformation(0F)),PartPose.offset(0F,48F,0F));
        PartDefinition lid=root.addOrReplaceChild("lid",CubeListBuilder.create()
            .texOffs(46,100).addBox(1F,-10F,0F,20F,20F,2F,new CubeDeformation(0F))
            .texOffs(92,100).addBox(6F,6.92F,-1.5F,10F,3F,2F,new CubeDeformation(0F))
            .texOffs(118,100).addBox(3F,4F,-1.58F,16F,3F,2F,new CubeDeformation(0F))
            .texOffs(156,100).addBox(0.92F,-4F,-1.66F,20F,8F,2F,new CubeDeformation(0F))
            .texOffs(202,100).addBox(3F,-7F,-1.74F,16F,3F,2F,new CubeDeformation(0F))
            .texOffs(0,124).addBox(6F,-10.08F,-1.82F,10F,3F,2F,new CubeDeformation(0F)),PartPose.offset(-11F,33F,-13.5F));
        PartDefinition wheel=lid.addOrReplaceChild("wheel",CubeListBuilder.create()
            .texOffs(26,124).addBox(-2.5F,-2.5F,-1.2F,5F,5F,2F,new CubeDeformation(0F))
            .texOffs(42,124).addBox(-7F,-1F,-0.8F,14F,2F,1F,new CubeDeformation(0F))
            .texOffs(74,124).addBox(-1F,-7F,-0.95F,2F,14F,1F,new CubeDeformation(0F))
            .texOffs(82,124).addBox(-4F,4.92F,-1.4F,8F,2F,1F,new CubeDeformation(0F))
            .texOffs(102,124).addBox(-4F,-7.08F,-1.32F,8F,2F,1F,new CubeDeformation(0F))
            .texOffs(122,124).addBox(-7.08F,-4F,-1.24F,2F,8F,1F,new CubeDeformation(0F))
            .texOffs(130,124).addBox(4.92F,-4F,-1.16F,2F,8F,1F,new CubeDeformation(0F))
            .texOffs(138,124).addBox(-6F,2.9F,-1.08F,3F,3F,1F,new CubeDeformation(0F))
            .texOffs(148,124).addBox(3F,2.8F,-1F,3F,3F,1F,new CubeDeformation(0F))
            .texOffs(158,124).addBox(-6F,-6F,-0.92F,3F,3F,1F,new CubeDeformation(0F))
            .texOffs(168,124).addBox(3F,-6.1F,-0.84F,3F,3F,1F,new CubeDeformation(0F)),PartPose.offset(11F,0F,-2.5F));
        PartDefinition bolt_0=lid.addOrReplaceChild("bolt_0",CubeListBuilder.create()
            .texOffs(178,124).addBox(-1F,-3F,-0.12F,2F,6F,3F,new CubeDeformation(0F)),PartPose.offset(1.5F,0F,-0.3F));
        PartDefinition bolt_1=lid.addOrReplaceChild("bolt_1",CubeListBuilder.create()
            .texOffs(190,124).addBox(-1F,-3F,-0.12F,2F,6F,3F,new CubeDeformation(0F)),PartPose.offset(20.5F,0F,-0.3F));
        return LayerDefinition.create(mesh,256,256);
    }
    public void setAnimation(float open,double time){
        openness=open;
        float unlock=Math.min(1F,open*4F);
        float strength=Math.max(0F,(open-.25F)/.75F);
        float eased=1F-(float)Math.pow(1F-strength,3);
        lid.yRot=eased*1.57F;
        wheel.zRot=-unlock*1.57F;
        bolt_0.x=1.5F+2.2F*unlock;
        bolt_1.x=20.5F-2.2F*unlock;
    }
    public void render(PoseStack pose,MultiBufferSource buffers,ResourceLocation texture,int light,int overlay){
        pose.pushPose(); pose.scale(.5F,.5F,.5F);
        VertexConsumer solid=buffers.getBuffer(RenderType.entityCutoutNoCull(texture));
        base.render(pose,solid,light,overlay);lid.render(pose,solid,light,overlay);
        pose.popPose();
    }
}
