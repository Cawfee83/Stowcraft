package com.cawfee83.stowcraft.aquatic.prismarine;
import com.cawfee83.stowcraft.Stowcraft;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.geom.*;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.resources.ResourceLocation;
public final class PrismarineBricksChestModel {
    public static final ModelLayerLocation LAYER_LOCATION=new ModelLayerLocation(new ResourceLocation(Stowcraft.MODID,"prismarine_bricks_chest"),"main");
    private final ModelPart base,lid;
    public PrismarineBricksChestModel(ModelPart root){base=root.getChild("base");lid=root.getChild("lid");}
    public static LayerDefinition createBodyLayer(){
        MeshDefinition mesh=new MeshDefinition();PartDefinition root=mesh.getRoot();
        root.addOrReplaceChild("base",CubeListBuilder.create().texOffs(0, 0).addBox(-7.5F, -1.045F, -7.5F, 15.0F, 1F, 15.0F,new CubeDeformation(0F))
                .texOffs(62, 0).addBox(-6.95F, -1.82F, -7.05F, 14.0F, 1.0F, 14.0F,new CubeDeformation(0F))
                .texOffs(120, 0).addBox(-6.75F, -3.6F, -6.25F, 13.0F, 2.0F, 13.0F,new CubeDeformation(0F))
                .texOffs(174, 0).addBox(-6.5F, -9.75F, -6.55F, 13.0F, 7.0F, 2.0F,new CubeDeformation(0F))
                .texOffs(206, 0).addBox(-6.52F, -9.78F, 4.55F, 13.0F, 7.0F, 2.0F,new CubeDeformation(0F))
                .texOffs(0, 18).addBox(4.55F, -9.8F, -4.6F, 2.0F, 7F, 10.0F,new CubeDeformation(0F))
                .texOffs(26, 18).addBox(-6.55F, -9.82F, -4.58F, 2.0F, 7.0F, 10.0F,new CubeDeformation(0F))
                .texOffs(52, 18).addBox(-4.559F, -4.35F, -4.441F, 9.0F, 1F, 9.0F,new CubeDeformation(0F))
                .texOffs(90, 18).addBox(5.4F, -4.78F, -7.4F, 2.0F, 3.0F, 2.0F,new CubeDeformation(0F))
                .texOffs(100, 18).addBox(5.375F, -7.55F, -7.375F, 2.0F, 3.0F, 2.0F,new CubeDeformation(0F))
                .texOffs(110, 18).addBox(5.35F, -9.3F, -7.35F, 2.0F, 2F, 2.0F,new CubeDeformation(0F))
                .texOffs(120, 18).addBox(-7.4F, -4.797F, -7.4F, 2.0F, 3.0F, 2.0F,new CubeDeformation(0F))
                .texOffs(130, 18).addBox(-7.425F, -7.567F, -7.375F, 2.0F, 3.0F, 2.0F,new CubeDeformation(0F))
                .texOffs(140, 18).addBox(-7.45F, -9.317F, -7.35F, 2.0F, 2.0F, 2.0F,new CubeDeformation(0F))
                .texOffs(150, 18).addBox(5.4F, -4.814F, 5.409F, 2.0F, 3.0F, 2.0F,new CubeDeformation(0F))
                .texOffs(160, 18).addBox(5.375F, -7.584F, 5.425F, 2.0F, 3.0F, 2.0F,new CubeDeformation(0F))
                .texOffs(170, 18).addBox(5.35F, -9.334F, 5.45F, 2.0F, 2.0F, 2.0F,new CubeDeformation(0F))
                .texOffs(180, 18).addBox(-7.4F, -4.831F, 5.4F, 2.0F, 3F, 2.0F,new CubeDeformation(0F))
                .texOffs(190, 18).addBox(-7.425F, -7.601F, 5.425F, 2.0F, 3.0F, 2.0F,new CubeDeformation(0F))
                .texOffs(200, 18).addBox(-7.45F, -9.351F, 5.45F, 2.0F, 2F, 2.0F,new CubeDeformation(0F))
                .texOffs(210, 18).addBox(6.12F, -5.5F, -4.8F, 1.0F, 2.0F, 5.0F,new CubeDeformation(0F))
                .texOffs(224, 18).addBox(6.12F, -5.513F, 0.35F, 1.0F, 2.0F, 5.0F,new CubeDeformation(0F))
                .texOffs(238, 18).addBox(6.12F, -8.15F, -4.8F, 1.0F, 2.0F, 2.0F,new CubeDeformation(0F))
                .texOffs(0, 37).addBox(6.12F, -8.163F, -2.65F, 1.0F, 2.0F, 5.0F,new CubeDeformation(0F))
                .texOffs(14, 37).addBox(6.12F, -8.176F, 2.5F, 1.0F, 2.0F, 3.0F,new CubeDeformation(0F))
                .texOffs(24, 37).addBox(-7.12F, -5.5F, -4.8F, 1.0F, 2.0F, 5.0F,new CubeDeformation(0F))
                .texOffs(38, 37).addBox(-7.12F, -5.513F, 0.35F, 1.0F, 2.0F, 5.0F,new CubeDeformation(0F))
                .texOffs(52, 37).addBox(-7.12F, -8.15F, -4.8F, 1.0F, 2.0F, 2.0F,new CubeDeformation(0F))
                .texOffs(60, 37).addBox(-7.12F, -8.163F, -2.65F, 1.0F, 2.0F, 5.0F,new CubeDeformation(0F))
                .texOffs(74, 37).addBox(-7.12F, -8.176F, 2.5F, 1.0F, 2.0F, 3.0F,new CubeDeformation(0F))
                .texOffs(84, 37).addBox(0.0F, -5.5F, 6.12F, 5.0F, 2.0F, 1.0F,new CubeDeformation(0F))
                .texOffs(98, 37).addBox(-5.15F, -5.513F, 6.12F, 5.0F, 2.0F, 1.0F,new CubeDeformation(0F))
                .texOffs(112, 37).addBox(3.0F, -8.15F, 6.12F, 2.0F, 2.0F, 1.0F,new CubeDeformation(0F))
                .texOffs(120, 37).addBox(-2.15F, -8.163F, 6.12F, 5.0F, 2.0F, 1.0F,new CubeDeformation(0F))
                .texOffs(134, 37).addBox(-5.3F, -8.176F, 6.12F, 3.0F, 2.0F, 1.0F,new CubeDeformation(0F))
                .texOffs(144, 37).addBox(-4.5F, -7.1F, -7.72F, 9.0F, 3.0F, 1.0F,new CubeDeformation(0F))
                .texOffs(166, 37).addBox(-5.0F, -8.05F, -7.5F, 10.0F, 1F, 1.0F,new CubeDeformation(0F))
                .texOffs(190, 37).addBox(-5.0F, -4.2F, -7.48F, 10.0F, 1.0F, 1.0F,new CubeDeformation(0F))
                .texOffs(214, 37).addBox(4.3F, -7.0F, -7.49F, 1.0F, 3.0F, 1.0F,new CubeDeformation(0F))
                .texOffs(220, 37).addBox(-5.3F, -7.03F, -7.47F, 1.0F, 3.0F, 1.0F,new CubeDeformation(0F))
                .texOffs(226, 37).addBox(-6.4F, -9.65F, -7.15F, 13.0F, 1.0F, 1.0F,new CubeDeformation(0F))
                .texOffs(0, 46).addBox(-6.42F, -9.67F, 6.15F, 13.0F, 1.0F, 1.0F,new CubeDeformation(0F)),PartPose.offset(0.0F, 24.0F, 0.0F));
        root.addOrReplaceChild("lid",CubeListBuilder.create().texOffs(30, 46).addBox(-7.2F, -1.05F, -13.5F, 14.0F, 1.0F, 14.0F,new CubeDeformation(0F))
                .texOffs(88, 46).addBox(-7.6F, -2.85F, -14.1F, 15.0F, 2.0F, 15.0F,new CubeDeformation(0F))
                .texOffs(150, 46).addBox(-7.1F, -3.6F, -13.6F, 14.0F, 1.0F, 14.0F,new CubeDeformation(0F))
                .texOffs(208, 46).addBox(-6.3F, -4.33F, -12.4F, 12.0F, 1.0F, 12.0F,new CubeDeformation(0F))
                .texOffs(0, 65).addBox(0.6F, -5.1F, -12.3F, 5.0F, 1.0F, 5.0F,new CubeDeformation(0F))
                .texOffs(22, 65).addBox(-5.05F, -5.116F, -12.3F, 5.0F, 1.0F, 5.0F,new CubeDeformation(0F))
                .texOffs(44, 65).addBox(0.6F, -5.132F, -6.65F, 5.0F, 1.0F, 5.0F,new CubeDeformation(0F))
                .texOffs(66, 65).addBox(-5.05F, -5.148F, -6.65F, 5.0F, 1.0F, 5.0F,new CubeDeformation(0F))
                .texOffs(88, 65).addBox(-1.5F, -5.84F, -8.2F, 3.0F, 1.0F, 3.0F,new CubeDeformation(0F))
                .texOffs(102, 65).addBox(4.891F, -4.32F, -13.591F, 2.0F, 1.0F, 2.0F,new CubeDeformation(0F))
                .texOffs(112, 65).addBox(-6.9F, -4.338F, -13.591F, 2.0F, 1.0F, 2.0F,new CubeDeformation(0F))
                .texOffs(122, 65).addBox(4.891F, -4.356F, -1.8F, 2.0F, 1.0F, 2.0F,new CubeDeformation(0F))
                .texOffs(132, 65).addBox(-6.9F, -4.374F, -1.8F, 2.0F, 1.0F, 2.0F,new CubeDeformation(0F)),PartPose.offset(0.0F, 14.02F, 6.7F));
        return LayerDefinition.create(mesh,256,128);
    }
    public void setOpenness(float t){lid.xRot=-(1F-(float)Math.pow(1F-t,3))*(float)Math.toRadians(85);}
    public void render(PoseStack pose,VertexConsumer v,int light,int overlay){base.render(pose,v,light,overlay);lid.render(pose,v,light,overlay);}
}
