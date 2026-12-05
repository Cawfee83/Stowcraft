package com.cawfee83.stowcraft.husbandry.villager;
import com.cawfee83.stowcraft.Stowcraft;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.geom.*;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.resources.ResourceLocation;
public final class VillagerChestModel {
    public static final ModelLayerLocation LAYER_LOCATION=new ModelLayerLocation(new ResourceLocation(Stowcraft.MODID,"villager_chest"),"main");
    private final ModelPart base,lid;
    private final ModelPart nose;
    public VillagerChestModel(ModelPart root){
        base=root.getChild("base");
        lid=root.getChild("lid"); nose = lid.getChild("nose");
    }
    public static LayerDefinition createBodyLayer(){
        MeshDefinition mesh=new MeshDefinition(); PartDefinition root=mesh.getRoot();
        PartDefinition base=root.addOrReplaceChild("base",CubeListBuilder.create()
            .texOffs(0,0).addBox(-12F,-6F,-12F,24F,2F,24F,new CubeDeformation(0F))
            .texOffs(98,0).addBox(-12F,-17F,-12F,24F,11F,2F,new CubeDeformation(0F))
            .texOffs(152,0).addBox(-12F,-17F,10F,24F,11F,2F,new CubeDeformation(0F))
            .texOffs(206,0).addBox(-12F,-17F,-10F,2F,11F,20F,new CubeDeformation(0F))
            .texOffs(0,33).addBox(10F,-17F,-10F,2F,11F,20F,new CubeDeformation(0F))
            .texOffs(46,33).addBox(-9.93F,-6.93F,-9.94F,20F,1F,20F,new CubeDeformation(0F))
            .texOffs(226,33).addBox(-7F,-11F,-12.48F,14F,4F,1F,new CubeDeformation(0F))
            .texOffs(0,68).addBox(-8F,-5F,-2F,4F,4F,5F,new CubeDeformation(0F))
            .texOffs(20,68).addBox(-8.35F,-2.05F,-3.93F,5F,2F,7F,new CubeDeformation(0F))
            .texOffs(46,68).addBox(4F,-5F,-2F,4F,4F,5F,new CubeDeformation(0F))
            .texOffs(66,68).addBox(3.65F,-2.12F,-3.93F,5F,2F,7F,new CubeDeformation(0F))
            .texOffs(178,68).addBox(-11F,-16.4F,-13.1F,7F,4F,5F,new CubeDeformation(0F))
            .texOffs(204,68).addBox(4F,-16.48F,-13.1F,7F,4F,5F,new CubeDeformation(0F))
            .texOffs(230,68).addBox(-4.5F,-16.1F,-14.2F,9F,4F,4F,new CubeDeformation(0F)),PartPose.offset(0F,48F,0F));
        PartDefinition lid=root.addOrReplaceChild("lid",CubeListBuilder.create()
            .texOffs(128,33).addBox(-12F,-9F,-24F,24F,9F,24F,new CubeDeformation(0F))
            .texOffs(0,112).addBox(-8.5F,-21F,-25F,17F,17F,16F,new CubeDeformation(0F))
            ,PartPose.offset(0F,31F,12F));
                lid.addOrReplaceChild("nose", CubeListBuilder.create().texOffs(80, 112).addBox(-2F,0F,-2F,4F,13F,4F,new CubeDeformation(0F)), PartPose.offset(0F, -12.4F, -26F));
        return LayerDefinition.create(mesh,256,256);
    }
    public void setAnimation(float open,double time){
        lid.xRot=-(1F-(float)Math.pow(1F-open,3))*(float)Math.toRadians(82);
        float strength=Math.max(0F,(open-.25F)/.75F);
        nose.zRot=.11F*(float)Math.sin(time*.3D)*strength;

    }
    public void render(PoseStack pose,MultiBufferSource buffers,ResourceLocation texture,int light,int overlay){
        pose.pushPose(); pose.scale(.5F,.5F,.5F);
        VertexConsumer solid=buffers.getBuffer(RenderType.entityCutoutNoCull(texture));

        try {base.render(pose,solid,light,overlay);lid.render(pose,solid,light,overlay);}
        finally {}
        pose.popPose();
    }
}
