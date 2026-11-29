// Made with Blockbench 5.2.3
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports


public class wool_chest<T extends Entity> extends EntityModel<T> {
	// This layer location should be baked with EntityRendererProvider.Context in the entity renderer and passed into this model's constructor
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation("modid", "wool_chest"), "main");
	private final ModelPart base;
	private final ModelPart lid;

	public wool_chest(ModelPart root) {
		this.base = root.getChild("base");
		this.lid = root.getChild("lid");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition base = partdefinition.addOrReplaceChild("base", CubeListBuilder.create().texOffs(0, 0).addBox(-7.0F, -2.0F, -7.0F, 14.0F, 2.0F, 14.0F, new CubeDeformation(0.0F))
		.texOffs(0, 16).addBox(-7.0F, -12.0F, -7.0F, 14.0F, 10.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(32, 16).addBox(-7.0F, -12.0F, 5.0F, 14.0F, 10.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(0, 28).addBox(-7.0F, -12.0F, -5.0F, 2.0F, 10.0F, 10.0F, new CubeDeformation(0.0F))
		.texOffs(24, 28).addBox(5.0F, -12.0F, -5.0F, 2.0F, 10.0F, 10.0F, new CubeDeformation(0.0F))
		.texOffs(64, 0).addBox(6.0F, -12.0F, -7.0F, 1.0F, 12.0F, 1.0F, new CubeDeformation(0.12F))
		.texOffs(68, 0).addBox(-7.0F, -12.0F, -7.0F, 1.0F, 12.0F, 1.0F, new CubeDeformation(0.12F))
		.texOffs(72, 0).addBox(6.0F, -12.0F, 6.0F, 1.0F, 12.0F, 1.0F, new CubeDeformation(0.12F))
		.texOffs(76, 0).addBox(-7.0F, -12.0F, 6.0F, 1.0F, 12.0F, 1.0F, new CubeDeformation(0.12F))
		.texOffs(64, 60).addBox(-3.0F, -6.0F, -8.0F, 6.0F, 2.0F, 1.0F, new CubeDeformation(-0.15F))
		.texOffs(80, 60).addBox(4.0F, -10.0F, -8.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.12F))
		.texOffs(84, 60).addBox(-5.0F, -10.0F, -8.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.12F))
		.texOffs(64, 80).addBox(6.1F, -7.5F, -2.0F, 1.0F, 3.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(78, 80).addBox(-7.1F, -7.5F, -2.0F, 1.0F, 3.0F, 4.0F, new CubeDeformation(0.0F))
		.texOffs(92, 80).addBox(-2.0F, -7.5F, 6.1F, 4.0F, 3.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(0, 100).addBox(-7.18F, -5.0F, -5.0F, 1.0F, 3.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(32, 100).addBox(-7.38F, -4.5F, -4.5F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(0, 100).addBox(-7.18F, -5.3F, 2.0F, 1.0F, 3.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(32, 100).addBox(-7.38F, -4.8F, 2.5F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(0, 100).addBox(-7.18F, -10.9F, -5.2F, 1.0F, 3.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(32, 100).addBox(-7.38F, -10.4F, -4.7F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(0, 100).addBox(-7.18F, -10.7F, 2.2F, 1.0F, 3.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(32, 100).addBox(-7.38F, -10.2F, 2.7F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(0, 100).addBox(-7.18F, -11.5F, -1.5F, 1.0F, 3.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(32, 100).addBox(-7.38F, -11.0F, -1.0F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(0, 100).addBox(6.18F, -5.0F, -5.0F, 1.0F, 3.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(32, 100).addBox(6.38F, -4.5F, -4.5F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(0, 100).addBox(6.18F, -5.3F, 2.0F, 1.0F, 3.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(32, 100).addBox(6.38F, -4.8F, 2.5F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(0, 100).addBox(6.18F, -10.9F, -5.2F, 1.0F, 3.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(32, 100).addBox(6.38F, -10.4F, -4.7F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(0, 100).addBox(6.18F, -10.7F, 2.2F, 1.0F, 3.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(32, 100).addBox(6.38F, -10.2F, 2.7F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(0, 100).addBox(6.18F, -11.5F, -1.5F, 1.0F, 3.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(32, 100).addBox(6.38F, -11.0F, -1.0F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(16, 100).addBox(2.0F, -5.0F, 6.18F, 3.0F, 3.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(48, 100).addBox(2.5F, -4.5F, 6.38F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(16, 100).addBox(-5.0F, -5.3F, 6.18F, 3.0F, 3.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(48, 100).addBox(-4.5F, -4.8F, 6.38F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(16, 100).addBox(2.2F, -10.9F, 6.18F, 3.0F, 3.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(48, 100).addBox(2.7F, -10.4F, 6.38F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(16, 100).addBox(-5.2F, -10.7F, 6.18F, 3.0F, 3.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(48, 100).addBox(-4.7F, -10.2F, 6.38F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(16, 100).addBox(-1.5F, -11.5F, 6.18F, 3.0F, 3.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(48, 100).addBox(-1.0F, -11.0F, 6.38F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(16, 100).addBox(0.3F, -11.0F, -7.18F, 3.0F, 3.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(48, 100).addBox(0.8F, -10.5F, -7.38F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(16, 100).addBox(-3.3F, -10.6F, -7.18F, 3.0F, 3.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(48, 100).addBox(-2.8F, -10.1F, -7.38F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(16, 100).addBox(1.0F, -4.3F, -7.18F, 3.0F, 3.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(48, 100).addBox(1.5F, -3.8F, -7.38F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(16, 100).addBox(-3.9F, -4.4F, -7.18F, 3.0F, 3.0F, 1.0F, new CubeDeformation(0.0F))
		.texOffs(48, 100).addBox(-3.4F, -3.9F, -7.38F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 24.0F, 0.0F));

		PartDefinition lid = partdefinition.addOrReplaceChild("lid", CubeListBuilder.create().texOffs(0, 48).addBox(-7.0F, -3.0F, -14.0F, 14.0F, 3.0F, 14.0F, new CubeDeformation(0.15F))
		.texOffs(64, 16).addBox(4.0F, -4.0F, -14.0F, 1.0F, 1.0F, 14.0F, new CubeDeformation(0.0F))
		.texOffs(64, 48).addBox(4.0F, 0.0F, -15.0F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.01F))
		.texOffs(94, 16).addBox(-5.0F, -4.0F, -14.0F, 1.0F, 1.0F, 14.0F, new CubeDeformation(0.0F))
		.texOffs(68, 48).addBox(-5.0F, 0.0F, -15.0F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.01F))
		.texOffs(64, 48).addBox(4.0F, -4.0F, -15.0F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.01F))
		.texOffs(68, 48).addBox(-5.0F, -4.0F, -15.0F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.01F))
		.texOffs(32, 100).addBox(0.3F, -3.42F, -12.9F, 3.0F, 1.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(80, 100).addBox(0.8F, -3.78F, -12.4F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(32, 100).addBox(-3.2F, -3.42F, -12.3F, 3.0F, 1.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(80, 100).addBox(-2.7F, -3.78F, -11.8F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(32, 100).addBox(0.1F, -3.42F, -8.4F, 3.0F, 1.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(80, 100).addBox(0.6F, -3.78F, -7.9F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(32, 100).addBox(-3.3F, -3.42F, -7.7F, 3.0F, 1.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(80, 100).addBox(-2.8F, -3.78F, -7.2F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(32, 100).addBox(0.0F, -3.42F, -4.4F, 3.0F, 1.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(80, 100).addBox(0.5F, -3.78F, -3.9F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
		.texOffs(32, 100).addBox(-3.2F, -3.42F, -4.0F, 3.0F, 1.0F, 3.0F, new CubeDeformation(0.0F))
		.texOffs(80, 100).addBox(-2.7F, -3.78F, -3.5F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 12.0F, 7.0F));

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