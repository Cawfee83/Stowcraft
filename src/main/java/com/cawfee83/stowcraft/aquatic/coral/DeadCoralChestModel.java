package com.cawfee83.stowcraft.aquatic.coral;
import com.cawfee83.stowcraft.Stowcraft;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.geom.*;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.resources.ResourceLocation;
public final class DeadCoralChestModel {
    public static final ModelLayerLocation LAYER_LOCATION=new ModelLayerLocation(new ResourceLocation(Stowcraft.MODID,"dead_coral_chest"),"main");
    private final ModelPart base,lid;
    public DeadCoralChestModel(ModelPart root){base=root.getChild("base");lid=root.getChild("lid");}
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
                .texOffs(170, 34).addBox(4.6F, -2.2F, -3.8F, 3.0F, 1F, 3.0F,new CubeDeformation(0F))
                .texOffs(184, 34).addBox(4.57F, -5.95F, -1.791F, 3.0F, 4.0F, 1F,new CubeDeformation(0F))
                .texOffs(194, 34).addBox(6.591F, -4.93F, -3.77F, 1.0F, 3.0F, 2.0F,new CubeDeformation(0F))
                .texOffs(202, 34).addBox(4.591F, -5.97F, -3.73F, 1.0F, 4.0F, 2.0F,new CubeDeformation(0F))
                .texOffs(210, 34).addBox(5.54F, -3.99F, -3.791F, 2.0F, 2.0F, 1.0F,new CubeDeformation(0F))
                .texOffs(218, 34).addBox(-4.7F, -4.5F, 2.0F, 3.0F, 1.0F, 3.0F,new CubeDeformation(0F))
                .texOffs(232, 34).addBox(-4.73F, -7.25F, 4.009F, 3F, 3.0F, 1.0F,new CubeDeformation(0F))
                .texOffs(242, 34).addBox(-2.709F, -6.23F, 2.03F, 1.0F, 2.0F, 2F,new CubeDeformation(0F))
                .texOffs(250, 34).addBox(-4.709F, -7.27F, 2.07F, 1F, 3.0F, 2F,new CubeDeformation(0F))
                .texOffs(0, 46).addBox(-3.76F, -5.29F, 2.009F, 2F, 1.0F, 1.0F,new CubeDeformation(0F))
                .texOffs(84, 46).addBox(-7.25F, -3.4F, -4.0F, 2.0F, 2.0F, 2.0F,new CubeDeformation(0F))
                .texOffs(94, 46).addBox(-6.659F, -6.6F, -3.6F, 1.0F, 4F, 1.0F,new CubeDeformation(0F))
                .texOffs(100, 46).addBox(-6.668F, -4.3F, -3.591F, 1.0F, 1.0F, 3.0F,new CubeDeformation(0F))
                .texOffs(110, 46).addBox(-6.659F, -4.95F, -1.6F, 1.0F, 1.0F, 1.0F,new CubeDeformation(0F))
                .texOffs(116, 46).addBox(-6.68F, -7.35F, -3.57F, 1.0F, 1.0F, 1.0F,new CubeDeformation(0F))
                .texOffs(122, 46).addBox(0.7F, -3.45F, 4.9F, 2.0F, 2.0F, 2.0F,new CubeDeformation(0F))
                .texOffs(132, 46).addBox(1.3F, -5.65F, 5.3F, 1F, 3F, 1.0F,new CubeDeformation(0F))
                .texOffs(138, 46).addBox(-0.709F, -4.35F, 5.309F, 3.0F, 1F, 1.0F,new CubeDeformation(0F))
                .texOffs(148, 46).addBox(-0.7F, -5.0F, 5.3F, 1.0F, 1.0F, 1.0F,new CubeDeformation(0F))
                .texOffs(154, 46).addBox(1.27F, -6.4F, 5.33F, 1.0F, 1.0F, 1.0F,new CubeDeformation(0F))
                .texOffs(160, 46).addBox(2.55F, -5.4F, 1.3F, 2.0F, 2F, 2F,new CubeDeformation(0F))
                .texOffs(170, 46).addBox(3.15F, -6.6F, 1.7F, 1F, 2.0F, 1F,new CubeDeformation(0F))
                .texOffs(176, 46).addBox(2.141F, -6.3F, 1.709F, 2.0F, 1.0F, 1.0F,new CubeDeformation(0F))
                .texOffs(184, 46).addBox(2.132F, -6.95F, 1.7F, 1.0F, 1.0F, 1F,new CubeDeformation(0F))
                .texOffs(190, 46).addBox(3.12F, -7.35F, 1.73F, 1.0F, 1.0F, 1.0F,new CubeDeformation(0F))
                .texOffs(228, 46).addBox(4.491F, -4.3F, -6.8F, 2.0F, 2.0F, 2.0F,new CubeDeformation(0F))
                .texOffs(238, 46).addBox(-7.5F, -4.1F, 4.9F, 2.0F, 2F, 2.0F,new CubeDeformation(0F))
                .texOffs(248, 46).addBox(0.1F, -4.4F, -3.9F, 2.0F, 1F, 1.0F,new CubeDeformation(0F)),PartPose.offset(0.0F, 24.0F, 0.0F));
        root.addOrReplaceChild("lid",CubeListBuilder.create().texOffs(126, 17).addBox(-6.55F, -2.06F, -12.45F, 13.0F, 2F, 12.0F,new CubeDeformation(0F))
                .texOffs(178, 17).addBox(-6.05F, -2.08F, -13.15F, 12.0F, 2F, 13.0F,new CubeDeformation(0F))
                .texOffs(0, 34).addBox(-4.4F, -1.01F, -11.0F, 9.0F, 1F, 9.0F,new CubeDeformation(0F))
                .texOffs(38, 34).addBox(1.9F, -2.6F, -11.9F, 4.0F, 1.0F, 4.0F,new CubeDeformation(0F))
                .texOffs(56, 34).addBox(1.87F, -6.35F, -8.891F, 4.0F, 4.0F, 1.0F,new CubeDeformation(0F))
                .texOffs(68, 34).addBox(4.891F, -5.33F, -11.87F, 1.0F, 3.0F, 3.0F,new CubeDeformation(0F))
                .texOffs(78, 34).addBox(1.891F, -6.37F, -11.83F, 1.0F, 4.0F, 3.0F,new CubeDeformation(0F))
                .texOffs(88, 34).addBox(2.84F, -4.39F, -11.891F, 3.0F, 2.0F, 1.0F,new CubeDeformation(0F))
                .texOffs(98, 34).addBox(-6.5F, -2.5F, -5.4F, 5.0F, 1.0F, 5.0F,new CubeDeformation(0F))
                .texOffs(120, 34).addBox(-6.53F, -6.25F, -1.391F, 5.0F, 4.0F, 1.0F,new CubeDeformation(0F))
                .texOffs(134, 34).addBox(-2.509F, -5.23F, -5.37F, 1.0F, 3.0F, 4.0F,new CubeDeformation(0F))
                .texOffs(146, 34).addBox(-6.509F, -6.27F, -5.33F, 1.0F, 4.0F, 4.0F,new CubeDeformation(0F))
                .texOffs(158, 34).addBox(-5.56F, -4.29F, -5.391F, 4F, 2.0F, 1.0F,new CubeDeformation(0F))
                .texOffs(8, 46).addBox(-3.9F, -3.4F, -11.2F, 2.0F, 2.0F, 2.0F,new CubeDeformation(0F))
                .texOffs(18, 46).addBox(-3.3F, -6.6F, -10.8F, 1.0F, 4.0F, 1.0F,new CubeDeformation(0F))
                .texOffs(24, 46).addBox(-5.309F, -4.3F, -10.791F, 3.0F, 1.0F, 1F,new CubeDeformation(0F))
                .texOffs(34, 46).addBox(-5.3F, -4.95F, -10.8F, 1.0F, 1.0F, 1.0F,new CubeDeformation(0F))
                .texOffs(40, 46).addBox(-3.33F, -7.35F, -10.77F, 1.0F, 1.0F, 1F,new CubeDeformation(0F))
                .texOffs(46, 46).addBox(1.9F, -3.5F, -4.2F, 2.0F, 2.0F, 2.0F,new CubeDeformation(0F))
                .texOffs(56, 46).addBox(2.5F, -5.7F, -3.8F, 1.0F, 3.0F, 1.0F,new CubeDeformation(0F))
                .texOffs(62, 46).addBox(2.491F, -4.4F, -3.791F, 1.0F, 1.0F, 3F,new CubeDeformation(0F))
                .texOffs(72, 46).addBox(2.5F, -5.05F, -1.8F, 1.0F, 1.0F, 1.0F,new CubeDeformation(0F))
                .texOffs(78, 46).addBox(2.47F, -6.45F, -3.77F, 1.0F, 1.0F, 1.0F,new CubeDeformation(0F))
                .texOffs(196, 46).addBox(-1.3F, -2.7F, -8.6F, 2.0F, 1.0F, 3.0F,new CubeDeformation(0F))
                .texOffs(208, 46).addBox(2.9F, -2.7F, -6.1F, 2F, 1.0F, 2.0F,new CubeDeformation(0F))
                .texOffs(218, 46).addBox(-6.518F, -2.6F, -7.3F, 2.0F, 1.0F, 2.0F,new CubeDeformation(0F)),PartPose.offset(0.0F, 16.2F, 6.5F));
        return LayerDefinition.create(mesh,256,128);
    }
    public void setOpenness(float t){lid.xRot=-(1F-(float)Math.pow(1F-t,3))*(float)Math.toRadians(85);}
    public void render(PoseStack pose,VertexConsumer v,int light,int overlay){base.render(pose,v,light,overlay);lid.render(pose,v,light,overlay);}
}
