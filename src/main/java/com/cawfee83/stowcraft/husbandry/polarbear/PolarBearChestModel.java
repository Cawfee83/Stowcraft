package com.cawfee83.stowcraft.husbandry.polarbear;
import com.cawfee83.stowcraft.Stowcraft;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.geom.*;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.resources.ResourceLocation;
public final class PolarBearChestModel {
    public static final ModelLayerLocation LAYER_LOCATION=new ModelLayerLocation(new ResourceLocation(Stowcraft.MODID,"polar_bear_chest"),"main");
    private final ModelPart base,lid,head;
    public PolarBearChestModel(ModelPart root){base=root.getChild("base");lid=root.getChild("lid");head=lid.getChild("head");}
    public static LayerDefinition createBodyLayer(){
        MeshDefinition mesh=new MeshDefinition();PartDefinition root=mesh.getRoot();
        root.addOrReplaceChild("base",CubeListBuilder.create().texOffs(0, 0).addBox(7F, -8.24F, -9.1F, 6F, 8F, 6F,new CubeDeformation(0F))
                .texOffs(26, 0).addBox(5.56F, -4.09F, -10.7F, 8F, 4F, 8F,new CubeDeformation(0F))
                .texOffs(60, 0).addBox(-13F, -8.274F, -9.1F, 6F, 8F, 6F,new CubeDeformation(0F))
                .texOffs(86, 0).addBox(-14.44F, -4.128F, -10.7F, 8F, 4F, 8F,new CubeDeformation(0F))
                .texOffs(120, 0).addBox(7F, -8.308F, 5.3F, 6F, 8F, 6F,new CubeDeformation(0F))
                .texOffs(146, 0).addBox(5.56F, -4.166F, 3.7F, 8F, 4F, 8F,new CubeDeformation(0F))
                .texOffs(180, 0).addBox(-13F, -8.342F, 5.3F, 6F, 8F, 6F,new CubeDeformation(0F))
                .texOffs(206, 0).addBox(-14.44F, -4.204F, 3.7F, 8F, 4F, 8F,new CubeDeformation(0F))
                .texOffs(0, 16).addBox(-12.96F, -9.4F, -10.4F, 26F, 2F, 24F,new CubeDeformation(0F))
                .texOffs(102, 16).addBox(-13F, -18.9F, -10.382F, 26F, 10F, 2F,new CubeDeformation(0F))
                .texOffs(160, 16).addBox(-13.04F, -18.94F, 11.618F, 26F, 10F, 2F,new CubeDeformation(0F))
                .texOffs(0, 44).addBox(11.02F, -18.98F, -8.5F, 2F, 10F, 20F,new CubeDeformation(0F))
                .texOffs(46, 44).addBox(-13.04F, -19.02F, -8.46F, 2F, 10F, 20F,new CubeDeformation(0F))
                .texOffs(92, 44).addBox(-11.1F, -10.8F, -8.3F, 22F, 2F, 20F,new CubeDeformation(0F))
                .texOffs(178, 44).addBox(-9.2F, -17.6F, -11.5F, 18F, 8F, 2F,new CubeDeformation(0F))
                .texOffs(220, 44).addBox(-7F, -14.24F, -12.38F, 14F, 4F, 2F,new CubeDeformation(0F))
                .texOffs(0, 76).addBox(-1.6F, -16.4F, 13.3F, 4F, 4F, 2F,new CubeDeformation(0F)),PartPose.offset(0F, 48F, 0F));
        PartDefinition lidPart = root.addOrReplaceChild("lid",CubeListBuilder.create().texOffs(14, 76).addBox(-12.96F, -6.16F, -24F, 26F, 6F, 24F,new CubeDeformation(0F))
                .texOffs(116, 76).addBox(-12.2F, -7F, -23.2F, 24F, 2F, 10F,new CubeDeformation(0F)),PartPose.offset(0F, 28.9F, 13.6F));
        lidPart.addOrReplaceChild("head",CubeListBuilder.create().texOffs(186, 76).addBox(-8.1F, -6.5F, -7.2F, 16F, 8F, 8F,new CubeDeformation(0F))
                .texOffs(0, 108).addBox(-9.1F, -4.3F, -2.8F, 18F, 6F, 6F,new CubeDeformation(0F))
                .texOffs(50, 108).addBox(-5F, -2.68F, -10F, 10F, 4F, 4F,new CubeDeformation(0F))
                .texOffs(80, 108).addBox(-2F, -2.698F, -10.64F, 4F, 2F, 2F,new CubeDeformation(0F))
                .texOffs(94, 108).addBox(-4.1F, 0F, -8.9F, 8F, 2F, 2F,new CubeDeformation(0F))
                .texOffs(116, 108).addBox(4.3F, -9.4F, -4.7F, 4F, 4F, 4F,new CubeDeformation(0F))
                .texOffs(134, 108).addBox(5.4F, -10.94F, -4F, 2F, 2F, 2F,new CubeDeformation(0F))
                .texOffs(144, 108).addBox(5.3F, -8.16F, -4.94F, 2F, 2F, 2F,new CubeDeformation(0F))
                .texOffs(154, 108).addBox(-8.3F, -9.434F, -4.7F, 4F, 4F, 4F,new CubeDeformation(0F))
                .texOffs(172, 108).addBox(-7.2F, -10.978F, -4F, 2F, 2F, 2F,new CubeDeformation(0F))
                .texOffs(182, 108).addBox(-7.3F, -8.198F, -4.94F, 2F, 2F, 2F,new CubeDeformation(0F)),PartPose.offset(0F, -1.9F, -18.8F));
        return LayerDefinition.create(mesh,256,256);
    }
    public void setAnimation(float open,double time){
        lid.xRot=-(1F-(float)Math.pow(1F-open,3))*(float)Math.toRadians(85);
        float strength=Math.max(0F,(open-.6F)/.4F);
        float sniff=(float)Math.pow(Math.max(0D,Math.sin(time*.12D)),6);
        head.xRot=.075F*sniff*strength;
        head.yRot=.045F*(float)Math.sin(time*.08D)*strength;
    }
    public void render(PoseStack pose,VertexConsumer v,int light,int overlay){
        pose.pushPose();pose.scale(.5F,.5F,.5F);
        base.render(pose,v,light,overlay);lid.render(pose,v,light,overlay);pose.popPose();
    }
}
