package com.cawfee83.stowcraft.husbandry.cat;
import com.cawfee83.stowcraft.Stowcraft;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.geom.*;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.DyeColor;
public final class CatChestModel {
    public static final ModelLayerLocation LAYER_LOCATION=new ModelLayerLocation(new ResourceLocation(Stowcraft.MODID,"cat_chest"),"main");
    private final ModelPart base,lid,collar,tail;
    public CatChestModel(ModelPart root){base=root.getChild("base");lid=root.getChild("lid");collar=root.getChild("collar");tail=root.getChild("tail");}
    public static LayerDefinition createBodyLayer(){
        MeshDefinition mesh=new MeshDefinition();PartDefinition root=mesh.getRoot();
        root.addOrReplaceChild("base",CubeListBuilder.create().texOffs(0, 0).addBox(5.8F, -6.1F, -8.4F, 4F, 6.0F, 4.0F,new CubeDeformation(0F))
                .texOffs(18, 0).addBox(5.9F, -2.16F, -9.4F, 4.0F, 2.0F, 6.0F,new CubeDeformation(0F))
                .texOffs(40, 0).addBox(-9.8F, -6.126F, -8.4F, 4F, 6.0F, 4.0F,new CubeDeformation(0F))
                .texOffs(58, 0).addBox(-9.7F, -2.184F, -9.4F, 4F, 2.0F, 6.0F,new CubeDeformation(0F))
                .texOffs(80, 0).addBox(5.8F, -6.152F, 4.8F, 4F, 6.0F, 4F,new CubeDeformation(0F))
                .texOffs(98, 0).addBox(5.9F, -2.208F, 3.8F, 4.0F, 2.0F, 6F,new CubeDeformation(0F))
                .texOffs(120, 0).addBox(-9.8F, -6.178F, 4.8F, 4F, 6.0F, 4F,new CubeDeformation(0F))
                .texOffs(138, 0).addBox(-9.7F, -2.232F, 3.8F, 4F, 2.0F, 6F,new CubeDeformation(0F))
                .texOffs(160, 0).addBox(-12.3F, -7.44F, -9.8F, 24.0F, 2.0F, 22.0F,new CubeDeformation(0F))
                .texOffs(0, 26).addBox(-12.318F, -18.9F, -9.9F, 24.0F, 12F, 2.0F,new CubeDeformation(0F))
                .texOffs(54, 26).addBox(-12.34F, -18.96F, 10.1F, 24.0F, 12.0F, 2.0F,new CubeDeformation(0F))
                .texOffs(108, 26).addBox(9.664F, -18.92F, -7.96F, 2.0F, 12F, 18.0F,new CubeDeformation(0F))
                .texOffs(150, 26).addBox(-12.336F, -18.98F, -7.92F, 2.0F, 12.0F, 18.0F,new CubeDeformation(0F))
                .texOffs(0, 58).addBox(-10.4F, -9.0F, -7.8F, 20.0F, 2.0F, 18.0F,new CubeDeformation(0F))
                .texOffs(78, 58).addBox(-7.0F, -18.2F, -11.1F, 14.0F, 10.0F, 2.0F,new CubeDeformation(0F))
                .texOffs(112, 58).addBox(-7.3F, -18.8F, -11.882F, 14.0F, 4.0F, 4.0F,new CubeDeformation(0F))
                .texOffs(246, 58).addBox(-0.9F, -15.8F, -12.84F, 2.0F, 2.0F, 2.0F,new CubeDeformation(0F))
                .texOffs(0, 80).addBox(-7.04F, -13.6F, -12.04F, 14.0F, 4.0F, 2.0F,new CubeDeformation(0F)),PartPose.offset(0.0F, 48.0F, 0.0F));
        root.addOrReplaceChild("lid",CubeListBuilder.create().texOffs(34, 80).addBox(-12.2F, -6.14F, -22.0F, 24.0F, 6.0F, 22.0F,new CubeDeformation(0F))
                .texOffs(128, 80).addBox(-6.7F, -9.3F, -25.6F, 14.0F, 10.0F, 8.0F,new CubeDeformation(0F))
                .texOffs(174, 80).addBox(0.96F, -4.3F, -26.7F, 4.0F, 4.0F, 2.0F,new CubeDeformation(0F))
                .texOffs(188, 80).addBox(-4.96F, -4.34F, -26.66F, 4.0F, 4.0F, 2.0F,new CubeDeformation(0F))
                .texOffs(202, 80).addBox(-0.978F, -5.1F, -27.02F, 2.0F, 2.0F, 2.0F,new CubeDeformation(0F))
                .texOffs(212, 80).addBox(3.04F, -10.2F, -24.3F, 4.0F, 2.0F, 4.0F,new CubeDeformation(0F))
                .texOffs(230, 80).addBox(4.8F, -11.86F, -23.94F, 2.0F, 2.0F, 2.0F,new CubeDeformation(0F))
                .texOffs(240, 80).addBox(4.18F, -10.38F, -24.52F, 2.0F, 2.0F, 2.0F,new CubeDeformation(0F))
                .texOffs(0, 110).addBox(-7.1F, -10.2F, -24.3F, 4F, 2.0F, 4.0F,new CubeDeformation(0F))
                .texOffs(18, 110).addBox(-6.74F, -11.86F, -23.94F, 2.0F, 2.0F, 2.0F,new CubeDeformation(0F))
                .texOffs(28, 110).addBox(-5.96F, -10.38F, -24.52F, 2.0F, 2.0F, 2.0F,new CubeDeformation(0F)),PartPose.offset(0.0F, 28.9F, 12.2F));
        root.addOrReplaceChild("collar",CubeListBuilder.create().texOffs(150, 58).addBox(-6.8F, -17.2F, -12.5F, 14.0F, 2.0F, 2.0F,new CubeDeformation(0F))
                .texOffs(184, 58).addBox(5.3F, -17.24F, -10.56F, 2.0F, 2F, 4F,new CubeDeformation(0F))
                .texOffs(198, 58).addBox(-7.24F, -17.28F, -10.52F, 2.0F, 2F, 4.0F,new CubeDeformation(0F))
                .texOffs(212, 58).addBox(-6.9F, -17.32F, -7.0F, 14.0F, 2.0F, 2.0F,new CubeDeformation(0F)),PartPose.offset(0.0F, 48.0F, 0.0F));
        root.addOrReplaceChild("tail",CubeListBuilder.create().texOffs(38, 110).addBox(-2.7F, -3.0F, 0.04F, 4.0F, 4.0F, 2.0F,new CubeDeformation(0F))
                .texOffs(52, 110).addBox(-2.8F, -7.7F, 1.2F, 4.0F, 6.0F, 2.0F,new CubeDeformation(0F))
                .texOffs(66, 110).addBox(-1.5F, -8.5F, 1.4F, 6.0F, 2.0F, 2.0F,new CubeDeformation(0F))
                .texOffs(84, 110).addBox(4.36F, -8.96F, 1.48F, 2.0F, 4F, 2.0F,new CubeDeformation(0F)),PartPose.offset(-6.2F, 38.2F, 10.8F));
        return LayerDefinition.create(mesh,256,256);
    }
    public void setAnimation(float open,double time){lid.xRot=-(1F-(float)Math.pow(1F-open,3))*(float)Math.toRadians(85);tail.yRot=(float)Math.sin(time*.15D)*.26F*open;}
    public void render(PoseStack pose,VertexConsumer v,int light,int overlay,int color){
        pose.pushPose();pose.scale(.5F,.5F,.5F);
        base.render(pose,v,light,overlay);lid.render(pose,v,light,overlay);tail.render(pose,v,light,overlay);
        float[] rgb=DyeColor.byId(color).getTextureDiffuseColors();
        collar.render(pose,v,light,overlay,rgb[0],rgb[1],rgb[2],1F);
        pose.popPose();
    }
}
