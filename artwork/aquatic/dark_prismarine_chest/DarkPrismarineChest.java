package com.cawfee83.stowcraft.aquatic.prismarine;
import com.cawfee83.stowcraft.Stowcraft;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.geom.*;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.resources.ResourceLocation;
public final class DarkPrismarineChestModel {
    public static final ModelLayerLocation LAYER_LOCATION=new ModelLayerLocation(new ResourceLocation(Stowcraft.MODID,"dark_prismarine_chest"),"main");
    private final ModelPart base,lid;
    public DarkPrismarineChestModel(ModelPart root){base=root.getChild("base");lid=root.getChild("lid");}
    public static LayerDefinition createBodyLayer(){
        MeshDefinition mesh=new MeshDefinition();PartDefinition root=mesh.getRoot();
        root.addOrReplaceChild("base",CubeListBuilder.create().texOffs(0, 0).addBox(-7.5F, -2.045F, -7.5F, 15.0F, 2.0F, 15.0F,new CubeDeformation(0F))
                .texOffs(62, 0).addBox(-6.9F, -2.8F, -7.1F, 14.0F, 1F, 14.0F,new CubeDeformation(0F))
                .texOffs(120, 0).addBox(-6.65F, -3.65F, -6.35F, 13.0F, 1.0F, 13.0F,new CubeDeformation(0F))
                .texOffs(174, 0).addBox(-6.5F, -9.3F, -6.6F, 13.0F, 6F, 2.0F,new CubeDeformation(0F))
                .texOffs(206, 0).addBox(-6.52F, -9.32F, 4.6F, 13.0F, 6.0F, 2.0F,new CubeDeformation(0F))
                .texOffs(0, 19).addBox(4.6F, -9.34F, -4.8F, 2.0F, 6.0F, 10.0F,new CubeDeformation(0F))
                .texOffs(26, 19).addBox(-6.6F, -9.36F, -4.78F, 2.0F, 6.0F, 10.0F,new CubeDeformation(0F))
                .texOffs(52, 19).addBox(-4.55F, -4.59F, -4.45F, 9.0F, 1.0F, 9.0F,new CubeDeformation(0F))
                .texOffs(90, 19).addBox(4.45F, -8.6F, -7.45F, 3.0F, 6.0F, 3.0F,new CubeDeformation(0F))
                .texOffs(104, 19).addBox(4.41F, -9.4F, -7.41F, 3.0F, 1.0F, 3.0F,new CubeDeformation(0F))
                .texOffs(118, 19).addBox(4.97F, -7.309F, -6.97F, 2.0F, 4.0F, 2.0F,new CubeDeformation(0F))
                .texOffs(128, 19).addBox(-7.45F, -8.615F, -7.441F, 3.0F, 6.0F, 3.0F,new CubeDeformation(0F))
                .texOffs(142, 19).addBox(-7.49F, -9.417F, -7.41F, 3.0F, 1.0F, 3.0F,new CubeDeformation(0F))
                .texOffs(156, 19).addBox(-6.93F, -7.321F, -6.97F, 2.0F, 4F, 2.0F,new CubeDeformation(0F))
                .texOffs(166, 19).addBox(4.441F, -8.63F, 4.45F, 3.0F, 6F, 3.0F,new CubeDeformation(0F))
                .texOffs(180, 19).addBox(4.41F, -9.434F, 4.49F, 3.0F, 1.0F, 3.0F,new CubeDeformation(0F))
                .texOffs(194, 19).addBox(4.97F, -7.342F, 4.93F, 2.0F, 4F, 2.0F,new CubeDeformation(0F))
                .texOffs(204, 19).addBox(-7.45F, -8.645F, 4.45F, 3.0F, 6.0F, 3.0F,new CubeDeformation(0F))
                .texOffs(218, 19).addBox(-7.49F, -9.451F, 4.49F, 3.0F, 1.0F, 3.0F,new CubeDeformation(0F))
                .texOffs(232, 19).addBox(-6.93F, -7.363F, 4.93F, 2.0F, 4.0F, 2.0F,new CubeDeformation(0F))
                .texOffs(0, 37).addBox(6.15F, -7.659F, -3.9F, 1.0F, 4.0F, 8.0F,new CubeDeformation(0F))
                .texOffs(20, 37).addBox(6.18F, -8.54F, -4.05F, 1.0F, 1F, 8.0F,new CubeDeformation(0F))
                .texOffs(40, 37).addBox(6.17F, -3.85F, -4.05F, 1.0F, 1.0F, 8.0F,new CubeDeformation(0F))
                .texOffs(60, 37).addBox(6.75F, -6.65F, -0.95F, 1.0F, 2.0F, 2.0F,new CubeDeformation(0F))
                .texOffs(68, 37).addBox(-7.15F, -7.659F, -3.9F, 1.0F, 4.0F, 8.0F,new CubeDeformation(0F))
                .texOffs(88, 37).addBox(-7.12F, -8.54F, -4.05F, 1.0F, 1F, 8.0F,new CubeDeformation(0F))
                .texOffs(108, 37).addBox(-7.13F, -3.85F, -4.05F, 1.0F, 1.0F, 8.0F,new CubeDeformation(0F))
                .texOffs(128, 37).addBox(-7.75F, -6.65F, -0.95F, 1.0F, 2.0F, 2.0F,new CubeDeformation(0F))
                .texOffs(136, 37).addBox(-4.05F, -7.659F, 6.2F, 8.0F, 4.0F, 1.0F,new CubeDeformation(0F))
                .texOffs(156, 37).addBox(-4.0F, -8.54F, 6.23F, 8.0F, 1F, 1.0F,new CubeDeformation(0F))
                .texOffs(176, 37).addBox(-4.5F, -7.1F, -7.72F, 9.0F, 3.0F, 1.0F,new CubeDeformation(0F))
                .texOffs(198, 37).addBox(-4.509F, -8.02F, -7.55F, 9.0F, 1.0F, 1.0F,new CubeDeformation(0F))
                .texOffs(220, 37).addBox(-4.509F, -4.23F, -7.52F, 9.0F, 1F, 1.0F,new CubeDeformation(0F)),PartPose.offset(0.0F, 24.0F, 0.0F));
        root.addOrReplaceChild("lid",CubeListBuilder.create().texOffs(0, 51).addBox(-7.75F, -1.0F, -13.95F, 15.0F, 1.0F, 15.0F,new CubeDeformation(0F))
                .texOffs(62, 51).addBox(-7.6F, -2.8F, -14.1F, 15.0F, 2.0F, 15.0F,new CubeDeformation(0F))
                .texOffs(124, 51).addBox(-6.6F, -3.55F, -13.1F, 13.0F, 1.0F, 13.0F,new CubeDeformation(0F))
                .texOffs(178, 51).addBox(-5.1F, -4.36F, -11.6F, 10.0F, 1.0F, 10.0F,new CubeDeformation(0F))
                .texOffs(220, 51).addBox(-3.6F, -5.14F, -10.1F, 7.0F, 1.0F, 7.0F,new CubeDeformation(0F))
                .texOffs(0, 70).addBox(-6.9F, -2.39F, -14.42F, 14.0F, 1.0F, 1.0F,new CubeDeformation(0F))
                .texOffs(32, 70).addBox(-6.92F, -2.41F, 0.02F, 14.0F, 1.0F, 1.0F,new CubeDeformation(0F))
                .texOffs(64, 70).addBox(6.72F, -2.43F, -13.28F, 1.0F, 1.0F, 13.0F,new CubeDeformation(0F))
                .texOffs(94, 70).addBox(-7.72F, -2.45F, -13.26F, 1.0F, 1.0F, 13.0F,new CubeDeformation(0F))
                .texOffs(124, 70).addBox(4.65F, -4.34F, -13.35F, 2.0F, 2.0F, 2.0F,new CubeDeformation(0F))
                .texOffs(134, 70).addBox(-6.65F, -4.361F, -13.35F, 2.0F, 2.0F, 2.0F,new CubeDeformation(0F))
                .texOffs(144, 70).addBox(4.65F, -4.382F, -2.05F, 2.0F, 2.0F, 2.0F,new CubeDeformation(0F))
                .texOffs(154, 70).addBox(-6.65F, -4.403F, -2.05F, 2.0F, 2.0F, 2.0F,new CubeDeformation(0F))
                .texOffs(164, 70).addBox(-2.95F, -5.84F, -7.65F, 6.0F, 1.0F, 2.0F,new CubeDeformation(0F))
                .texOffs(182, 70).addBox(-1.05F, -5.86F, -9.75F, 2.0F, 1.0F, 6.0F,new CubeDeformation(0F))
                .texOffs(200, 70).addBox(-1.059F, -5.95F, -7.641F, 2.0F, 1.0F, 2.0F,new CubeDeformation(0F)),PartPose.offset(0.0F, 14.02F, 6.7F));
        return LayerDefinition.create(mesh,256,128);
    }
    public void setOpenness(float t){lid.xRot=-(1F-(float)Math.pow(1F-t,3))*(float)Math.toRadians(85);}
    public void render(PoseStack pose,VertexConsumer v,int light,int overlay){base.render(pose,v,light,overlay);lid.render(pose,v,light,overlay);}
}
