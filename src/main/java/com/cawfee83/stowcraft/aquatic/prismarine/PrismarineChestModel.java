package com.cawfee83.stowcraft.aquatic.prismarine;
import com.cawfee83.stowcraft.Stowcraft;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.geom.*;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.resources.ResourceLocation;
public final class PrismarineChestModel {
    public static final ModelLayerLocation LAYER_LOCATION=new ModelLayerLocation(new ResourceLocation(Stowcraft.MODID,"prismarine_chest"),"main");
    private final ModelPart base,lid;
    public PrismarineChestModel(ModelPart root){base=root.getChild("base");lid=root.getChild("lid");}
    public static LayerDefinition createBodyLayer(){
        MeshDefinition mesh=new MeshDefinition();PartDefinition root=mesh.getRoot();
        root.addOrReplaceChild("base",CubeListBuilder.create().texOffs(0, 0).addBox(-7.6F, -1.045F, -7.4F, 15.0F, 1F, 15.0F,new CubeDeformation(0F))
                .texOffs(62, 0).addBox(-7.05F, -1.86F, -6.95F, 14.0F, 1.0F, 14.0F,new CubeDeformation(0F))
                .texOffs(120, 0).addBox(-5.8F, -3.6F, -6.2F, 12.0F, 2.0F, 12.0F,new CubeDeformation(0F))
                .texOffs(170, 0).addBox(-6.5F, -9.8F, -6.7F, 13.0F, 7F, 2.0F,new CubeDeformation(0F))
                .texOffs(202, 0).addBox(-6.52F, -9.83F, 4.7F, 13.0F, 7.0F, 2.0F,new CubeDeformation(0F))
                .texOffs(0, 18).addBox(4.7F, -9.85F, -4.8F, 2.0F, 7.0F, 10.0F,new CubeDeformation(0F))
                .texOffs(26, 18).addBox(-6.7F, -9.87F, -4.78F, 2.0F, 7F, 10.0F,new CubeDeformation(0F))
                .texOffs(52, 18).addBox(-4.35F, -4.3F, -4.65F, 9.0F, 1.0F, 9.0F,new CubeDeformation(0F))
                .texOffs(90, 18).addBox(5.35F, -9.65F, -7.35F, 2.0F, 8.0F, 2.0F,new CubeDeformation(0F))
                .texOffs(100, 18).addBox(4.58F, -3.08F, -7.58F, 3.0F, 2.0F, 3.0F,new CubeDeformation(0F))
                .texOffs(114, 18).addBox(5.341F, -9.55F, -7.341F, 2.0F, 1.0F, 2.0F,new CubeDeformation(0F))
                .texOffs(124, 18).addBox(-7.35F, -9.667F, -7.35F, 2.0F, 8.0F, 2.0F,new CubeDeformation(0F))
                .texOffs(134, 18).addBox(-7.85F, -3.091F, -7.58F, 3.0F, 2.0F, 3.0F,new CubeDeformation(0F))
                .texOffs(148, 18).addBox(-7.359F, -9.569F, -7.341F, 2.0F, 1.0F, 2.0F,new CubeDeformation(0F))
                .texOffs(158, 18).addBox(5.35F, -9.684F, 5.35F, 2.0F, 8F, 2.0F,new CubeDeformation(0F))
                .texOffs(168, 18).addBox(4.58F, -3.102F, 4.85F, 3.0F, 2F, 3.0F,new CubeDeformation(0F))
                .texOffs(182, 18).addBox(5.341F, -9.588F, 5.359F, 2.0F, 1.0F, 2.0F,new CubeDeformation(0F))
                .texOffs(192, 18).addBox(-7.35F, -9.701F, 5.35F, 2.0F, 8.0F, 2.0F,new CubeDeformation(0F))
                .texOffs(202, 18).addBox(-7.85F, -3.113F, 4.85F, 3.0F, 2.0F, 3.0F,new CubeDeformation(0F))
                .texOffs(216, 18).addBox(-7.359F, -9.607F, 5.359F, 2.0F, 1.0F, 2.0F,new CubeDeformation(0F))
                .texOffs(226, 18).addBox(-4.5F, -7.1F, -7.72F, 9.0F, 3.0F, 1.0F,new CubeDeformation(0F))
                .texOffs(0, 37).addBox(-4.509F, -8.03F, -7.53F, 9.0F, 1F, 1.0F,new CubeDeformation(0F))
                .texOffs(22, 37).addBox(-4.509F, -4.24F, -7.49F, 9.0F, 1.0F, 1.0F,new CubeDeformation(0F))
                .texOffs(44, 37).addBox(6.2F, -7.9F, -4.1F, 1.0F, 4.0F, 8.0F,new CubeDeformation(0F))
                .texOffs(64, 37).addBox(6.24F, -8.7F, -4.4F, 1.0F, 1F, 9.0F,new CubeDeformation(0F))
                .texOffs(86, 37).addBox(6.22F, -4.04F, -4.36F, 1.0F, 1.0F, 9.0F,new CubeDeformation(0F))
                .texOffs(108, 37).addBox(-7.2F, -7.9F, -4.1F, 1.0F, 4.0F, 8.0F,new CubeDeformation(0F))
                .texOffs(128, 37).addBox(-7.16F, -8.7F, -4.4F, 1.0F, 1F, 9.0F,new CubeDeformation(0F))
                .texOffs(150, 37).addBox(-7.18F, -4.04F, -4.36F, 1.0F, 1.0F, 9.0F,new CubeDeformation(0F))
                .texOffs(172, 37).addBox(-4.65F, -7.9F, 6.24F, 9.0F, 4.0F, 1.0F,new CubeDeformation(0F))
                .texOffs(194, 37).addBox(-4.6F, -8.73F, 6.26F, 9.0F, 1.0F, 1.0F,new CubeDeformation(0F)),PartPose.offset(0.0F, 24.0F, 0.0F));
        root.addOrReplaceChild("lid",CubeListBuilder.create().texOffs(0, 51).addBox(-7.2F, -1.05F, -13.5F, 14.0F, 1.0F, 14.0F,new CubeDeformation(0F))
                .texOffs(58, 51).addBox(-7.6F, -2.87F, -14.1F, 15.0F, 2.0F, 15.0F,new CubeDeformation(0F))
                .texOffs(120, 51).addBox(-6.15F, -3.64F, -12.55F, 12.0F, 1.0F, 12.0F,new CubeDeformation(0F))
                .texOffs(170, 51).addBox(-7.48F, -2.12F, -14.4F, 15.0F, 1.0F, 1.0F,new CubeDeformation(0F))
                .texOffs(204, 51).addBox(-7.51F, -2.15F, -0.05F, 15.0F, 1.0F, 1.0F,new CubeDeformation(0F))
                .texOffs(0, 70).addBox(6.66F, -2.17F, -13.25F, 1.0F, 1.0F, 13.0F,new CubeDeformation(0F))
                .texOffs(30, 70).addBox(-7.66F, -2.19F, -13.21F, 1.0F, 1.0F, 13.0F,new CubeDeformation(0F))
                .texOffs(60, 70).addBox(4.8F, -4.52F, -13.5F, 2.0F, 2.0F, 2.0F,new CubeDeformation(0F))
                .texOffs(70, 70).addBox(-6.8F, -4.538F, -13.5F, 2.0F, 2.0F, 2.0F,new CubeDeformation(0F))
                .texOffs(80, 70).addBox(4.8F, -4.556F, -1.9F, 2.0F, 2.0F, 2.0F,new CubeDeformation(0F))
                .texOffs(90, 70).addBox(-6.8F, -4.574F, -1.9F, 2.0F, 2.0F, 2.0F,new CubeDeformation(0F))
                .texOffs(100, 70).addBox(-4.6F, -4.52F, -8.2F, 9.0F, 1.0F, 3.0F,new CubeDeformation(0F))
                .texOffs(126, 70).addBox(-1.5F, -4.54F, -11.1F, 3.0F, 1.0F, 9.0F,new CubeDeformation(0F))
                .texOffs(152, 70).addBox(-2.5F, -5.3F, -9.2F, 5.0F, 1.0F, 5.0F,new CubeDeformation(0F))
                .texOffs(174, 70).addBox(-1.5F, -5.77F, -8.2F, 3.0F, 1.0F, 3.0F,new CubeDeformation(0F)),PartPose.offset(0.0F, 14.02F, 6.7F));
        return LayerDefinition.create(mesh,256,128);
    }
    public void setOpenness(float t){lid.xRot=-(1F-(float)Math.pow(1F-t,3))*(float)Math.toRadians(85);}
    public void render(PoseStack pose,VertexConsumer v,int light,int overlay){base.render(pose,v,light,overlay);lid.render(pose,v,light,overlay);}
}
