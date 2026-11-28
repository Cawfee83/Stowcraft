// Made with Blockbench 5.2.2
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports


public class void_reliquary<T extends Entity> extends EntityModel<T> {
	// This layer location should be baked with EntityRendererProvider.Context in the entity renderer and passed into this model's constructor
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation("modid", "void_reliquary"), "main");
	private final ModelPart base;
	private final ModelPart lid;
	private final ModelPart crown_front_left;
	private final ModelPart crown_front_right;
	private final ModelPart crown_back_left;
	private final ModelPart crown_back_right;

	public void_reliquary(ModelPart root) {
		this.base = root.getChild("base");
		this.lid = root.getChild("lid");
		this.crown_front_left = this.lid.getChild("crown_front_left");
		this.crown_front_right = this.lid.getChild("crown_front_right");
		this.crown_back_left = this.lid.getChild("crown_back_left");
		this.crown_back_right = this.lid.getChild("crown_back_right");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition base = partdefinition.addOrReplaceChild("base", CubeListBuilder.create().texOffs(-24, -12).addBox(-7.0F, -2.0F, -7.0F, 14.0F, 2.0F, 14.0F, new CubeDeformation(-0.05F))
		.texOffs(-20, -10).addBox(-6.0F, -2.9F, -6.0F, 12.0F, 1.0F, 12.0F, new CubeDeformation(0.0F))
		.texOffs(-2, -1).addBox(-8.0F, -14.0F, -8.0F, 3.0F, 13.0F, 3.0F, new CubeDeformation(-0.05F))
		.texOffs(-2, -1).addBox(-8.0F, -14.0F, 5.0F, 3.0F, 13.0F, 3.0F, new CubeDeformation(-0.05F))
		.texOffs(-2, -1).addBox(5.0F, -14.0F, 5.0F, 3.0F, 13.0F, 3.0F, new CubeDeformation(-0.05F))
		.texOffs(-2, -1).addBox(5.0F, -14.0F, -8.0F, 3.0F, 13.0F, 3.0F, new CubeDeformation(-0.05F))
		.texOffs(-9, 1).addBox(-6.0F, -12.9F, -6.0F, 12.0F, 10.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(-9, 1).addBox(-6.0F, -12.9F, 5.0F, 12.0F, 10.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(-7, -8).addBox(-6.0F, -12.9F, -5.0F, 1.0F, 10.0F, 10.0F, new CubeDeformation(0.0F))
		.texOffs(-7, -8).addBox(5.0F, -12.9F, -5.0F, 1.0F, 10.0F, 10.0F, new CubeDeformation(0.0F))
		.texOffs(-2, -1).addBox(-8.0F, -12.5F, -8.0F, 3.0F, 2.0F, 3.0F, new CubeDeformation(-0.01F))
		.texOffs(-2, -1).addBox(-8.0F, -12.5F, 5.0F, 3.0F, 2.0F, 3.0F, new CubeDeformation(-0.01F))
		.texOffs(-2, -1).addBox(5.0F, -12.5F, 5.0F, 3.0F, 2.0F, 3.0F, new CubeDeformation(-0.01F))
		.texOffs(-2, -1).addBox(5.0F, -12.5F, -8.0F, 3.0F, 2.0F, 3.0F, new CubeDeformation(-0.01F))
		.texOffs(-2, -1).addBox(-8.0F, -4.0F, -8.0F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(-2, -1).addBox(-8.0F, -4.0F, 5.0F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(-2, -1).addBox(5.0F, -4.0F, 5.0F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(-2, -1).addBox(5.0F, -4.0F, -8.0F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(-5, 1).addBox(-4.0F, -5.5F, -6.25F, 8.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(-3, 1).addBox(-3.0F, -12.0F, -6.15F, 6.0F, 6.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(-3, 1).addBox(-3.0F, -12.0F, 5.15F, 6.0F, 6.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(-3, -4).addBox(-6.15F, -12.0F, -3.0F, 1.0F, 6.0F, 6.0F, new CubeDeformation(0.0F))
		.texOffs(-3, -4).addBox(5.15F, -12.0F, -3.0F, 1.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 24.0F, 0.0F));

		PartDefinition lid = partdefinition.addOrReplaceChild("lid", CubeListBuilder.create(), PartPose.offset(0.0F, 24.0F, 0.0F));

		PartDefinition crown_front_left = lid.addOrReplaceChild("crown_front_left", CubeListBuilder.create().texOffs(-10, -5).addBox(-3.5F, -1.45F, -3.5F, 7.0F, 3.0F, 7.0F, new CubeDeformation(-0.05F))
		.texOffs(-6, -3).addBox(-2.0F, -2.4F, -3.0F, 5.0F, 1.0F, 5.0F, new CubeDeformation(-0.05F)), PartPose.offset(-3.5F, -14.0F, -3.5F));

		PartDefinition crown_front_right = lid.addOrReplaceChild("crown_front_right", CubeListBuilder.create().texOffs(-10, -5).addBox(-3.5F, -1.45F, -3.5F, 7.0F, 3.0F, 7.0F, new CubeDeformation(-0.05F))
		.texOffs(-6, -3).addBox(-3.0F, -2.4F, -3.0F, 5.0F, 1.0F, 5.0F, new CubeDeformation(-0.05F)), PartPose.offset(3.5F, -14.0F, -3.5F));

		PartDefinition crown_back_left = lid.addOrReplaceChild("crown_back_left", CubeListBuilder.create().texOffs(-10, -5).addBox(-3.5F, -1.45F, -3.5F, 7.0F, 3.0F, 7.0F, new CubeDeformation(-0.05F))
		.texOffs(-6, -3).addBox(-2.0F, -2.4F, -2.0F, 5.0F, 1.0F, 5.0F, new CubeDeformation(-0.05F)), PartPose.offset(-3.5F, -14.0F, 3.5F));

		PartDefinition crown_back_right = lid.addOrReplaceChild("crown_back_right", CubeListBuilder.create().texOffs(-10, -5).addBox(-3.5F, -1.45F, -3.5F, 7.0F, 3.0F, 7.0F, new CubeDeformation(-0.05F))
		.texOffs(-6, -3).addBox(-3.0F, -2.4F, -2.0F, 5.0F, 1.0F, 5.0F, new CubeDeformation(-0.05F)), PartPose.offset(3.5F, -14.0F, 3.5F));

		return LayerDefinition.create(meshdefinition, 128, 128);
	}

	@Override
	public void setupAnim(Entity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {

	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		base.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
		lid.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}
}