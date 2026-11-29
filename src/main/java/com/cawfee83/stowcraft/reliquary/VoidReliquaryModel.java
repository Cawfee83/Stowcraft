package com.cawfee83.stowcraft.reliquary;

import com.cawfee83.stowcraft.Stowcraft;

import com.mojang.blaze3d.vertex.*;
import net.minecraft.client.model.geom.*;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.resources.ResourceLocation;
public final class VoidReliquaryModel {
	// This layer location should be baked with EntityRendererProvider.Context in the entity renderer and passed into this model's constructor
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation(Stowcraft.MODID, "void_reliquary"), "main");
	private final ModelPart base;
    private final ModelPart runes;
	private final ModelPart lid;
	private final ModelPart crown_front_left;
	private final ModelPart crown_front_right;
	private final ModelPart crown_back_left;
	private final ModelPart crown_back_right;

	public VoidReliquaryModel(ModelPart root) {
		this.base = root.getChild("base");
        this.runes = root.getChild("runes");
		this.lid = root.getChild("lid");
		this.crown_front_left = this.lid.getChild("crown_front_left");
		this.crown_front_right = this.lid.getChild("crown_front_right");
		this.crown_back_left = this.lid.getChild("crown_back_left");
		this.crown_back_right = this.lid.getChild("crown_back_right");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition base = partdefinition.addOrReplaceChild("base", CubeListBuilder.create().texOffs(0, 0).addBox(-7.0F, -2.0F, -7.0F, 14.0F, 2.0F, 14.0F, new CubeDeformation(-0.05F))
		.texOffs(56, 0).addBox(-6.0F, -2.9F, -6.0F, 12.0F, 1.0F, 12.0F, new CubeDeformation(0.0F))
		.texOffs(0, 32).addBox(-8.0F, -14.0F, -8.0F, 3.0F, 13.0F, 3.0F, new CubeDeformation(-0.05F))
		.texOffs(0, 32).addBox(-8.0F, -14.0F, 5.0F, 3.0F, 13.0F, 3.0F, new CubeDeformation(-0.05F))
		.texOffs(0, 32).addBox(5.0F, -14.0F, 5.0F, 3.0F, 13.0F, 3.0F, new CubeDeformation(-0.05F))
		.texOffs(0, 32).addBox(5.0F, -14.0F, -8.0F, 3.0F, 13.0F, 3.0F, new CubeDeformation(-0.05F))
		.texOffs(12, 32).addBox(-6.0F, -12.9F, -6.0F, 12.0F, 10.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(12, 32).addBox(-6.0F, -12.9F, 5.0F, 12.0F, 10.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(38, 32).addBox(-6.0F, -12.9F, -5.0F, 1.0F, 10.0F, 10.0F, new CubeDeformation(0.0F))
		.texOffs(38, 32).addBox(5.0F, -12.9F, -5.0F, 1.0F, 10.0F, 10.0F, new CubeDeformation(0.0F))
		.texOffs(64, 32).addBox(-8.0F, -12.5F, -8.0F, 3.0F, 2.0F, 3.0F, new CubeDeformation(-0.01F))
		.texOffs(64, 32).addBox(-8.0F, -12.5F, 5.0F, 3.0F, 2.0F, 3.0F, new CubeDeformation(-0.01F))
		.texOffs(64, 32).addBox(5.0F, -12.5F, 5.0F, 3.0F, 2.0F, 3.0F, new CubeDeformation(-0.01F))
		.texOffs(64, 32).addBox(5.0F, -12.5F, -8.0F, 3.0F, 2.0F, 3.0F, new CubeDeformation(-0.01F))
		.texOffs(76, 32).addBox(-8.0F, -4.0F, -8.0F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(76, 32).addBox(-8.0F, -4.0F, 5.0F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(76, 32).addBox(5.0F, -4.0F, 5.0F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(76, 32).addBox(5.0F, -4.0F, -8.0F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(88, 32).addBox(-4.0F, -5.5F, -6.25F, 8.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 24.0F, 0.0F));
        partdefinition.addOrReplaceChild("runes", CubeListBuilder.create()
		.texOffs(0, 64).addBox(-3.0F, -12.0F, -6.01F, 6.0F, 6.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(0, 64).addBox(-3.0F, -12.0F, 5.01F, 6.0F, 6.0F, 1.0F, new CubeDeformation(0.0F))
		, PartPose.offset(0.0F, 24.0F, 0.0F));

		PartDefinition runeRoot = partdefinition.getChild("runes");
        runeRoot.addOrReplaceChild("left_rune", CubeListBuilder.create().texOffs(0, 64).addBox(-3F,-12F,-6.01F,6F,6F,1F), PartPose.offsetAndRotation(0F,0F,0F,(float)0,(float)Math.PI/2F,0F));
        runeRoot.addOrReplaceChild("right_rune", CubeListBuilder.create().texOffs(0, 64).addBox(-3F,-12F,-6.01F,6F,6F,1F), PartPose.offsetAndRotation(0F,0F,0F,0F,-(float)Math.PI/2F,0F));
        PartDefinition lid = partdefinition.addOrReplaceChild("lid", CubeListBuilder.create(), PartPose.offset(0.0F, 24.0F, 0.0F));

		PartDefinition crown_front_left = lid.addOrReplaceChild("crown_front_left", CubeListBuilder.create().texOffs(32, 64).addBox(-3.5F, -1.45F, -3.5F, 7.0F, 3.0F, 7.0F, new CubeDeformation(-0.05F))
		.texOffs(64, 64).addBox(-2.0F, -2.0F, -3.0F, 5.0F, 1.0F, 5.0F, new CubeDeformation(-0.05F)), PartPose.offset(-3.5F, -14.0F, -3.5F));

		PartDefinition crown_front_right = lid.addOrReplaceChild("crown_front_right", CubeListBuilder.create().texOffs(32, 64).addBox(-3.5F, -1.45F, -3.5F, 7.0F, 3.0F, 7.0F, new CubeDeformation(-0.05F))
		.texOffs(64, 64).addBox(-3.0F, -2.0F, -3.0F, 5.0F, 1.0F, 5.0F, new CubeDeformation(-0.05F)), PartPose.offset(3.5F, -14.0F, -3.5F));

		PartDefinition crown_back_left = lid.addOrReplaceChild("crown_back_left", CubeListBuilder.create().texOffs(32, 64).addBox(-3.5F, -1.45F, -3.5F, 7.0F, 3.0F, 7.0F, new CubeDeformation(-0.05F))
		.texOffs(64, 64).addBox(-2.0F, -2.0F, -2.0F, 5.0F, 1.0F, 5.0F, new CubeDeformation(-0.05F)), PartPose.offset(-3.5F, -14.0F, 3.5F));

		PartDefinition crown_back_right = lid.addOrReplaceChild("crown_back_right", CubeListBuilder.create().texOffs(32, 64).addBox(-3.5F, -1.45F, -3.5F, 7.0F, 3.0F, 7.0F, new CubeDeformation(-0.05F))
		.texOffs(64, 64).addBox(-3.0F, -2.0F, -2.0F, 5.0F, 1.0F, 5.0F, new CubeDeformation(-0.05F)), PartPose.offset(3.5F, -14.0F, 3.5F));

		return LayerDefinition.create(meshdefinition, 128, 128);
	}


 public void setOpenness(float openness) { float e=openness*openness*(3F-2F*openness); move(crown_front_left,-1,-1,e); move(crown_front_right,1,-1,e); move(crown_back_left,-1,1,e); move(crown_back_right,1,1,e); }
 private static void move(ModelPart part,int x,int z,float e) { part.x=x*(3.5F+3F*e); part.z=z*(3.5F+3F*e); part.y=-14F-3F*e; }
 public void renderRunes(PoseStack pose, VertexConsumer consumer, int light, int overlay) { runes.render(pose, consumer, light, overlay); }
 public void render(PoseStack pose, VertexConsumer consumer,int light,int overlay) { base.render(pose,consumer,light,overlay); lid.render(pose,consumer,light,overlay); }
}
