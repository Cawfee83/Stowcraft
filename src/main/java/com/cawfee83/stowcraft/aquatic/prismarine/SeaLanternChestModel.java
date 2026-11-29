package com.cawfee83.stowcraft.aquatic.prismarine;
import com.cawfee83.stowcraft.Stowcraft;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.geom.*;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.resources.ResourceLocation;
public final class SeaLanternChestModel {
    public static final ModelLayerLocation LAYER_LOCATION=new ModelLayerLocation(new ResourceLocation(Stowcraft.MODID,"sea_lantern_chest"),"main");
    private final ModelPart base,lid,baseGlow,lidGlow;
    public SeaLanternChestModel(ModelPart root){base=root.getChild("base");lid=root.getChild("lid");baseGlow=root.getChild("base_glow");lidGlow=root.getChild("lid_glow");}
    public static LayerDefinition createBodyLayer(){
        MeshDefinition mesh=new MeshDefinition();PartDefinition root=mesh.getRoot();
        root.addOrReplaceChild("base",CubeListBuilder.create().texOffs(0, 0).addBox(-7.5F, -1.045F, -7.5F, 15.0F, 1F, 15.0F,new CubeDeformation(0F))
                .texOffs(62, 0).addBox(-6.9F, -1.84F, -7.1F, 14.0F, 1.0F, 14.0F,new CubeDeformation(0F))
                .texOffs(120, 0).addBox(-6.65F, -3.65F, -6.35F, 13.0F, 2.0F, 13.0F,new CubeDeformation(0F))
                .texOffs(174, 0).addBox(-6.5F, -9.1F, -6.6F, 13.0F, 6.0F, 2.0F,new CubeDeformation(0F))
                .texOffs(206, 0).addBox(-6.52F, -9.13F, 4.6F, 13.0F, 6F, 2.0F,new CubeDeformation(0F))
                .texOffs(0, 18).addBox(4.6F, -9.15F, -4.8F, 2.0F, 6.0F, 10.0F,new CubeDeformation(0F))
                .texOffs(26, 18).addBox(-6.6F, -9.17F, -4.78F, 2.0F, 6.0F, 10.0F,new CubeDeformation(0F))
                .texOffs(90, 18).addBox(5.42F, -8.659F, -7.42F, 2.0F, 7F, 2.0F,new CubeDeformation(0F))
                .texOffs(100, 18).addBox(5.55F, -9.4F, -7.55F, 2.0F, 1.0F, 2.0F,new CubeDeformation(0F))
                .texOffs(110, 18).addBox(-7.42F, -8.667F, -7.42F, 2.0F, 7.0F, 2.0F,new CubeDeformation(0F))
                .texOffs(120, 18).addBox(-7.55F, -9.419F, -7.55F, 2.0F, 1.0F, 2.0F,new CubeDeformation(0F))
                .texOffs(130, 18).addBox(5.42F, -8.684F, 5.42F, 2.0F, 7F, 2.0F,new CubeDeformation(0F))
                .texOffs(140, 18).addBox(5.55F, -9.438F, 5.55F, 2.0F, 1.0F, 2.0F,new CubeDeformation(0F))
                .texOffs(150, 18).addBox(-7.42F, -8.701F, 5.42F, 2.0F, 7.0F, 2.0F,new CubeDeformation(0F))
                .texOffs(160, 18).addBox(-7.55F, -9.457F, 5.55F, 2.0F, 1.0F, 2.0F,new CubeDeformation(0F))
                .texOffs(170, 18).addBox(6.25F, -8.62F, -4.65F, 1.0F, 6F, 9.0F,new CubeDeformation(0F))
                .texOffs(212, 18).addBox(6.75F, -8.86F, -0.48F, 1.0F, 6.0F, 1.0F,new CubeDeformation(0F))
                .texOffs(218, 18).addBox(-7.25F, -8.62F, -4.65F, 1.0F, 6F, 9.0F,new CubeDeformation(0F))
                .texOffs(20, 36).addBox(-7.75F, -8.86F, -0.48F, 1.0F, 6.0F, 1.0F,new CubeDeformation(0F))
                .texOffs(26, 36).addBox(-4.35F, -8.62F, 6.3F, 9.0F, 6F, 1.0F,new CubeDeformation(0F))
                .texOffs(68, 36).addBox(-0.52F, -8.86F, 6.78F, 1.0F, 6.0F, 1.0F,new CubeDeformation(0F))
                .texOffs(90, 36).addBox(-4.5F, -7.1F, -7.72F, 9.0F, 3.0F, 1.0F,new CubeDeformation(0F))
                .texOffs(112, 36).addBox(-4.509F, -8.03F, -7.55F, 9.0F, 1F, 1.0F,new CubeDeformation(0F))
                .texOffs(134, 36).addBox(-4.509F, -4.23F, -7.52F, 9.0F, 1F, 1.0F,new CubeDeformation(0F)),PartPose.offset(0.0F, 24.0F, 0.0F));
        root.addOrReplaceChild("lid",CubeListBuilder.create().texOffs(156, 36).addBox(-7.75F, -1.17F, -13.95F, 15.0F, 1.0F, 15.0F,new CubeDeformation(0F))
                .texOffs(0, 54).addBox(-7.6F, -3.01F, -14.1F, 15.0F, 2.0F, 15.0F,new CubeDeformation(0F))
                .texOffs(62, 54).addBox(-7.3F, -3.74F, -13.4F, 14.0F, 1.0F, 14.0F,new CubeDeformation(0F))
                .texOffs(170, 54).addBox(4.691F, -5.63F, -13.391F, 2.0F, 2.0F, 2.0F,new CubeDeformation(0F))
                .texOffs(180, 54).addBox(-6.7F, -5.648F, -13.391F, 2.0F, 2.0F, 2.0F,new CubeDeformation(0F))
                .texOffs(190, 54).addBox(4.691F, -5.666F, -2.0F, 2.0F, 2.0F, 2.0F,new CubeDeformation(0F))
                .texOffs(200, 54).addBox(-6.7F, -5.684F, -2.0F, 2.0F, 2.0F, 2.0F,new CubeDeformation(0F))
                .texOffs(210, 54).addBox(-5.7F, -5.34F, -7.18F, 11.0F, 1.0F, 1.0F,new CubeDeformation(0F))
                .texOffs(0, 73).addBox(-0.52F, -5.36F, -12.0F, 1.0F, 1.0F, 11.0F,new CubeDeformation(0F))
                .texOffs(26, 73).addBox(-2.75F, -5.7F, -8.95F, 5.0F, 1.0F, 5.0F,new CubeDeformation(0F)),PartPose.offset(0.0F, 14.52F, 6.7F));
        root.addOrReplaceChild("base_glow",CubeListBuilder.create().texOffs(52, 18).addBox(-4.55F, -4.5F, -4.45F, 9.0F, 1.0F, 9.0F,new CubeDeformation(0F))
                .texOffs(192, 18).addBox(6.5F, -8.12F, -3.95F, 1.0F, 5F, 8.0F,new CubeDeformation(0F))
                .texOffs(0, 36).addBox(-7.5F, -8.12F, -3.95F, 1.0F, 5F, 8.0F,new CubeDeformation(0F))
                .texOffs(48, 36).addBox(-4.05F, -8.12F, 6.55F, 8.0F, 5F, 1.0F,new CubeDeformation(0F))
                .texOffs(74, 36).addBox(4.65F, -8.08F, -7.341F, 2.0F, 5.0F, 1.0F,new CubeDeformation(0F))
                .texOffs(82, 36).addBox(-6.659F, -8.109F, -7.341F, 2.0F, 5.0F, 1.0F,new CubeDeformation(0F)),PartPose.offset(0.0F, 24.0F, 0.0F));
        root.addOrReplaceChild("lid_glow",CubeListBuilder.create().texOffs(120, 54).addBox(-6.25F, -4.57F, -12.45F, 12.0F, 1.0F, 12.0F,new CubeDeformation(0F))
                .texOffs(48, 73).addBox(-1.5F, -6.4F, -8.2F, 3.0F, 1.0F, 3.0F,new CubeDeformation(0F))
                .texOffs(62, 73).addBox(-4.55F, -1.019F, -11.15F, 9.0F, 1.0F, 9.0F,new CubeDeformation(0F)),PartPose.offset(0.0F, 14.52F, 6.7F));
        return LayerDefinition.create(mesh,256,128);
    }
    public void setOpenness(float t){lid.xRot=-(1F-(float)Math.pow(1F-t,3))*(float)Math.toRadians(85);lidGlow.xRot=lid.xRot;}
    public void render(PoseStack pose,VertexConsumer v,int light,int overlay){
        base.render(pose,v,light,overlay);lid.render(pose,v,light,overlay);
        baseGlow.render(pose,v,LightTexture.FULL_BRIGHT,overlay);lidGlow.render(pose,v,LightTexture.FULL_BRIGHT,overlay);
    }
}
