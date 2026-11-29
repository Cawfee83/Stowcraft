package com.cawfee83.stowcraft.aquatic.nautilus;

import com.cawfee83.stowcraft.Stowcraft;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.geom.*;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.resources.ResourceLocation;

public final class NautilusClamModel {
    public static final ModelLayerLocation LAYER_LOCATION=new ModelLayerLocation(new ResourceLocation(Stowcraft.MODID,"nautilus_clam"),"main");
    private final ModelPart base,lid,pearl;
    public NautilusClamModel(ModelPart root){base=root.getChild("base");lid=root.getChild("lid");pearl=root.getChild("pearl");}
    public static LayerDefinition createBodyLayer(){
        MeshDefinition mesh=new MeshDefinition();PartDefinition root=mesh.getRoot();
        root.addOrReplaceChild("base",CubeListBuilder.create().texOffs(0, 0).addBox(-8.0F, -2.045F, 3.2F, 16.0F, 2.0F, 4.0F,new CubeDeformation(0F))
                .texOffs(42, 0).addBox(-12.0F, -2.06F, -3.789F, 24.0F, 2.0F, 7.0F,new CubeDeformation(0F))
                .texOffs(106, 0).addBox(-10.0F, -2.075F, -6.8F, 20.0F, 2.0F, 3.0F,new CubeDeformation(0F))
                .texOffs(154, 0).addBox(-10.0F, -3.6F, 3.05F, 20.0F, 2.0F, 4.0F,new CubeDeformation(0F))
                .texOffs(0, 11).addBox(-14.0F, -3.63F, -3.939F, 28.0F, 2.0F, 7.0F,new CubeDeformation(0F))
                .texOffs(72, 11).addBox(-12.0F, -3.66F, -6.95F, 24.0F, 2.0F, 3.0F,new CubeDeformation(0F))
                .texOffs(128, 11).addBox(-12.011F, -4.2F, -5.9F, 24.0F, 1.0F, 12.0F,new CubeDeformation(0F))
                .texOffs(202, 11).addBox(-12.022F, -5.52F, -7.5F, 24.0F, 2F, 2.0F,new CubeDeformation(0F))
                .texOffs(0, 26).addBox(-10.011F, -5.55F, 5.5F, 20.0F, 2.0F, 2.0F,new CubeDeformation(0F))
                .texOffs(46, 26).addBox(11.978F, -5.55F, -4.9F, 3.0F, 2.0F, 9.0F,new CubeDeformation(0F))
                .texOffs(72, 26).addBox(10.0F, -5.58F, -7.4F, 3.0F, 2.0F, 3.0F,new CubeDeformation(0F))
                .texOffs(86, 26).addBox(10.0F, -5.61F, 4.0F, 2.0F, 2F, 3.0F,new CubeDeformation(0F))
                .texOffs(98, 26).addBox(-15.022F, -5.55F, -4.9F, 3.0F, 2.0F, 9.0F,new CubeDeformation(0F))
                .texOffs(124, 26).addBox(-13.0F, -5.58F, -7.4F, 3.0F, 2.0F, 3.0F,new CubeDeformation(0F))
                .texOffs(138, 26).addBox(-12.0F, -5.61F, 4.0F, 2.0F, 2F, 3.0F,new CubeDeformation(0F))
                .texOffs(150, 26).addBox(9.1F, -4.65F, -7.85F, 3.0F, 2F, 1.0F,new CubeDeformation(0F))
                .texOffs(160, 26).addBox(5.1F, -4.65F, -7.85F, 3.0F, 2F, 1.0F,new CubeDeformation(0F))
                .texOffs(170, 26).addBox(1.1F, -4.65F, -7.85F, 3.0F, 2F, 1.0F,new CubeDeformation(0F))
                .texOffs(180, 26).addBox(-2.9F, -4.65F, -7.85F, 3.0F, 2F, 1.0F,new CubeDeformation(0F))
                .texOffs(190, 26).addBox(-6.9F, -4.65F, -7.85F, 3F, 2F, 1.0F,new CubeDeformation(0F))
                .texOffs(200, 26).addBox(-10.9F, -4.65F, -7.85F, 3.0F, 2F, 1.0F,new CubeDeformation(0F))
                .texOffs(210, 26).addBox(-14.9F, -4.65F, -7.85F, 3.0F, 2F, 1.0F,new CubeDeformation(0F))
                .texOffs(100, 112).addBox(-7.5F, -7.3F, 6.8F, 15.0F, 2.0F, 1.0F,new CubeDeformation(0F))
                .texOffs(134, 112).addBox(-6.0F, -3.0F, -7.91F, 12.0F, 2.0F, 1.0F,new CubeDeformation(0F)),PartPose.offset(0.0F, 24.0F, 0.0F));
        root.addOrReplaceChild("lid",CubeListBuilder.create().texOffs(0, 39).addBox(-13.0F, -0.95F, -12.15F, 26.0F, 1.0F, 10.0F,new CubeDeformation(0F))
                .texOffs(74, 39).addBox(-11.0F, -0.98F, -14.2F, 22.0F, 1.0F, 2.0F,new CubeDeformation(0F))
                .texOffs(124, 39).addBox(-9.0F, -1.01F, -2.2F, 18.0F, 1.0F, 2.0F,new CubeDeformation(0F))
                .texOffs(166, 39).addBox(-12.0F, -1.65F, -14.9F, 24.0F, 2.0F, 1.0F,new CubeDeformation(0F))
                .texOffs(0, 52).addBox(-10.0F, -1.68F, -0.6F, 20.0F, 2.0F, 1.0F,new CubeDeformation(0F))
                .texOffs(44, 52).addBox(12.989F, -1.71F, -12.0F, 2.0F, 2.0F, 10.0F,new CubeDeformation(0F))
                .texOffs(70, 52).addBox(10.989F, -1.74F, -14.3F, 3.0F, 2.0F, 3.0F,new CubeDeformation(0F))
                .texOffs(84, 52).addBox(9.989F, -1.77F, -2.7F, 2.0F, 2.0F, 3.0F,new CubeDeformation(0F))
                .texOffs(96, 52).addBox(-15.011F, -1.71F, -12.0F, 2.0F, 2.0F, 10.0F,new CubeDeformation(0F))
                .texOffs(122, 52).addBox(-14.011F, -1.74F, -14.3F, 3.0F, 2.0F, 3.0F,new CubeDeformation(0F))
                .texOffs(136, 52).addBox(-12.011F, -1.77F, -2.7F, 2.0F, 2.0F, 3.0F,new CubeDeformation(0F))
                .texOffs(148, 52).addBox(10.5F, -2.85F, -12.689F, 3.0F, 2.0F, 10.0F,new CubeDeformation(0F))
                .texOffs(176, 52).addBox(11.0F, -3.82F, -11.3F, 2.0F, 1.0F, 7.0F,new CubeDeformation(0F))
                .texOffs(196, 52).addBox(11.75F, -4.68F, -9.6F, 1.0F, 1.0F, 4.0F,new CubeDeformation(0F))
                .texOffs(208, 52).addBox(7.489F, -3.85F, -13.65F, 3F, 3.0F, 12.0F,new CubeDeformation(0F))
                .texOffs(0, 69).addBox(8.0F, -4.82F, -12.25F, 2.0F, 1.0F, 9.0F,new CubeDeformation(0F))
                .texOffs(24, 69).addBox(8.75F, -5.68F, -10.55F, 1.0F, 1.0F, 6.0F,new CubeDeformation(0F))
                .texOffs(40, 69).addBox(4.5F, -4.861F, -14.6F, 3.0F, 4F, 13.0F,new CubeDeformation(0F))
                .texOffs(74, 69).addBox(5.0F, -5.82F, -13.2F, 2.0F, 1.0F, 10.0F,new CubeDeformation(0F))
                .texOffs(100, 69).addBox(5.75F, -6.68F, -11.5F, 1.0F, 1.0F, 7.0F,new CubeDeformation(0F))
                .texOffs(118, 69).addBox(1.489F, -5.85F, -14.589F, 3.0F, 5.0F, 14.0F,new CubeDeformation(0F))
                .texOffs(154, 69).addBox(2.0F, -6.82F, -13.2F, 2.0F, 1.0F, 11.0F,new CubeDeformation(0F))
                .texOffs(182, 69).addBox(2.75F, -7.68F, -11.5F, 1.0F, 1.0F, 8.0F,new CubeDeformation(0F))
                .texOffs(202, 69).addBox(-1.5F, -6.861F, -14.578F, 3.0F, 6F, 14.0F,new CubeDeformation(0F))
                .texOffs(0, 91).addBox(-1.0F, -7.82F, -13.2F, 2.0F, 1.0F, 11.0F,new CubeDeformation(0F))
                .texOffs(28, 91).addBox(-0.25F, -8.68F, -11.5F, 1.0F, 1.0F, 8.0F,new CubeDeformation(0F))
                .texOffs(48, 91).addBox(-4.511F, -5.85F, -14.589F, 3.0F, 5.0F, 14.0F,new CubeDeformation(0F))
                .texOffs(84, 91).addBox(-4.0F, -6.82F, -13.2F, 2.0F, 1.0F, 11.0F,new CubeDeformation(0F))
                .texOffs(112, 91).addBox(-3.25F, -7.68F, -11.5F, 1.0F, 1.0F, 8.0F,new CubeDeformation(0F))
                .texOffs(132, 91).addBox(-7.5F, -4.861F, -14.6F, 3.0F, 4F, 13.0F,new CubeDeformation(0F))
                .texOffs(166, 91).addBox(-7.0F, -5.82F, -13.2F, 2.0F, 1.0F, 10.0F,new CubeDeformation(0F))
                .texOffs(192, 91).addBox(-6.25F, -6.68F, -11.5F, 1.0F, 1.0F, 7.0F,new CubeDeformation(0F))
                .texOffs(210, 91).addBox(-10.511F, -3.85F, -13.65F, 3F, 3.0F, 12.0F,new CubeDeformation(0F))
                .texOffs(0, 112).addBox(-10.0F, -4.82F, -12.25F, 2.0F, 1.0F, 9.0F,new CubeDeformation(0F))
                .texOffs(24, 112).addBox(-9.25F, -5.68F, -10.55F, 1.0F, 1.0F, 6.0F,new CubeDeformation(0F))
                .texOffs(40, 112).addBox(-13.5F, -2.861F, -12.689F, 3.0F, 2F, 10.0F,new CubeDeformation(0F))
                .texOffs(68, 112).addBox(-13.0F, -3.82F, -11.3F, 2.0F, 1.0F, 7.0F,new CubeDeformation(0F))
                .texOffs(88, 112).addBox(-12.25F, -4.68F, -9.6F, 1.0F, 1.0F, 4.0F,new CubeDeformation(0F)),PartPose.offset(0.0F, 18.0F, 7.2F));
        root.addOrReplaceChild("pearl",CubeListBuilder.create().texOffs(162, 112).addBox(-1.5F, -1.5F, -1.5F, 3.0F, 3.0F, 3.0F,new CubeDeformation(0F))
                .texOffs(176, 112).addBox(-2.0F, -1.0F, -1.0F, 4.0F, 2.0F, 2.0F,new CubeDeformation(0F))
                .texOffs(190, 112).addBox(-1.0F, -2.0F, -0.989F, 2.0F, 4.0F, 2.0F,new CubeDeformation(0F))
                .texOffs(200, 112).addBox(-1.011F, -1.011F, -2.0F, 2.0F, 2.0F, 4.0F,new CubeDeformation(0F)),PartPose.offset(0.0F, 0.0F, 0.0F));
        return LayerDefinition.create(mesh,256,256);
    }
    public void setOpenness(float t){lid.xRot=-(1F-(float)Math.pow(1F-t,3))*(float)Math.toRadians(72);}
    public void renderShell(PoseStack pose,VertexConsumer v,int light,int overlay){base.render(pose,v,light,overlay);lid.render(pose,v,light,overlay);}
    public void renderPearl(PoseStack pose,VertexConsumer v,int light,int overlay){pearl.render(pose,v,light,overlay);}
}
