package com.cawfee83.stowcraft.aquatic.prismarine;
import com.cawfee83.stowcraft.Stowcraft;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.geom.*;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.resources.ResourceLocation;
public final class TidalChestModel {
    public static final ModelLayerLocation LAYER_LOCATION=new ModelLayerLocation(new ResourceLocation(Stowcraft.MODID,"tidal_chest"),"main");
    private final ModelPart base,lid,baseGlow,lidGlow,orb;
    public TidalChestModel(ModelPart root){base=root.getChild("base");lid=root.getChild("lid");baseGlow=root.getChild("base_glow");lidGlow=root.getChild("lid_glow");orb=root.getChild("orb");}
    public static LayerDefinition createBodyLayer(){
        MeshDefinition mesh=new MeshDefinition();PartDefinition root=mesh.getRoot();
        root.addOrReplaceChild("base",CubeListBuilder.create().texOffs(0, 0).addBox(-7.5F, -1.05F, -7.5F, 15.0F, 1.0F, 15.0F,new CubeDeformation(0F))
                .texOffs(62, 0).addBox(-6.85F, -1.82F, -7.15F, 14.0F, 1.0F, 14.0F,new CubeDeformation(0F))
                .texOffs(120, 0).addBox(-6.7F, -3.62F, -6.3F, 13.0F, 2.0F, 13.0F,new CubeDeformation(0F))
                .texOffs(174, 0).addBox(-6.55F, -8.2F, -6.65F, 13.0F, 5F, 2.0F,new CubeDeformation(0F))
                .texOffs(206, 0).addBox(-6.58F, -8.22F, 4.65F, 13.0F, 5.0F, 2.0F,new CubeDeformation(0F))
                .texOffs(0, 18).addBox(4.65F, -8.24F, -4.7F, 2.0F, 5.0F, 10.0F,new CubeDeformation(0F))
                .texOffs(26, 18).addBox(-6.65F, -8.26F, -4.68F, 2.0F, 5.0F, 10.0F,new CubeDeformation(0F))
                .texOffs(52, 18).addBox(-4.52F, -4.48F, -4.48F, 9.0F, 1F, 9.0F,new CubeDeformation(0F))
                .texOffs(90, 18).addBox(4.4F, -7.6F, -7.4F, 3.0F, 6.0F, 3.0F,new CubeDeformation(0F))
                .texOffs(104, 18).addBox(4.38F, -8.34F, -7.38F, 3.0F, 1.0F, 3.0F,new CubeDeformation(0F))
                .texOffs(118, 18).addBox(4.43F, -2.629F, -7.43F, 3.0F, 1.0F, 3.0F,new CubeDeformation(0F))
                .texOffs(132, 18).addBox(-7.4F, -7.619F, -7.4F, 3.0F, 6.0F, 3.0F,new CubeDeformation(0F))
                .texOffs(146, 18).addBox(-7.42F, -8.359F, -7.38F, 3.0F, 1.0F, 3.0F,new CubeDeformation(0F))
                .texOffs(160, 18).addBox(-7.37F, -2.643F, -7.43F, 3.0F, 1F, 3.0F,new CubeDeformation(0F))
                .texOffs(174, 18).addBox(4.4F, -7.638F, 4.4F, 3.0F, 6.0F, 3.0F,new CubeDeformation(0F))
                .texOffs(188, 18).addBox(4.38F, -8.378F, 4.42F, 3.0F, 1.0F, 3.0F,new CubeDeformation(0F))
                .texOffs(202, 18).addBox(4.43F, -2.666F, 4.37F, 3.0F, 1.0F, 3.0F,new CubeDeformation(0F))
                .texOffs(216, 18).addBox(-7.4F, -7.657F, 4.4F, 3.0F, 6.0F, 3.0F,new CubeDeformation(0F))
                .texOffs(230, 18).addBox(-7.42F, -8.397F, 4.42F, 3.0F, 1.0F, 3.0F,new CubeDeformation(0F))
                .texOffs(244, 18).addBox(-7.37F, -2.689F, 4.37F, 3.0F, 1.0F, 3.0F,new CubeDeformation(0F))
                .texOffs(0, 35).addBox(6.23F, -7.25F, -3.85F, 1.0F, 4.0F, 8.0F,new CubeDeformation(0F))
                .texOffs(20, 35).addBox(6.26F, -8.01F, -3.95F, 1.0F, 1.0F, 8.0F,new CubeDeformation(0F))
                .texOffs(40, 35).addBox(6.25F, -3.58F, -3.95F, 1.0F, 1.0F, 8.0F,new CubeDeformation(0F))
                .texOffs(68, 35).addBox(-7.23F, -7.25F, -3.85F, 1.0F, 4.0F, 8.0F,new CubeDeformation(0F))
                .texOffs(88, 35).addBox(-7.2F, -8.01F, -3.95F, 1.0F, 1.0F, 8.0F,new CubeDeformation(0F))
                .texOffs(108, 35).addBox(-7.21F, -3.58F, -3.95F, 1.0F, 1.0F, 8.0F,new CubeDeformation(0F))
                .texOffs(136, 35).addBox(-4.05F, -7.28F, 6.24F, 8.0F, 4.0F, 1.0F,new CubeDeformation(0F))
                .texOffs(156, 35).addBox(-4.059F, -8.04F, 6.28F, 8.0F, 1F, 1.0F,new CubeDeformation(0F))
                .texOffs(176, 35).addBox(-4.5F, -7.1F, -7.72F, 9.0F, 3.0F, 1.0F,new CubeDeformation(0F))
                .texOffs(198, 35).addBox(-4.509F, -8.04F, -7.55F, 9.0F, 1F, 1.0F,new CubeDeformation(0F))
                .texOffs(220, 35).addBox(-4.509F, -4.25F, -7.52F, 9.0F, 1.0F, 1.0F,new CubeDeformation(0F))
                .texOffs(0, 49).addBox(-2.25F, -5.25F, -2.75F, 5.0F, 1.0F, 5.0F,new CubeDeformation(0F))
                .texOffs(22, 49).addBox(-2.1F, -6.06F, -1.9F, 4.0F, 1.0F, 4.0F,new CubeDeformation(0F)),PartPose.offset(0.0F, 24.0F, 0.0F));
        root.addOrReplaceChild("lid",CubeListBuilder.create().texOffs(54, 49).addBox(-7.7F, -1.14F, -14.0F, 15.0F, 1.0F, 15.0F,new CubeDeformation(0F))
                .texOffs(116, 49).addBox(-7.6F, -2.98F, -14.1F, 15.0F, 2.0F, 15.0F,new CubeDeformation(0F))
                .texOffs(178, 49).addBox(-6.55F, -3.71F, -13.15F, 13.0F, 1.0F, 13.0F,new CubeDeformation(0F))
                .texOffs(0, 68).addBox(-5.6F, -5.52F, -12.1F, 11.0F, 2.0F, 11.0F,new CubeDeformation(0F))
                .texOffs(46, 68).addBox(-4.6F, -6.34F, -11.1F, 9.0F, 1.0F, 9.0F,new CubeDeformation(0F))
                .texOffs(84, 68).addBox(4.9F, -5.49F, -13.6F, 2.0F, 2.0F, 2.0F,new CubeDeformation(0F))
                .texOffs(94, 68).addBox(-6.9F, -5.507F, -13.6F, 2.0F, 2.0F, 2.0F,new CubeDeformation(0F))
                .texOffs(104, 68).addBox(4.9F, -5.524F, -1.8F, 2.0F, 2.0F, 2.0F,new CubeDeformation(0F))
                .texOffs(114, 68).addBox(-6.9F, -5.541F, -1.8F, 2.0F, 2.0F, 2.0F,new CubeDeformation(0F))
                .texOffs(124, 68).addBox(0.9F, -7.04F, -9.1F, 3.0F, 1.0F, 2.0F,new CubeDeformation(0F))
                .texOffs(136, 68).addBox(-1.9F, -7.07F, -7.8F, 3.0F, 1.0F, 2.0F,new CubeDeformation(0F))
                .texOffs(148, 68).addBox(-3.65F, -7.1F, -6.5F, 2.0F, 1.0F, 2.0F,new CubeDeformation(0F)),PartPose.offset(0.0F, 15.52F, 6.7F));
        root.addOrReplaceChild("base_glow",CubeListBuilder.create().texOffs(60, 35).addBox(6.75F, -6.18F, -0.95F, 1.0F, 2.0F, 2.0F,new CubeDeformation(0F))
                .texOffs(128, 35).addBox(-7.75F, -6.18F, -0.95F, 1.0F, 2.0F, 2.0F,new CubeDeformation(0F))
                .texOffs(40, 49).addBox(-1.6F, -6.8F, -1.4F, 3.0F, 1.0F, 3.0F,new CubeDeformation(0F)),PartPose.offset(0.0F, 24.0F, 0.0F));
        root.addOrReplaceChild("lid_glow",CubeListBuilder.create().texOffs(158, 68).addBox(-1.6F, -7.32F, -8.1F, 3.0F, 1.0F, 3.0F,new CubeDeformation(0F))
                .texOffs(172, 68).addBox(-2.6F, -1.04F, -9.1F, 5.0F, 1.0F, 5.0F,new CubeDeformation(0F)),PartPose.offset(0.0F, 15.52F, 6.7F));
        root.addOrReplaceChild("orb",CubeListBuilder.create().texOffs(194, 68).addBox(-1.5F, -2.5F, -1.5F, 3.0F, 5.0F, 3.0F,new CubeDeformation(0F))
                .texOffs(208, 68).addBox(-2.5F, -1.5F, -1.491F, 5.0F, 3.0F, 3.0F,new CubeDeformation(0F))
                .texOffs(226, 68).addBox(-1.509F, -1.509F, -2.5F, 3.0F, 3.0F, 5.0F,new CubeDeformation(0F))
                .texOffs(0, 83).addBox(-2.0F, -1.0F, -2.0F, 4.0F, 2.0F, 4.0F,new CubeDeformation(0F))
                .texOffs(18, 83).addBox(-0.5F, -2.518F, -0.5F, 1.0F, 1.0F, 1.0F,new CubeDeformation(0F)),PartPose.offset(0.0F, 0.0F, 0.0F));
        return LayerDefinition.create(mesh,256,128);
    }
    public void setOpenness(float t){lid.xRot=-(1F-(float)Math.pow(1F-t,3))*(float)Math.toRadians(85);lidGlow.xRot=lid.xRot;}
    public void render(PoseStack pose,VertexConsumer v,int light,int overlay){
        base.render(pose,v,light,overlay);lid.render(pose,v,light,overlay);
        baseGlow.render(pose,v,LightTexture.FULL_BRIGHT,overlay);lidGlow.render(pose,v,LightTexture.FULL_BRIGHT,overlay);
    }
    public void renderOrb(PoseStack pose,VertexConsumer v,int overlay){orb.render(pose,v,LightTexture.FULL_BRIGHT,overlay);}
}
