package com.cawfee83.stowcraft.husbandry.wolf;
import com.cawfee83.stowcraft.Stowcraft;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.geom.*;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.DyeColor;
public final class WolfChestModel {
    public static final ModelLayerLocation LAYER_LOCATION=new ModelLayerLocation(new ResourceLocation(Stowcraft.MODID,"wolf_chest"),"main");
    private final ModelPart base,lid,collar,tail;
    public WolfChestModel(ModelPart root){base=root.getChild("base");lid=root.getChild("lid");collar=root.getChild("collar");tail=root.getChild("tail");}
    public static LayerDefinition createBodyLayer(){
        MeshDefinition mesh=new MeshDefinition();PartDefinition root=mesh.getRoot();
        root.addOrReplaceChild("base",CubeListBuilder.create().texOffs(0, 0).addBox(5.6F, -6.09F, -9.1F, 6.0F, 6.0F, 6.0F,new CubeDeformation(0F))
                .texOffs(26, 0).addBox(5.32F, -2.16F, -10.3F, 6.0F, 2.0F, 8.0F,new CubeDeformation(0F))
                .texOffs(56, 0).addBox(-11.6F, -6.116F, -9.1F, 6.0F, 6.0F, 6.0F,new CubeDeformation(0F))
                .texOffs(82, 0).addBox(-11.88F, -2.184F, -10.3F, 6F, 2.0F, 8.0F,new CubeDeformation(0F))
                .texOffs(112, 0).addBox(5.6F, -6.142F, 4.2F, 6.0F, 6.0F, 6F,new CubeDeformation(0F))
                .texOffs(138, 0).addBox(5.32F, -2.208F, 3.0F, 6.0F, 2.0F, 8.0F,new CubeDeformation(0F))
                .texOffs(168, 0).addBox(-11.6F, -6.168F, 4.2F, 6.0F, 6.0F, 6F,new CubeDeformation(0F))
                .texOffs(194, 0).addBox(-11.88F, -2.232F, 3.0F, 6F, 2.0F, 8.0F,new CubeDeformation(0F))
                .texOffs(0, 14).addBox(-13.1F, -7.44F, -9.2F, 26.0F, 2.0F, 20.0F,new CubeDeformation(0F))
                .texOffs(94, 14).addBox(-13.118F, -18.9F, -9.4F, 26.0F, 12F, 2.0F,new CubeDeformation(0F))
                .texOffs(152, 14).addBox(-13.16F, -18.96F, 9.1F, 26.0F, 12.0F, 2.0F,new CubeDeformation(0F))
                .texOffs(210, 14).addBox(10.864F, -18.92F, -7.5F, 2.0F, 12F, 18.0F,new CubeDeformation(0F))
                .texOffs(0, 46).addBox(-12.9F, -18.98F, -7.46F, 2.0F, 12.0F, 18.0F,new CubeDeformation(0F))
                .texOffs(42, 46).addBox(-11.2F, -9.0F, -7.2F, 22.0F, 2.0F, 16.0F,new CubeDeformation(0F))
                .texOffs(120, 46).addBox(-7.8F, -18.3F, -11.0F, 16.0F, 10.0F, 2.0F,new CubeDeformation(0F))
                .texOffs(158, 46).addBox(-6.6F, -19.0F, -12.3F, 14.0F, 4.0F, 4.0F,new CubeDeformation(0F))
                .texOffs(52, 78).addBox(-0.9F, -15.86F, -13.24F, 2.0F, 2.0F, 2.0F,new CubeDeformation(0F))
                .texOffs(62, 78).addBox(-7.0F, -13.8F, -11.96F, 14.0F, 4.0F, 2.0F,new CubeDeformation(0F)),PartPose.offset(0.0F, 48.0F, 0.0F));
        root.addOrReplaceChild("lid",CubeListBuilder.create().texOffs(96, 78).addBox(-13.0F, -6.16F, -20.1F, 26.0F, 6.0F, 20.0F,new CubeDeformation(0F))
                .texOffs(0, 106).addBox(-11.0F, -6.78F, -12.3F, 22.0F, 2.0F, 12.0F,new CubeDeformation(0F))
                .texOffs(70, 106).addBox(-6.8F, -9.1F, -23.2F, 14.0F, 10.0F, 8.0F,new CubeDeformation(0F))
                .texOffs(116, 106).addBox(6.2F, -6.2F, -21.7F, 2F, 6.0F, 4.0F,new CubeDeformation(0F))
                .texOffs(130, 106).addBox(-8.24F, -6.26F, -21.64F, 2.0F, 6.0F, 4.0F,new CubeDeformation(0F))
                .texOffs(144, 106).addBox(-5.04F, -5.6F, -26.4F, 10.0F, 6.0F, 4.0F,new CubeDeformation(0F))
                .texOffs(174, 106).addBox(-2.0F, -5.16F, -26.66F, 4.0F, 2.0F, 2.0F,new CubeDeformation(0F))
                .texOffs(188, 106).addBox(3.1F, -11.74F, -21.9F, 4F, 4.0F, 4.0F,new CubeDeformation(0F))
                .texOffs(206, 106).addBox(-7.14F, -11.8F, -21.86F, 4F, 4.0F, 4F,new CubeDeformation(0F))
                .texOffs(224, 106).addBox(4.56F, -10.28F, -22.04F, 2.0F, 2.0F, 2.0F,new CubeDeformation(0F))
                .texOffs(234, 106).addBox(-5.66F, -10.34F, -22.02F, 2.0F, 2.0F, 2.0F,new CubeDeformation(0F)),PartPose.offset(0.0F, 28.9F, 10.8F));
        root.addOrReplaceChild("collar",CubeListBuilder.create().texOffs(196, 46).addBox(-8.3F, -17.1F, -12.9F, 16.0F, 2F, 2.0F,new CubeDeformation(0F))
                .texOffs(234, 46).addBox(5.76F, -17.14F, -10.94F, 2.0F, 2.0F, 4F,new CubeDeformation(0F))
                .texOffs(0, 78).addBox(-8.28F, -17.18F, -10.92F, 2F, 2.0F, 4.0F,new CubeDeformation(0F))
                .texOffs(14, 78).addBox(-8.5F, -17.22F, -7.42F, 16.0F, 2F, 2.0F,new CubeDeformation(0F)),PartPose.offset(0.0F, 48.0F, 0.0F));
        root.addOrReplaceChild("tail",CubeListBuilder.create().texOffs(244, 106).addBox(-2.2F, -3.0F, -0.1F, 4.0F, 4.0F, 2.0F,new CubeDeformation(0F))
                .texOffs(0, 126).addBox(-2.3F, -6.6F, 1.28F, 4.0F, 6F, 2.0F,new CubeDeformation(0F))
                .texOffs(14, 126).addBox(-2.44F, -9.1F, 2.26F, 4.0F, 4.0F, 2.0F,new CubeDeformation(0F)),PartPose.offset(0.0F, 35.5F, 10.8F));
        return LayerDefinition.create(mesh,256,256);
    }
    public void setAnimation(float open,double time){lid.xRot=-(1F-(float)Math.pow(1F-open,3))*(float)Math.toRadians(85);tail.yRot=(float)Math.sin(time*.42D)*.42F*open;}
    public void render(PoseStack pose,VertexConsumer v,int light,int overlay,int color){
        pose.pushPose();pose.scale(.5F,.5F,.5F);
        base.render(pose,v,light,overlay);lid.render(pose,v,light,overlay);tail.render(pose,v,light,overlay);
        float[] rgb=DyeColor.byId(color).getTextureDiffuseColors();
        collar.render(pose,v,light,overlay,rgb[0],rgb[1],rgb[2],1F);
        pose.popPose();
    }
}
