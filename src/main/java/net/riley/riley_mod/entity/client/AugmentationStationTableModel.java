package net.riley.riley_mod.entity.client;// Made with Blockbench 5.2.2
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports


import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import net.riley.riley_mod.entity.animations.AugmentationStationAnimationDefinitions;
import net.riley.riley_mod.entity.custom.AugmentationStationTableEntity;

public class AugmentationStationTableModel<T extends Entity> extends HierarchicalModel<T> {
	// This layer location should be baked with EntityRendererProvider.Context in the entity renderer and passed into this model's constructor
	public static final ModelLayerLocation LAYER_LOCATION = RileyModModelLayers.AUGMENTATION_STATION_TABLE_LAYER;
	private final ModelPart base;
	private final ModelPart chair;
	private final ModelPart arm;
	private final ModelPart arm_2;
	private final ModelPart arm_3;
	private final ModelPart needle_base;
	private final ModelPart needle;

	public AugmentationStationTableModel(ModelPart root) {
		this.base = root.getChild("base");
		this.chair = this.base.getChild("chair");
		this.arm = this.base.getChild("arm");
		this.arm_2 = this.arm.getChild("arm_2");
		this.arm_3 = this.arm_2.getChild("arm_3");
		this.needle_base = this.arm_3.getChild("needle_base");
		this.needle = this.needle_base.getChild("needle");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition base = partdefinition.addOrReplaceChild("base", CubeListBuilder.create().texOffs(0, 41).addBox(-11.0F, -1.1F, -11.0F, 22.0F, 1.0F, 22.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 24.0F, 0.0F));

		PartDefinition chair = base.addOrReplaceChild("chair", CubeListBuilder.create().texOffs(88, 41).addBox(-6.0F, -12.0F, -6.0F, 12.0F, 11.0F, 12.0F, new CubeDeformation(0.0F))
		.texOffs(0, 0).addBox(-10.0F, -14.0F, -19.0F, 20.0F, 3.0F, 38.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition arm = base.addOrReplaceChild("arm", CubeListBuilder.create().texOffs(0, 64).addBox(-3.0F, -1.0F, 4.0F, 6.0F, 4.0F, 26.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -7.0F, 0.0F));

		PartDefinition arm_2 = arm.addOrReplaceChild("arm_2", CubeListBuilder.create().texOffs(64, 93).addBox(-3.0F, -25.0F, -3.0F, 6.0F, 25.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -1.0F, 27.0F));

		PartDefinition arm_3 = arm_2.addOrReplaceChild("arm_3", CubeListBuilder.create().texOffs(64, 64).addBox(-2.0F, -1.0F, -27.0F, 4.0F, 2.0F, 27.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -24.0F, -3.0F));

		PartDefinition needle_base = arm_3.addOrReplaceChild("needle_base", CubeListBuilder.create().texOffs(88, 93).addBox(-3.0F, 0.0F, -3.0F, 6.0F, 2.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 1.0F, -24.0F));

		PartDefinition needle = needle_base.addOrReplaceChild("needle", CubeListBuilder.create().texOffs(0, 94).addBox(-0.5F, 0.0F, -1.0F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 2.0F, 0.5F));

		return LayerDefinition.create(meshdefinition, 256, 256);
	}

	@Override
	public void setupAnim(Entity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
		this.root().getAllParts().forEach(ModelPart::resetPose);

		if (entity instanceof AugmentationStationTableEntity station) {
			this.animate(station.foldedIdleAnimationState, AugmentationStationAnimationDefinitions.folded_idle, ageInTicks, 1.0F);
			this.animate(station.unfoldArmAnimationState, AugmentationStationAnimationDefinitions.unfold_arm, ageInTicks, 1.0F);
			this.animate(station.occupiedIdleAnimationState, AugmentationStationAnimationDefinitions.occupied_idle, ageInTicks, 1.0F);
			this.animate(station.scanAnimationState, AugmentationStationAnimationDefinitions.scan, ageInTicks, 1.0F);
			this.animate(station.stabAnimationState, AugmentationStationAnimationDefinitions.stab, ageInTicks, 1.0F);
			this.animate(station.foldArmAnimationState, AugmentationStationAnimationDefinitions.fold_arm, ageInTicks, 1.0F);
		}
	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		base.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}

	@Override
	public ModelPart root() {
		return base;
	}
}