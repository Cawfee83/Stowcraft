package com.cawfee83.stowcraft.industrial.piston_vault;
import com.cawfee83.stowcraft.Stowcraft;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.geom.*;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.resources.ResourceLocation;
public final class PistonVaultChestModel {
    public static final ModelLayerLocation LAYER_LOCATION=new ModelLayerLocation(new ResourceLocation(Stowcraft.MODID,"piston_vault_chest"),"main");
    private final ModelPart base,lid,ram_0,ram_1,lock,indicator;
    public PistonVaultChestModel(ModelPart root){
        base=root.getChild("base");
        lid=root.getChild("lid");
        ram_0=base.getChild("ram_0");
        ram_1=base.getChild("ram_1");
        lock=lid.getChild("lock");
        indicator=base.getChild("indicator");
    }
    public static LayerDefinition createBodyLayer(){
        MeshDefinition mesh=new MeshDefinition(); PartDefinition root=mesh.getRoot();
        PartDefinition base=root.addOrReplaceChild("base",CubeListBuilder.create()
            .texOffs(0,0).addBox(-12F,-2F,-12F,24F,2F,24F,new CubeDeformation(0F))
            .texOffs(98,0).addBox(-12F,-23F,-12F,24F,21F,2F,new CubeDeformation(0F))
            .texOffs(152,0).addBox(-12F,-23F,10F,24F,21F,2F,new CubeDeformation(0F))
            .texOffs(206,0).addBox(-12F,-23F,-10F,2F,21F,20F,new CubeDeformation(0F))
            .texOffs(0,43).addBox(10F,-23F,-10F,2F,21F,20F,new CubeDeformation(0F))
            .texOffs(46,43).addBox(-9.9F,-2.94F,-9.9F,20F,1F,20F,new CubeDeformation(0F))
            .texOffs(226,43).addBox(-12.45F,-23.12F,-12.4F,2F,23F,2F,new CubeDeformation(0F))
            .texOffs(236,43).addBox(10.45F,-23.175F,-12.35F,2F,23F,2F,new CubeDeformation(0F))
            .texOffs(246,43).addBox(-12.38F,-23.23F,10.4F,2F,23F,2F,new CubeDeformation(0F))
            .texOffs(0,86).addBox(10.38F,-23.285F,10.35F,2F,23F,2F,new CubeDeformation(0F))
            .texOffs(10,86).addBox(-7.5F,-14F,-13.15F,15F,4F,1F,new CubeDeformation(0F))
            .texOffs(44,86).addBox(-9.5F,-13.45F,-12.85F,2F,3F,1F,new CubeDeformation(0F))
            .texOffs(52,86).addBox(7.55F,-13.45F,-12.78F,2F,3F,1F,new CubeDeformation(0F))
            .texOffs(60,86).addBox(-12.15F,-4.1F,-12.55F,24F,3F,1F,new CubeDeformation(0F))
            .texOffs(164,86).addBox(-11.85F,-4.1F,11.55F,24F,3F,1F,new CubeDeformation(0F))
            .texOffs(52,113).addBox(-12.55F,-4.18F,-11.75F,1F,3F,24F,new CubeDeformation(0F))
            .texOffs(156,113).addBox(11.55F,-4.18F,-11.57F,1F,3F,24F,new CubeDeformation(0F))
            .texOffs(52,142).addBox(-14.5F,-17.2F,2F,3F,14F,4F,new CubeDeformation(0F))
            .texOffs(68,142).addBox(-14.8F,-18.5F,1.7F,4F,2F,5F,new CubeDeformation(0F))
            .texOffs(118,142).addBox(11.5F,-17.2F,2F,3F,14F,4F,new CubeDeformation(0F))
            .texOffs(134,142).addBox(11.2F,-18.5F,1.7F,4F,2F,5F,new CubeDeformation(0F)),PartPose.offset(0F,48F,0F));
        PartDefinition lid=root.addOrReplaceChild("lid",CubeListBuilder.create()
            .texOffs(128,43).addBox(-12F,-5F,-24F,24F,5F,24F,new CubeDeformation(0F))
            .texOffs(112,86).addBox(-12.07F,-5.25F,-24.48F,24F,3F,1F,new CubeDeformation(0F))
            .texOffs(0,113).addBox(-11.77F,-5.25F,-0.38F,24F,3F,1F,new CubeDeformation(0F))
            .texOffs(104,113).addBox(-12.47F,-5.33F,-23.68F,1F,3F,24F,new CubeDeformation(0F))
            .texOffs(0,142).addBox(11.63F,-5.33F,-23.58F,1F,3F,24F,new CubeDeformation(0F))
            .texOffs(98,142).addBox(-14.7F,-3.25F,-10.2F,4F,3F,5F,new CubeDeformation(0F))
            .texOffs(164,142).addBox(11.3F,-3.25F,-10.2F,4F,3F,5F,new CubeDeformation(0F))
            .texOffs(184,142).addBox(-8F,-6.9F,-20F,16F,2F,16F,new CubeDeformation(0F))
            .texOffs(0,171).addBox(-4.5F,-7.65F,-16.5F,9F,1F,9F,new CubeDeformation(0F)),PartPose.offset(0F,25F,12F));
        PartDefinition ram_0=base.addOrReplaceChild("ram_0",CubeListBuilder.create()
            .texOffs(88,142).addBox(-1F,-16F,-1F,2F,16F,2F,new CubeDeformation(0F)),PartPose.offset(-13F,-8F,4F));
        PartDefinition ram_1=base.addOrReplaceChild("ram_1",CubeListBuilder.create()
            .texOffs(154,142).addBox(-1F,-16F,-1F,2F,16F,2F,new CubeDeformation(0F)),PartPose.offset(13F,-8F,4F));
        PartDefinition lock=lid.addOrReplaceChild("lock",CubeListBuilder.create()
            .texOffs(38,171).addBox(-6F,-1.8F,-1F,12F,2F,2F,new CubeDeformation(0F))
            .texOffs(68,171).addBox(-1F,-1.95F,-6F,2F,2F,12F,new CubeDeformation(0F)),PartPose.offset(0F,-7.4F,-12F));
        PartDefinition indicator=base.addOrReplaceChild("indicator",CubeListBuilder.create()
            .texOffs(98,171).addBox(8F,-18F,-12.7F,2F,2F,1F,new CubeDeformation(0F)),PartPose.offset(0F,0F,0F));
        return LayerDefinition.create(mesh,256,256);
    }
    public void setAnimation(float open,double time){
        float unlock=Math.min(1F,open*4F);
        float lift=Math.max(0F,(open-.20F)/.80F);
        float eased=1F-(float)Math.pow(1F-lift,3);
        float strength=Math.max(0F,(open-.25F)/.75F);
        lid.y=25F-11.5F*lift;
        ram_0.yScale=1F+.72F*lift;
        ram_1.yScale=1F+.72F*lift;
        lock.yRot=unlock*1.57F;
    }
    public void render(PoseStack pose,MultiBufferSource buffers,ResourceLocation texture,int light,int overlay){
        pose.pushPose(); pose.scale(.5F,.5F,.5F);
        VertexConsumer solid=buffers.getBuffer(RenderType.entityCutoutNoCull(texture));
        indicator.visible=false;
        try {base.render(pose,solid,light,overlay);lid.render(pose,solid,light,overlay);}
        finally {indicator.visible=true;}
        pose.pushPose();base.translateAndRotate(pose);
        indicator.render(pose,buffers.getBuffer(RenderType.entityCutoutNoCull(texture)),LightTexture.FULL_BRIGHT,overlay);pose.popPose();
        pose.popPose();
    }
}
