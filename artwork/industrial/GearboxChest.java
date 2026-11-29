package com.cawfee83.stowcraft.industrial.gearbox;
import com.cawfee83.stowcraft.Stowcraft;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.geom.*;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.resources.ResourceLocation;
public final class GearboxChestModel {
    public static final ModelLayerLocation LAYER_LOCATION=new ModelLayerLocation(new ResourceLocation(Stowcraft.MODID,"gearbox_chest"),"main");
    private final ModelPart base,lid,gear_left,gear_right;
    public GearboxChestModel(ModelPart root){
        base=root.getChild("base");
        lid=root.getChild("lid");
        gear_left=base.getChild("gear_left");
        gear_right=base.getChild("gear_right");
    }
    public static LayerDefinition createBodyLayer(){
        MeshDefinition mesh=new MeshDefinition(); PartDefinition root=mesh.getRoot();
        PartDefinition base=root.addOrReplaceChild("base",CubeListBuilder.create()
            .texOffs(0,0).addBox(-12F,-2F,-12F,24F,2F,24F,new CubeDeformation(0F))
            .texOffs(98,0).addBox(-12F,-21F,-12F,24F,19F,2F,new CubeDeformation(0F))
            .texOffs(152,0).addBox(-12F,-21F,10F,24F,19F,2F,new CubeDeformation(0F))
            .texOffs(206,0).addBox(-12F,-21F,-10F,2F,19F,20F,new CubeDeformation(0F))
            .texOffs(0,41).addBox(10F,-21F,-10F,2F,19F,20F,new CubeDeformation(0F))
            .texOffs(46,41).addBox(-9.9F,-2.94F,-9.9F,20F,1F,20F,new CubeDeformation(0F))
            .texOffs(0,82).addBox(-7.5F,-14F,-13.15F,15F,4F,1F,new CubeDeformation(0F))
            .texOffs(34,82).addBox(-9.5F,-13.45F,-12.85F,2F,3F,1F,new CubeDeformation(0F))
            .texOffs(42,82).addBox(7.55F,-13.45F,-12.78F,2F,3F,1F,new CubeDeformation(0F))
            .texOffs(50,82).addBox(-12.15F,-4.1F,-12.55F,24F,3F,1F,new CubeDeformation(0F))
            .texOffs(154,82).addBox(-11.85F,-4.1F,11.55F,24F,3F,1F,new CubeDeformation(0F))
            .texOffs(0,89).addBox(-12.55F,-4.18F,-11.75F,1F,3F,24F,new CubeDeformation(0F))
            .texOffs(104,89).addBox(11.55F,-4.18F,-11.65F,1F,3F,24F,new CubeDeformation(0F)),PartPose.offset(0F,48F,0F));
        PartDefinition lid=root.addOrReplaceChild("lid",CubeListBuilder.create()
            .texOffs(128,41).addBox(-12F,-6F,-24F,24F,6F,24F,new CubeDeformation(0F))
            .texOffs(102,82).addBox(-12.07F,-6.25F,-24.48F,24F,3F,1F,new CubeDeformation(0F))
            .texOffs(206,82).addBox(-11.77F,-6.25F,-0.38F,24F,3F,1F,new CubeDeformation(0F))
            .texOffs(52,89).addBox(-12.47F,-6.33F,-23.68F,1F,3F,24F,new CubeDeformation(0F))
            .texOffs(156,89).addBox(11.63F,-6.33F,-23.58F,1F,3F,24F,new CubeDeformation(0F))
            .texOffs(84,140).addBox(-6F,-8.7F,-17F,12F,3F,10F,new CubeDeformation(0F)),PartPose.offset(0F,27F,12F));
        PartDefinition gear_left=base.addOrReplaceChild("gear_left",CubeListBuilder.create()
            .texOffs(208,89).addBox(-1.5F,-6F,-4F,3F,12F,8F,new CubeDeformation(0F))
            .texOffs(0,118).addBox(-1.39F,-4F,-6F,3F,8F,12F,new CubeDeformation(0F))
            .texOffs(32,118).addBox(-1.28F,4.4F,-1.5F,3F,3F,3F,new CubeDeformation(0F))
            .texOffs(46,118).addBox(-1.225F,-7.4F,-1.5F,3F,3F,3F,new CubeDeformation(0F))
            .texOffs(60,118).addBox(-1.17F,-1.6F,-7.4F,3F,3F,3F,new CubeDeformation(0F))
            .texOffs(74,118).addBox(-1.115F,-1.6F,4.4F,3F,3F,3F,new CubeDeformation(0F))
            .texOffs(88,118).addBox(-1.06F,2.9F,-5.8F,3F,3F,3F,new CubeDeformation(0F))
            .texOffs(102,118).addBox(-1.005F,2.9F,2.8F,3F,3F,3F,new CubeDeformation(0F))
            .texOffs(116,118).addBox(-0.95F,-5.2F,-5.8F,3F,3F,3F,new CubeDeformation(0F))
            .texOffs(130,118).addBox(-0.895F,-5.2F,2.8F,3F,3F,3F,new CubeDeformation(0F))
            .texOffs(144,118).addBox(-1.95F,-2F,-2F,2F,4F,4F,new CubeDeformation(0F)),PartPose.offset(-12.8F,-11F,0F));
        PartDefinition gear_right=base.addOrReplaceChild("gear_right",CubeListBuilder.create()
            .texOffs(158,118).addBox(-1.5F,-6F,-4F,3F,12F,8F,new CubeDeformation(0F))
            .texOffs(182,118).addBox(-1.39F,-4F,-6F,3F,8F,12F,new CubeDeformation(0F))
            .texOffs(214,118).addBox(-1.2F,4.4F,-1.5F,3F,3F,3F,new CubeDeformation(0F))
            .texOffs(228,118).addBox(-1.225F,-7.4F,-1.5F,3F,3F,3F,new CubeDeformation(0F))
            .texOffs(242,118).addBox(-1.17F,-1.6F,-7.4F,3F,3F,3F,new CubeDeformation(0F))
            .texOffs(0,140).addBox(-1.115F,-1.6F,4.4F,3F,3F,3F,new CubeDeformation(0F))
            .texOffs(14,140).addBox(-1.06F,2.9F,-5.8F,3F,3F,3F,new CubeDeformation(0F))
            .texOffs(28,140).addBox(-1.005F,2.9F,2.8F,3F,3F,3F,new CubeDeformation(0F))
            .texOffs(42,140).addBox(-0.95F,-5.2F,-5.8F,3F,3F,3F,new CubeDeformation(0F))
            .texOffs(56,140).addBox(-0.895F,-5.2F,2.8F,3F,3F,3F,new CubeDeformation(0F))
            .texOffs(70,140).addBox(0.1F,-2F,-2F,2F,4F,4F,new CubeDeformation(0F)),PartPose.offset(12.8F,-11F,0F));
        return LayerDefinition.create(mesh,256,256);
    }
    public void setAnimation(float open,double time){
        float unlock=Math.min(1F,open*4F);
        float lift=Math.max(0F,(open-.20F)/.80F);
        float eased=1F-(float)Math.pow(1F-lift,3);
        float strength=Math.max(0F,(open-.25F)/.75F);
        lid.xRot=-eased*(float)Math.toRadians(79);
        gear_left.xRot=-(float)(time*.13D)*strength;
        gear_right.xRot=(float)(time*.13D)*strength;
    }
    public void render(PoseStack pose,MultiBufferSource buffers,ResourceLocation texture,int light,int overlay){
        pose.pushPose(); pose.scale(.5F,.5F,.5F);
        VertexConsumer solid=buffers.getBuffer(RenderType.entityCutoutNoCull(texture));

        try {base.render(pose,solid,light,overlay);lid.render(pose,solid,light,overlay);}
        finally {}
        pose.popPose();
    }
}
