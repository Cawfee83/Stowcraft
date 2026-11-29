package com.cawfee83.stowcraft.aquatic.coral;
import com.cawfee83.stowcraft.Stowcraft;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.geom.*;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.resources.ResourceLocation;
public final class BubbleCoralChestModel {
    public static final ModelLayerLocation LAYER_LOCATION=new ModelLayerLocation(new ResourceLocation(Stowcraft.MODID,"bubble_coral_chest"),"main");
    private final ModelPart base,lid;
    public BubbleCoralChestModel(ModelPart root){base=root.getChild("base");lid=root.getChild("lid");}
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
                .texOffs(184, 46).addBox(4.85F, -4.209F, -5.75F, 2.0F, 2F, 2.0F,new CubeDeformation(0F))
                .texOffs(194, 46).addBox(4.35F, -5.0F, -5.741F, 3.0F, 2.0F, 2F,new CubeDeformation(0F))
                .texOffs(206, 46).addBox(4.841F, -5.02F, -6.25F, 2.0F, 2F, 3.0F,new CubeDeformation(0F))
                .texOffs(218, 46).addBox(4.85F, -5.95F, -5.75F, 2.0F, 1.0F, 2.0F,new CubeDeformation(0F))
                .texOffs(228, 46).addBox(-6.659F, -4.0F, -5.8F, 2.0F, 2.0F, 2.0F,new CubeDeformation(0F))
                .texOffs(238, 46).addBox(-7.15F, -5.8F, -5.791F, 3.0F, 3.0F, 2F,new CubeDeformation(0F))
                .texOffs(0, 57).addBox(-6.668F, -5.829F, -6.3F, 2.0F, 3F, 3.0F,new CubeDeformation(0F))
                .texOffs(12, 57).addBox(-6.659F, -6.75F, -5.8F, 2.0F, 1.0F, 2.0F,new CubeDeformation(0F))
                .texOffs(22, 57).addBox(4.4F, -4.3F, -0.5F, 3.0F, 2.0F, 3.0F,new CubeDeformation(0F))
                .texOffs(36, 57).addBox(3.9F, -6.1F, -0.491F, 4.0F, 3F, 3.0F,new CubeDeformation(0F))
                .texOffs(52, 57).addBox(4.391F, -6.12F, -1.0F, 3.0F, 3.0F, 4.0F,new CubeDeformation(0F))
                .texOffs(68, 57).addBox(4.4F, -7.05F, -0.5F, 3.0F, 1.0F, 3.0F,new CubeDeformation(0F))
                .texOffs(82, 57).addBox(-7.3F, -4.25F, 0.4F, 3.0F, 2.0F, 3.0F,new CubeDeformation(0F))
                .texOffs(96, 57).addBox(-7.8F, -5.05F, 0.409F, 4.0F, 2.0F, 3.0F,new CubeDeformation(0F))
                .texOffs(112, 57).addBox(-7.309F, -5.07F, -0.1F, 3.0F, 2F, 4.0F,new CubeDeformation(0F))
                .texOffs(128, 57).addBox(-7.3F, -6.0F, 0.4F, 3.0F, 1.0F, 3.0F,new CubeDeformation(0F))
                .texOffs(142, 57).addBox(1.3F, -4.1F, 4.3F, 3.0F, 2F, 3.0F,new CubeDeformation(0F))
                .texOffs(156, 57).addBox(0.8F, -5.9F, 4.309F, 4.0F, 3F, 3.0F,new CubeDeformation(0F))
                .texOffs(172, 57).addBox(1.291F, -5.92F, 3.8F, 3F, 3.0F, 4.0F,new CubeDeformation(0F))
                .texOffs(188, 57).addBox(1.3F, -6.85F, 4.3F, 3.0F, 1.0F, 3.0F,new CubeDeformation(0F))
                .texOffs(202, 57).addBox(-3.4F, -4.3F, 4.9F, 2.0F, 2.0F, 2.0F,new CubeDeformation(0F))
                .texOffs(212, 57).addBox(-3.9F, -5.1F, 4.909F, 3.0F, 2F, 2.0F,new CubeDeformation(0F))
                .texOffs(224, 57).addBox(-3.409F, -5.12F, 4.4F, 2F, 2.0F, 3.0F,new CubeDeformation(0F))
                .texOffs(236, 57).addBox(-3.4F, -6.05F, 4.9F, 2.0F, 1.0F, 2.0F,new CubeDeformation(0F)),PartPose.offset(0.0F, 24.0F, 0.0F));
        root.addOrReplaceChild("lid",CubeListBuilder.create().texOffs(126, 17).addBox(-6.55F, -2.06F, -12.45F, 13.0F, 2F, 12.0F,new CubeDeformation(0F))
                .texOffs(178, 17).addBox(-6.05F, -2.08F, -13.15F, 12.0F, 2F, 13.0F,new CubeDeformation(0F))
                .texOffs(0, 34).addBox(-4.4F, -1.01F, -11.0F, 9.0F, 1F, 9.0F,new CubeDeformation(0F))
                .texOffs(38, 34).addBox(0.3F, -3.4F, -11.9F, 5.0F, 2.0F, 5.0F,new CubeDeformation(0F))
                .texOffs(60, 34).addBox(-0.2F, -6.2F, -11.891F, 6.0F, 4.0F, 5.0F,new CubeDeformation(0F))
                .texOffs(84, 34).addBox(0.291F, -6.22F, -12.4F, 5.0F, 4.0F, 6.0F,new CubeDeformation(0F))
                .texOffs(108, 34).addBox(0.3F, -7.15F, -11.9F, 5.0F, 1.0F, 5.0F,new CubeDeformation(0F))
                .texOffs(130, 34).addBox(2.8F, -8.11F, -11.4F, 2.0F, 1.0F, 2F,new CubeDeformation(0F))
                .texOffs(140, 34).addBox(-5.25F, -3.35F, -11.65F, 4.0F, 2.0F, 4.0F,new CubeDeformation(0F))
                .texOffs(158, 34).addBox(-5.75F, -5.15F, -11.641F, 5.0F, 3.0F, 4.0F,new CubeDeformation(0F))
                .texOffs(178, 34).addBox(-5.259F, -5.17F, -12.15F, 4.0F, 3.0F, 5.0F,new CubeDeformation(0F))
                .texOffs(198, 34).addBox(-5.25F, -6.1F, -11.65F, 4.0F, 1.0F, 4.0F,new CubeDeformation(0F))
                .texOffs(216, 34).addBox(-3.75F, -7.06F, -11.15F, 2.0F, 1.0F, 2F,new CubeDeformation(0F))
                .texOffs(226, 34).addBox(-5.3F, -3.5F, -6.0F, 5.0F, 2.0F, 5.0F,new CubeDeformation(0F))
                .texOffs(0, 46).addBox(-5.8F, -5.3F, -5.991F, 6.0F, 3.0F, 5.0F,new CubeDeformation(0F))
                .texOffs(24, 46).addBox(-5.309F, -5.32F, -6.5F, 5.0F, 3.0F, 6.0F,new CubeDeformation(0F))
                .texOffs(48, 46).addBox(-5.3F, -6.25F, -6.0F, 5.0F, 1.0F, 5.0F,new CubeDeformation(0F))
                .texOffs(70, 46).addBox(-2.8F, -7.21F, -5.5F, 2F, 1.0F, 2.0F,new CubeDeformation(0F))
                .texOffs(80, 46).addBox(2.3F, -3.35F, -4.75F, 3.0F, 2.0F, 3.0F,new CubeDeformation(0F))
                .texOffs(94, 46).addBox(1.8F, -4.15F, -4.741F, 4.0F, 2.0F, 3F,new CubeDeformation(0F))
                .texOffs(110, 46).addBox(2.291F, -4.17F, -5.25F, 3F, 2.0F, 4.0F,new CubeDeformation(0F))
                .texOffs(126, 46).addBox(2.3F, -5.1F, -4.75F, 3.0F, 1.0F, 3.0F,new CubeDeformation(0F))
                .texOffs(140, 46).addBox(-1.05F, -4.4F, -7.45F, 2.0F, 2.0F, 2.0F,new CubeDeformation(0F))
                .texOffs(150, 46).addBox(-1.55F, -5.2F, -7.441F, 3.0F, 2.0F, 2.0F,new CubeDeformation(0F))
                .texOffs(162, 46).addBox(-1.059F, -5.22F, -7.95F, 2.0F, 2.0F, 3.0F,new CubeDeformation(0F))
                .texOffs(174, 46).addBox(-1.05F, -6.159F, -7.45F, 2.0F, 1.0F, 2.0F,new CubeDeformation(0F)),PartPose.offset(0.0F, 16.2F, 6.5F));
        return LayerDefinition.create(mesh,256,128);
    }
    public void setOpenness(float t){lid.xRot=-(1F-(float)Math.pow(1F-t,3))*(float)Math.toRadians(85);}
    public void render(PoseStack pose,VertexConsumer v,int light,int overlay){base.render(pose,v,light,overlay);lid.render(pose,v,light,overlay);}
}
