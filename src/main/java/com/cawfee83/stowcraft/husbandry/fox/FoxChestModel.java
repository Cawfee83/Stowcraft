package com.cawfee83.stowcraft.husbandry.fox;
import com.cawfee83.stowcraft.Stowcraft;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.geom.*;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.resources.ResourceLocation;
public final class FoxChestModel {
    public static final ModelLayerLocation LAYER_LOCATION=new ModelLayerLocation(new ResourceLocation(Stowcraft.MODID,"fox_chest"),"main");
    private final ModelPart base,lid,tail;
    public FoxChestModel(ModelPart root){base=root.getChild("base");lid=root.getChild("lid");tail=root.getChild("tail");}
    public static LayerDefinition createBodyLayer(){
        MeshDefinition mesh=new MeshDefinition();PartDefinition root=mesh.getRoot();
        root.addOrReplaceChild("base",CubeListBuilder.create().texOffs(0, 0).addBox(4.8F, -6.1F, -8.4F, 4F, 6F, 4F,new CubeDeformation(0F))
                .texOffs(18, 0).addBox(4.88F, -2.16F, -9.3F, 4F, 2F, 6F,new CubeDeformation(0F))
                .texOffs(40, 0).addBox(-8.8F, -6.126F, -8.4F, 4F, 6F, 4F,new CubeDeformation(0F))
                .texOffs(58, 0).addBox(-8.72F, -2.184F, -9.3F, 4F, 2F, 6F,new CubeDeformation(0F))
                .texOffs(80, 0).addBox(4.8F, -6.152F, 5F, 4F, 6F, 4F,new CubeDeformation(0F))
                .texOffs(98, 0).addBox(4.88F, -2.208F, 4.1F, 4F, 2F, 6F,new CubeDeformation(0F))
                .texOffs(120, 0).addBox(-8.8F, -6.178F, 5F, 4F, 6F, 4F,new CubeDeformation(0F))
                .texOffs(138, 0).addBox(-8.72F, -2.232F, 4.1F, 4F, 2F, 6F,new CubeDeformation(0F))
                .texOffs(160, 0).addBox(-11.1F, -7.4F, -9.8F, 22F, 2F, 22F,new CubeDeformation(0F))
                .texOffs(0, 26).addBox(-11F, -18.9F, -9.9F, 22F, 12F, 2F,new CubeDeformation(0F))
                .texOffs(50, 26).addBox(-11.04F, -18.96F, 10.1F, 22F, 12F, 2F,new CubeDeformation(0F))
                .texOffs(100, 26).addBox(9.04F, -18.92F, -7.96F, 2F, 12F, 18F,new CubeDeformation(0F))
                .texOffs(142, 26).addBox(-11.04F, -18.98F, -7.92F, 2F, 12F, 18F,new CubeDeformation(0F))
                .texOffs(184, 26).addBox(-9.1F, -9F, -7.8F, 18F, 2F, 18F,new CubeDeformation(0F))
                .texOffs(0, 58).addBox(-7F, -18.2F, -11.1F, 14F, 10F, 2F,new CubeDeformation(0F))
                .texOffs(34, 58).addBox(-7.4F, -18.8F, -11.7F, 14F, 4F, 4F,new CubeDeformation(0F))
                .texOffs(72, 58).addBox(-7.04F, -13.6F, -12.04F, 14F, 4F, 2F,new CubeDeformation(0F)),PartPose.offset(0F, 48F, 0F));
        root.addOrReplaceChild("lid",CubeListBuilder.create().texOffs(106, 58).addBox(-11F, -6.14F, -22F, 22F, 6F, 22F,new CubeDeformation(0F))
                .texOffs(196, 58).addBox(-7F, -7.4F, -24.9F, 14F, 8F, 8F,new CubeDeformation(0F))
                .texOffs(0, 88).addBox(-3.96F, -3.66F, -27.6F, 8F, 4F, 4F,new CubeDeformation(0F))
                .texOffs(26, 88).addBox(-2.04F, -3.38F, -28.02F, 4F, 2F, 2F,new CubeDeformation(0F))
                .texOffs(40, 88).addBox(6.2F, -3.818F, -23.6F, 2F, 4F, 4F,new CubeDeformation(0F))
                .texOffs(54, 88).addBox(2.84F, -10.5F, -23.7F, 4F, 4F, 4F,new CubeDeformation(0F))
                .texOffs(72, 88).addBox(4.54F, -12F, -23.36F, 2F, 2F, 2F,new CubeDeformation(0F))
                .texOffs(82, 88).addBox(3.94F, -9.06F, -23.98F, 2F, 2F, 2F,new CubeDeformation(0F))
                .texOffs(92, 88).addBox(-8.2F, -3.818F, -23.6F, 2F, 4F, 4F,new CubeDeformation(0F))
                .texOffs(106, 88).addBox(-6.84F, -10.5F, -23.7F, 4F, 4F, 4F,new CubeDeformation(0F))
                .texOffs(124, 88).addBox(-6.54F, -12F, -23.36F, 2F, 2F, 2F,new CubeDeformation(0F))
                .texOffs(134, 88).addBox(-5.74F, -9.06F, -23.98F, 2F, 2F, 2F,new CubeDeformation(0F)),PartPose.offset(0F, 28.9F, 12.2F));
        root.addOrReplaceChild("tail",CubeListBuilder.create().texOffs(144, 88).addBox(-2.7F, -2.7F, -1.7F, 4F, 4F, 4F,new CubeDeformation(0F))
                .texOffs(162, 88).addBox(-6.5F, -4.8F, -3F, 6F, 6F, 6F,new CubeDeformation(0F))
                .texOffs(188, 88).addBox(-5.24F, -5.24F, -8.7F, 4F, 6F, 8F,new CubeDeformation(0F))
                .texOffs(214, 88).addBox(-5.44F, -3.56F, -13.3F, 4F, 4F, 6F,new CubeDeformation(0F))
                .texOffs(236, 88).addBox(-5.36F, -3.76F, -16.3F, 4F, 4F, 4F,new CubeDeformation(0F)),PartPose.offset(-8.8F, 39F, 10.6F));
        return LayerDefinition.create(mesh,256,256);
    }
    public void setAnimation(float open,double time){lid.xRot=-(1F-(float)Math.pow(1F-open,3))*(float)Math.toRadians(85);tail.zRot=(float)Math.sin(time*.19D)*.10F*open;}
    public void render(PoseStack pose,VertexConsumer v,int light,int overlay){
        pose.pushPose();pose.scale(.5F,.5F,.5F);
        base.render(pose,v,light,overlay);lid.render(pose,v,light,overlay);tail.render(pose,v,light,overlay);
        pose.popPose();
    }
}
