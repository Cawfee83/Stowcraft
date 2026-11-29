package com.cawfee83.stowcraft.hostility.guardian;
import com.cawfee83.stowcraft.Stowcraft;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.geom.*;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.resources.ResourceLocation;
public final class GuardianChestModel {
    public static final ModelLayerLocation LAYER_LOCATION=new ModelLayerLocation(new ResourceLocation(Stowcraft.MODID,"guardian_chest"),"main");
    private final ModelPart base,lid,spike_left,spike_right,pupil,tail;
    public GuardianChestModel(ModelPart root){
        base=root.getChild("base");
        lid=root.getChild("lid");
        spike_left=base.getChild("spike_left");
        spike_right=base.getChild("spike_right");
        pupil=lid.getChild("pupil");
        tail=base.getChild("tail");
    }
    public static LayerDefinition createBodyLayer(){
        MeshDefinition mesh=new MeshDefinition(); PartDefinition root=mesh.getRoot();
        PartDefinition base=root.addOrReplaceChild("base",CubeListBuilder.create()
            .texOffs(0,0).addBox(-12F,-4F,-12F,24F,2F,24F,new CubeDeformation(0F))
            .texOffs(98,0).addBox(-12F,-15F,-12F,24F,11F,2F,new CubeDeformation(0F))
            .texOffs(152,0).addBox(-12F,-15F,10F,24F,11F,2F,new CubeDeformation(0F))
            .texOffs(206,0).addBox(-12F,-15F,-10F,2F,11F,20F,new CubeDeformation(0F))
            .texOffs(0,33).addBox(10F,-15F,-10F,2F,11F,20F,new CubeDeformation(0F))
            .texOffs(46,33).addBox(-9.93F,-4.93F,-9.94F,20F,1F,20F,new CubeDeformation(0F))
            .texOffs(226,33).addBox(-7F,-9F,-12.48F,14F,4F,1F,new CubeDeformation(0F)),PartPose.offset(0F,48F,0F));
        PartDefinition lid=root.addOrReplaceChild("lid",CubeListBuilder.create()
            .texOffs(128,33).addBox(-12F,-11F,-24F,24F,11F,24F,new CubeDeformation(0F))
            .texOffs(108,70).addBox(-8F,-14.7F,-20F,3F,4F,3F,new CubeDeformation(0F))
            .texOffs(122,70).addBox(-7.55F,-16.3F,-19.55F,2F,2F,2F,new CubeDeformation(0F))
            .texOffs(132,70).addBox(5F,-14.7F,-20F,3F,4F,3F,new CubeDeformation(0F))
            .texOffs(146,70).addBox(5.45F,-16.3F,-19.55F,2F,2F,2F,new CubeDeformation(0F))
            .texOffs(156,70).addBox(-8F,-14.7F,-7F,3F,4F,3F,new CubeDeformation(0F))
            .texOffs(170,70).addBox(-7.55F,-16.3F,-6.55F,2F,2F,2F,new CubeDeformation(0F))
            .texOffs(180,70).addBox(5F,-14.7F,-7F,3F,4F,3F,new CubeDeformation(0F))
            .texOffs(194,70).addBox(5.45F,-16.3F,-6.55F,2F,2F,2F,new CubeDeformation(0F))
            .texOffs(204,70).addBox(-5.5F,-9.4F,-24.36F,11F,8F,1F,new CubeDeformation(0F)),PartPose.offset(0F,33F,12F));
        PartDefinition spike_left=base.addOrReplaceChild("spike_left",CubeListBuilder.create()
            .texOffs(0,70).addBox(-4F,0F,-8F,5F,3F,3F,new CubeDeformation(0F))
            .texOffs(18,70).addBox(-4F,-3.5F,-1F,5F,3F,3F,new CubeDeformation(0F))
            .texOffs(36,70).addBox(-4F,-7F,6F,5F,3F,3F,new CubeDeformation(0F)),PartPose.offset(-12F,-10F,0F));
        PartDefinition spike_right=base.addOrReplaceChild("spike_right",CubeListBuilder.create()
            .texOffs(54,70).addBox(-0.8F,0F,-8F,5F,3F,3F,new CubeDeformation(0F))
            .texOffs(72,70).addBox(-0.8F,-3.5F,-1F,5F,3F,3F,new CubeDeformation(0F))
            .texOffs(90,70).addBox(-0.8F,-7F,6F,5F,3F,3F,new CubeDeformation(0F)),PartPose.offset(12F,-10F,0F));
        PartDefinition pupil=lid.addOrReplaceChild("pupil",CubeListBuilder.create()
            .texOffs(230,70).addBox(-2.5F,-4.1F,-0.82F,5F,5F,1F,new CubeDeformation(0F)),PartPose.offset(0F,-4F,-24F));
        PartDefinition tail=base.addOrReplaceChild("tail",CubeListBuilder.create()
            .texOffs(0,81).addBox(-3.5F,-5F,0.7F,7F,6F,6F,new CubeDeformation(0F))
            .texOffs(28,81).addBox(-2.5F,-3.6F,6.1F,5F,4F,5F,new CubeDeformation(0F))
            .texOffs(50,81).addBox(-1.4F,-6.6F,10.7F,3F,10F,5F,new CubeDeformation(0F)),PartPose.offset(0F,-9F,11F));
        return LayerDefinition.create(mesh,256,256);
    }
    public void setAnimation(float open,double time){
        lid.xRot=-(1F-(float)Math.pow(1F-open,3))*(float)Math.toRadians(75);
        float strength=Math.max(0F,(open-.25F)/.75F);
        spike_left.x=-12F+-1.1F*strength*(.6F+.4F*(float)Math.sin(time*.18D));
        spike_right.x=12F+1.1F*strength*(.6F+.4F*(float)Math.sin(time*.18D));
        pupil.x=.9F*(float)Math.sin(time*.15D)*strength;
        tail.yRot=.32F*(float)Math.sin(time*.22D)*strength;
    }
    public void render(PoseStack pose,MultiBufferSource buffers,ResourceLocation texture,int light,int overlay){
        pose.pushPose(); pose.scale(.5F,.5F,.5F);
        VertexConsumer solid=buffers.getBuffer(RenderType.entityCutoutNoCull(texture));

        try {base.render(pose,solid,light,overlay);lid.render(pose,solid,light,overlay);}
        finally {}
        pose.popPose();
    }
}
