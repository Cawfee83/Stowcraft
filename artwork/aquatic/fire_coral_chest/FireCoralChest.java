package com.cawfee83.stowcraft.aquatic.coral;
import com.cawfee83.stowcraft.Stowcraft;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.geom.*;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.resources.ResourceLocation;
public final class FireCoralChestModel {
    public static final ModelLayerLocation LAYER_LOCATION=new ModelLayerLocation(new ResourceLocation(Stowcraft.MODID,"fire_coral_chest"),"main");
    private final ModelPart base,lid;
    public FireCoralChestModel(ModelPart root){base=root.getChild("base");lid=root.getChild("lid");}
    public static LayerDefinition createBodyLayer(){
        MeshDefinition mesh=new MeshDefinition();PartDefinition root=mesh.getRoot();
        root.addOrReplaceChild("base",CubeListBuilder.create().texOffs(0, 0).addBox(-6.5F, -1.045F, -6.5F, 13.0F, 1F, 13.0F,new CubeDeformation(0F))
                .texOffs(54, 0).addBox(-6.05F, -2.82F, -5.95F, 12.0F, 2.0F, 12.0F,new CubeDeformation(0F))
                .texOffs(104, 0).addBox(-6.1F, -7.65F, -6.65F, 12.0F, 5.0F, 2.0F,new CubeDeformation(0F))
                .texOffs(134, 0).addBox(-6.15F, -7.68F, 4.65F, 12.0F, 5.0F, 2.0F,new CubeDeformation(0F))
                .texOffs(164, 0).addBox(4.65F, -7.63F, -4.95F, 2.0F, 5.0F, 10.0F,new CubeDeformation(0F))
                .texOffs(190, 0).addBox(-6.65F, -7.69F, -4.9F, 2.0F, 5.0F, 10.0F,new CubeDeformation(0F))
                .texOffs(216, 0).addBox(-5.1F, -3.75F, -4.891F, 10.0F, 1.0F, 10.0F,new CubeDeformation(0F))
                .texOffs(0, 17).addBox(-5.3F, -2.2F, -7.6F, 11.0F, 1F, 2.0F,new CubeDeformation(0F))
                .texOffs(28, 17).addBox(-4.5F, -5.2F, -7.76F, 9.0F, 2.0F, 1.0F,new CubeDeformation(0F))
                .texOffs(50, 17).addBox(-4.3F, -6.12F, -7.7F, 9.0F, 1.0F, 1.0F,new CubeDeformation(0F))
                .texOffs(72, 17).addBox(5.8F, -1.075F, -4.2F, 2.0F, 1.0F, 4.0F,new CubeDeformation(0F))
                .texOffs(86, 17).addBox(-7.8F, -1.089F, 0.1F, 2.0F, 1.0F, 4F,new CubeDeformation(0F))
                .texOffs(100, 17).addBox(-0.9F, -1.103F, 5.6F, 4.0F, 1.0F, 2.0F,new CubeDeformation(0F))
                .texOffs(114, 17).addBox(-4.8F, -1.117F, -7.7F, 3.0F, 1.0F, 2.0F,new CubeDeformation(0F))
                .texOffs(0, 46).addBox(5.5F, -3.5F, -2.6F, 2.0F, 2.0F, 2.0F,new CubeDeformation(0F))
                .texOffs(10, 46).addBox(6.2F, -6.0F, -2.3F, 1.0F, 3.0F, 1F,new CubeDeformation(0F))
                .texOffs(16, 46).addBox(6.22F, -6.65F, -2.32F, 1.0F, 1.0F, 1F,new CubeDeformation(0F))
                .texOffs(22, 46).addBox(6.191F, -4.6F, -2.291F, 1.0F, 1F, 3.0F,new CubeDeformation(0F))
                .texOffs(32, 46).addBox(6.2F, -6.3F, -0.3F, 1.0F, 2.0F, 1.0F,new CubeDeformation(0F))
                .texOffs(38, 46).addBox(6.21F, -7.05F, -0.31F, 1.0F, 1.0F, 1.0F,new CubeDeformation(0F))
                .texOffs(44, 46).addBox(-7.4F, -3.55F, -4.7F, 2.0F, 2F, 2.0F,new CubeDeformation(0F))
                .texOffs(54, 46).addBox(-6.7F, -6.05F, -4.4F, 1.0F, 3.0F, 1F,new CubeDeformation(0F))
                .texOffs(60, 46).addBox(-6.68F, -6.7F, -4.42F, 1.0F, 1.0F, 1.0F,new CubeDeformation(0F))
                .texOffs(66, 46).addBox(-6.709F, -4.65F, -4.391F, 1.0F, 1F, 3.0F,new CubeDeformation(0F))
                .texOffs(76, 46).addBox(-6.7F, -6.35F, -2.4F, 1.0F, 2.0F, 1.0F,new CubeDeformation(0F))
                .texOffs(82, 46).addBox(-6.69F, -7.1F, -2.41F, 1.0F, 1.0F, 1F,new CubeDeformation(0F))
                .texOffs(88, 46).addBox(0.3F, -3.7F, 5.5F, 2F, 2.0F, 2.0F,new CubeDeformation(0F))
                .texOffs(98, 46).addBox(1.0F, -6.2F, 5.8F, 1.0F, 3.0F, 1.0F,new CubeDeformation(0F))
                .texOffs(104, 46).addBox(1.02F, -6.85F, 5.78F, 1.0F, 1.0F, 1.0F,new CubeDeformation(0F))
                .texOffs(110, 46).addBox(-1.009F, -4.8F, 5.809F, 3.0F, 1.0F, 1.0F,new CubeDeformation(0F))
                .texOffs(120, 46).addBox(-1.0F, -6.5F, 5.8F, 1.0F, 2.0F, 1.0F,new CubeDeformation(0F))
                .texOffs(126, 46).addBox(-0.99F, -7.25F, 5.79F, 1.0F, 1.0F, 1.0F,new CubeDeformation(0F))
                .texOffs(132, 46).addBox(2.6F, -4.6F, 1.1F, 2F, 1F, 2.0F,new CubeDeformation(0F))
                .texOffs(142, 46).addBox(3.4F, -6.35F, 1.3F, 1F, 2.0F, 1F,new CubeDeformation(0F))
                .texOffs(148, 46).addBox(3.39F, -7.15F, 1.31F, 1F, 1.0F, 1.0F,new CubeDeformation(0F))
                .texOffs(154, 46).addBox(2.391F, -5.65F, 1.309F, 2.0F, 1.0F, 1F,new CubeDeformation(0F))
                .texOffs(162, 46).addBox(2.382F, -6.45F, 1.3F, 1.0F, 1.0F, 1F,new CubeDeformation(0F))
                .texOffs(168, 46).addBox(-3.5F, -4.6F, 3.4F, 2.0F, 1F, 2F,new CubeDeformation(0F))
                .texOffs(178, 46).addBox(-2.7F, -6.35F, 3.6F, 1F, 2.0F, 1F,new CubeDeformation(0F))
                .texOffs(184, 46).addBox(-2.71F, -7.15F, 3.61F, 1.0F, 1.0F, 1F,new CubeDeformation(0F))
                .texOffs(190, 46).addBox(-2.709F, -5.65F, 2.609F, 1.0F, 1.0F, 2.0F,new CubeDeformation(0F))
                .texOffs(198, 46).addBox(-2.718F, -6.45F, 2.618F, 1.0F, 1.0F, 1.0F,new CubeDeformation(0F)),PartPose.offset(0.0F, 24.0F, 0.0F));
        root.addOrReplaceChild("lid",CubeListBuilder.create().texOffs(126, 17).addBox(-6.55F, -2.06F, -12.45F, 13.0F, 2F, 12.0F,new CubeDeformation(0F))
                .texOffs(178, 17).addBox(-6.05F, -2.08F, -13.15F, 12.0F, 2F, 13.0F,new CubeDeformation(0F))
                .texOffs(0, 34).addBox(-4.4F, -1.01F, -11.0F, 9.0F, 1F, 9.0F,new CubeDeformation(0F))
                .texOffs(38, 34).addBox(3.4F, -3.7F, -10.2F, 2F, 2.0F, 2.0F,new CubeDeformation(0F))
                .texOffs(48, 34).addBox(4.1F, -7.2F, -9.9F, 1.0F, 4.0F, 1.0F,new CubeDeformation(0F))
                .texOffs(54, 34).addBox(4.12F, -7.85F, -9.92F, 1.0F, 1.0F, 1.0F,new CubeDeformation(0F))
                .texOffs(60, 34).addBox(4.091F, -4.8F, -9.891F, 2.0F, 1.0F, 1.0F,new CubeDeformation(0F))
                .texOffs(68, 34).addBox(5.082F, -6.5F, -9.882F, 1.0F, 2.0F, 1.0F,new CubeDeformation(0F))
                .texOffs(74, 34).addBox(5.11F, -7.25F, -9.91F, 1.0F, 1.0F, 1.0F,new CubeDeformation(0F))
                .texOffs(80, 34).addBox(-1.1F, -3.6F, -11.7F, 2.0F, 2.0F, 2.0F,new CubeDeformation(0F))
                .texOffs(90, 34).addBox(-0.4F, -6.1F, -11.4F, 1.0F, 3.0F, 1F,new CubeDeformation(0F))
                .texOffs(96, 34).addBox(-0.38F, -6.75F, -11.42F, 1.0F, 1.0F, 1.0F,new CubeDeformation(0F))
                .texOffs(102, 34).addBox(-2.409F, -4.7F, -11.391F, 3.0F, 1.0F, 1.0F,new CubeDeformation(0F))
                .texOffs(112, 34).addBox(-2.4F, -6.4F, -11.4F, 1.0F, 2.0F, 1F,new CubeDeformation(0F))
                .texOffs(118, 34).addBox(-2.39F, -7.15F, -11.41F, 1F, 1.0F, 1.0F,new CubeDeformation(0F))
                .texOffs(124, 34).addBox(-5.4F, -3.65F, -8.5F, 2F, 2.0F, 2.0F,new CubeDeformation(0F))
                .texOffs(134, 34).addBox(-4.7F, -7.15F, -8.2F, 1.0F, 4.0F, 1.0F,new CubeDeformation(0F))
                .texOffs(140, 34).addBox(-4.68F, -7.8F, -8.22F, 1F, 1.0F, 1.0F,new CubeDeformation(0F))
                .texOffs(146, 34).addBox(-5.709F, -4.75F, -8.191F, 2F, 1.0F, 1.0F,new CubeDeformation(0F))
                .texOffs(154, 34).addBox(-5.718F, -6.45F, -8.2F, 1.0F, 2.0F, 1.0F,new CubeDeformation(0F))
                .texOffs(160, 34).addBox(-5.69F, -7.2F, -8.21F, 1.0F, 1.0F, 1.0F,new CubeDeformation(0F))
                .texOffs(166, 34).addBox(-3.0F, -3.55F, -3.5F, 2.0F, 2.0F, 2.0F,new CubeDeformation(0F))
                .texOffs(176, 34).addBox(-2.3F, -7.05F, -3.2F, 1F, 4.0F, 1.0F,new CubeDeformation(0F))
                .texOffs(182, 34).addBox(-2.28F, -7.7F, -3.22F, 1F, 1.0F, 1F,new CubeDeformation(0F))
                .texOffs(188, 34).addBox(-2.309F, -4.65F, -3.191F, 1F, 1.0F, 3.0F,new CubeDeformation(0F))
                .texOffs(198, 34).addBox(-2.3F, -6.35F, -1.2F, 1F, 2.0F, 1.0F,new CubeDeformation(0F))
                .texOffs(204, 34).addBox(-2.29F, -7.1F, -1.21F, 1.0F, 1.0F, 1.0F,new CubeDeformation(0F))
                .texOffs(210, 34).addBox(2.4F, -3.48F, -4.1F, 2F, 2.0F, 2F,new CubeDeformation(0F))
                .texOffs(220, 34).addBox(3.1F, -5.98F, -3.8F, 1F, 3.0F, 1.0F,new CubeDeformation(0F))
                .texOffs(226, 34).addBox(3.12F, -6.63F, -3.82F, 1.0F, 1.0F, 1.0F,new CubeDeformation(0F))
                .texOffs(232, 34).addBox(3.091F, -4.58F, -3.791F, 1.0F, 1.0F, 2F,new CubeDeformation(0F))
                .texOffs(240, 34).addBox(3.1F, -6.28F, -2.782F, 1F, 2.0F, 1.0F,new CubeDeformation(0F))
                .texOffs(246, 34).addBox(3.11F, -7.03F, -2.81F, 1F, 1.0F, 1F,new CubeDeformation(0F)),PartPose.offset(0.0F, 16.2F, 6.5F));
        return LayerDefinition.create(mesh,256,128);
    }
    public void setOpenness(float t){lid.xRot=-(1F-(float)Math.pow(1F-t,3))*(float)Math.toRadians(85);}
    public void render(PoseStack pose,VertexConsumer v,int light,int overlay){base.render(pose,v,light,overlay);lid.render(pose,v,light,overlay);}
}
