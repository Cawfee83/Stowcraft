package com.cawfee83.stowcraft.aquatic.coral;
import com.cawfee83.stowcraft.Stowcraft;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.geom.*;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.resources.ResourceLocation;
public final class HornCoralChestModel {
    public static final ModelLayerLocation LAYER_LOCATION=new ModelLayerLocation(new ResourceLocation(Stowcraft.MODID,"horn_coral_chest"),"main");
    private final ModelPart base,lid;
    public HornCoralChestModel(ModelPart root){base=root.getChild("base");lid=root.getChild("lid");}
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
                .texOffs(218, 34).addBox(-6.3F, -3.3F, -5.2F, 3.0F, 2F, 3.0F,new CubeDeformation(0F))
                .texOffs(232, 34).addBox(-5.8F, -5.6F, -4.7F, 2.0F, 3F, 2.0F,new CubeDeformation(0F))
                .texOffs(242, 34).addBox(-5.25F, -6.4F, -4.25F, 1.0F, 1.0F, 1.0F,new CubeDeformation(0F))
                .texOffs(0, 46).addBox(-6.809F, -5.409F, -4.691F, 3.0F, 2.0F, 2.0F,new CubeDeformation(0F))
                .texOffs(12, 46).addBox(-7.05F, -5.8F, -4.45F, 2.0F, 1.0F, 2.0F,new CubeDeformation(0F))
                .texOffs(22, 46).addBox(-6.55F, -6.65F, -3.95F, 1.0F, 1.0F, 1.0F,new CubeDeformation(0F))
                .texOffs(28, 46).addBox(4.4F, -3.35F, -1.5F, 3.0F, 2.0F, 3.0F,new CubeDeformation(0F))
                .texOffs(42, 46).addBox(4.891F, -5.65F, -1.0F, 2.0F, 3F, 2.0F,new CubeDeformation(0F))
                .texOffs(52, 46).addBox(5.45F, -6.45F, -0.55F, 1.0F, 1.0F, 1.0F,new CubeDeformation(0F))
                .texOffs(58, 46).addBox(4.882F, -5.459F, -0.991F, 2.0F, 2F, 4.0F,new CubeDeformation(0F))
                .texOffs(72, 46).addBox(4.641F, -5.85F, 1.25F, 2.0F, 1.0F, 2.0F,new CubeDeformation(0F))
                .texOffs(82, 46).addBox(5.15F, -6.7F, 1.75F, 1.0F, 1.0F, 1.0F,new CubeDeformation(0F))
                .texOffs(88, 46).addBox(-1.7F, -3.45F, 4.4F, 3.0F, 2.0F, 3.0F,new CubeDeformation(0F))
                .texOffs(102, 46).addBox(-1.2F, -5.759F, 4.9F, 2.0F, 3F, 2.0F,new CubeDeformation(0F))
                .texOffs(112, 46).addBox(-0.65F, -6.55F, 5.35F, 1.0F, 1.0F, 1.0F,new CubeDeformation(0F))
                .texOffs(118, 46).addBox(-3.209F, -5.559F, 4.909F, 4.0F, 2.0F, 2.0F,new CubeDeformation(0F))
                .texOffs(132, 46).addBox(-3.45F, -5.95F, 5.15F, 2.0F, 1.0F, 2.0F,new CubeDeformation(0F))
                .texOffs(142, 46).addBox(-2.95F, -6.8F, 5.659F, 1F, 1.0F, 1.0F,new CubeDeformation(0F))
                .texOffs(148, 46).addBox(2.7F, -4.4F, 2.0F, 2.0F, 1F, 2.0F,new CubeDeformation(0F))
                .texOffs(158, 46).addBox(3.5F, -6.15F, 2.2F, 1.0F, 2.0F, 1.0F,new CubeDeformation(0F))
                .texOffs(164, 46).addBox(3.48F, -6.9F, 2.22F, 1F, 1.0F, 1.0F,new CubeDeformation(0F))
                .texOffs(170, 46).addBox(3.3F, -5.55F, 1.25F, 1.0F, 1.0F, 2.0F,new CubeDeformation(0F))
                .texOffs(178, 46).addBox(3.28F, -6.35F, 1.3F, 1F, 1.0F, 1F,new CubeDeformation(0F))
                .texOffs(184, 46).addBox(-4.5F, -4.4F, 3.1F, 2.0F, 1F, 2F,new CubeDeformation(0F))
                .texOffs(194, 46).addBox(-3.7F, -6.15F, 3.3F, 1.0F, 2.0F, 1.0F,new CubeDeformation(0F))
                .texOffs(200, 46).addBox(-3.72F, -6.9F, 3.32F, 1.0F, 1.0F, 1F,new CubeDeformation(0F))
                .texOffs(206, 46).addBox(-3.9F, -5.55F, 2.35F, 1.0F, 1.0F, 2F,new CubeDeformation(0F))
                .texOffs(214, 46).addBox(-3.92F, -6.35F, 2.4F, 1.0F, 1.0F, 1.0F,new CubeDeformation(0F)),PartPose.offset(0.0F, 24.0F, 0.0F));
        root.addOrReplaceChild("lid",CubeListBuilder.create().texOffs(126, 17).addBox(-6.55F, -2.06F, -12.45F, 13.0F, 2F, 12.0F,new CubeDeformation(0F))
                .texOffs(178, 17).addBox(-6.05F, -2.08F, -13.15F, 12.0F, 2F, 13.0F,new CubeDeformation(0F))
                .texOffs(0, 34).addBox(-4.4F, -1.01F, -11.0F, 9.0F, 1F, 9.0F,new CubeDeformation(0F))
                .texOffs(38, 34).addBox(2.3F, -3.45F, -9.8F, 3.0F, 2.0F, 3.0F,new CubeDeformation(0F))
                .texOffs(52, 34).addBox(2.8F, -6.75F, -9.3F, 2.0F, 4.0F, 2F,new CubeDeformation(0F))
                .texOffs(62, 34).addBox(3.35F, -7.55F, -8.85F, 1F, 1.0F, 1.0F,new CubeDeformation(0F))
                .texOffs(68, 34).addBox(2.791F, -5.55F, -9.291F, 4.0F, 2.0F, 2.0F,new CubeDeformation(0F))
                .texOffs(82, 34).addBox(4.55F, -5.95F, -9.05F, 2.0F, 1.0F, 2F,new CubeDeformation(0F))
                .texOffs(92, 34).addBox(5.05F, -6.8F, -8.55F, 1.0F, 1.0F, 1F,new CubeDeformation(0F))
                .texOffs(98, 34).addBox(-4.9F, -3.5F, -10.5F, 3F, 2.0F, 3.0F,new CubeDeformation(0F))
                .texOffs(112, 34).addBox(-4.4F, -6.8F, -10.0F, 2F, 4.0F, 2.0F,new CubeDeformation(0F))
                .texOffs(122, 34).addBox(-3.85F, -7.6F, -9.55F, 1.0F, 1.0F, 1.0F,new CubeDeformation(0F))
                .texOffs(128, 34).addBox(-6.409F, -5.6F, -9.991F, 4.0F, 2.0F, 2.0F,new CubeDeformation(0F))
                .texOffs(142, 34).addBox(-6.65F, -6F, -9.75F, 2.0F, 1.0F, 2.0F,new CubeDeformation(0F))
                .texOffs(152, 34).addBox(-6.15F, -6.85F, -9.25F, 1.0F, 1.0F, 1.0F,new CubeDeformation(0F))
                .texOffs(158, 34).addBox(-1.3F, -3.47F, -4.9F, 3.0F, 2.0F, 3F,new CubeDeformation(0F))
                .texOffs(172, 34).addBox(-0.8F, -5.77F, -4.4F, 2.0F, 3.0F, 2F,new CubeDeformation(0F))
                .texOffs(182, 34).addBox(-0.25F, -6.57F, -3.95F, 1.0F, 1.0F, 1.0F,new CubeDeformation(0F))
                .texOffs(188, 34).addBox(-0.809F, -5.579F, -4.391F, 2.0F, 2.0F, 4.0F,new CubeDeformation(0F))
                .texOffs(202, 34).addBox(-1.05F, -5.97F, -2.15F, 2.0F, 1.0F, 2.0F,new CubeDeformation(0F))
                .texOffs(212, 34).addBox(-0.55F, -6.82F, -1.65F, 1.0F, 1.0F, 1.0F,new CubeDeformation(0F)),PartPose.offset(0.0F, 16.2F, 6.5F));
        return LayerDefinition.create(mesh,256,128);
    }
    public void setOpenness(float t){lid.xRot=-(1F-(float)Math.pow(1F-t,3))*(float)Math.toRadians(85);}
    public void render(PoseStack pose,VertexConsumer v,int light,int overlay){base.render(pose,v,light,overlay);lid.render(pose,v,light,overlay);}
}
