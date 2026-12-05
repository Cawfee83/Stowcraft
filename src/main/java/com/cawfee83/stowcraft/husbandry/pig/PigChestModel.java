package com.cawfee83.stowcraft.husbandry.pig;

import com.cawfee83.stowcraft.Stowcraft;


import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.resources.ResourceLocation;

public final class PigChestModel {
    public static final ModelLayerLocation LAYER_LOCATION =
            new ModelLayerLocation(new ResourceLocation(Stowcraft.MODID, "pig_chest"), "main");
    private final ModelPart base;
    private final ModelPart lid;
    private final ModelPart tail;

    public PigChestModel(ModelPart root) {
        base = root.getChild("base");
        lid = root.getChild("lid"); tail = base.getChild("tail");
    }

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition base = partdefinition.addOrReplaceChild("base", CubeListBuilder.create().texOffs(0, 128).addBox(3.0F, -3.0F, -5.0F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(12, 128).addBox(3.0F, -3.0F, 2.0F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(24, 128).addBox(-6.0F, -3.0F, -5.0F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(36, 128).addBox(-6.0F, -3.0F, 2.0F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(48, 128).addBox(-7.0F, -4.0F, -6.0F, 14.0F, 1.0F, 12.0F, new CubeDeformation(0.0F))
		.texOffs(100, 128).addBox(-7.0F, -11.0F, -6.0F, 14.0F, 7.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(130, 128).addBox(-7.0F, -11.0F, 5.0F, 14.0F, 7.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(160, 128).addBox(6.0F, -11.0F, -5.0F, 1.0F, 7.0F, 10.0F, new CubeDeformation(0.0F))
		.texOffs(182, 128).addBox(-7.0F, -11.0F, -5.0F, 1.0F, 7.0F, 10.0F, new CubeDeformation(0.0F))
		
		
		
		
		
		.texOffs(64, 60).addBox(-3.0F, -6.0F, -7.0F, 6.0F, 2.0F, 1.0F, new CubeDeformation(-0.15F)), PartPose.offset(0.0F, 24.0F, 0.0F));

		PartDefinition lid = partdefinition.addOrReplaceChild("lid", CubeListBuilder.create().texOffs(204, 128).addBox(-7.0F, -3.0F, -12.0F, 14.0F, 3.0F, 12.0F, new CubeDeformation(0.0F))
		.texOffs(0, 145).addBox(-3.0F, -1.0F, -14.0F, 6.0F, 3.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(16, 145).addBox(3.0F, -2.0F, -12.15F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(22, 145).addBox(3.0F, -5.0F, -11.0F, 2.0F, 2.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(32, 145).addBox(3.5F, -4.5F, -11.1F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(36, 145).addBox(-5.0F, -2.0F, -12.15F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(42, 145).addBox(-5.0F, -5.0F, -11.0F, 2.0F, 2.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(52, 145).addBox(-4.5F, -4.5F, -11.1F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 13.0F, 6.0F));

		        base.addOrReplaceChild("tail", CubeListBuilder.create().texOffs(56, 145).addBox(-0.5F,-0.5F,0F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(62, 145).addBox(-1.5F,-0.5F,1F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(70, 145).addBox(-1.5F,-3.5F,1F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(74, 145).addBox(-0.5F,-3.5F,1F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
                .texOffs(80, 145).addBox(0.5F,-2.5F,1F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(0F, -6.5F, 6F));
        return LayerDefinition.create(meshdefinition, 256, 256);
	}


    public void setAnimation(float open, double time) {
        float openness = 1.0F - (float)Math.pow(1.0F - open, 3);
        lid.xRot = -openness * (float)(Math.PI / 2);
        tail.yRot=.38F*(float)Math.sin(time*.42D)*open;
    }

    public void render(PoseStack pose, VertexConsumer consumer, int light, int overlay) {
        base.render(pose, consumer, light, overlay);
        lid.render(pose, consumer, light, overlay);
    }
}
