package net.riley.riley_mod.entity.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.riley.riley_mod.RileyMod;
import net.riley.riley_mod.entity.custom.AugmentationStationTableEntity;
//todo make slim version for player model
public class AugmentationStationTableRenderer extends EntityRenderer<AugmentationStationTableEntity> {
    private static final ResourceLocation TABLE_TEXTURE =
            ResourceLocation.fromNamespaceAndPath(RileyMod.MODID, "textures/entity/augmentation_station_table.png");

    private final AugmentationStationTableModel<AugmentationStationTableEntity> model;
    private final PlayerTableModel<AugmentationStationTableEntity> playerModel;

    public AugmentationStationTableRenderer(EntityRendererProvider.Context context) {
        super(context);
        this.model = new AugmentationStationTableModel<>(
                context.bakeLayer(RileyModModelLayers.AUGMENTATION_STATION_TABLE_LAYER)
        );
        this.playerModel = new PlayerTableModel<>(
                context.bakeLayer(RileyModModelLayers.PLAYER_TABLE_LAYER)
        );
    }

    @Override
    public void render(AugmentationStationTableEntity entity, float entityYaw, float partialTick, PoseStack poseStack, MultiBufferSource buffer, int packedLight) {
        poseStack.pushPose();

        poseStack.mulPose(Axis.YP.rotationDegrees(180.0F - entityYaw));
        poseStack.scale(-1.0F, -1.0F, 1.0F);
        poseStack.translate(0.0F, -1.5F, 0.0F);

        float ageInTicks = entity.tickCount + partialTick;

        this.model.setupAnim(entity, 0.0F, 0.0F, ageInTicks, 0.0F, 0.0F);

        VertexConsumer tableConsumer = buffer.getBuffer(RenderType.entityCutout(this.getTextureLocation(entity)));
        this.model.renderToBuffer(
                poseStack,
                tableConsumer,
                packedLight,
                OverlayTexture.NO_OVERLAY,
                1.0F,
                1.0F,
                1.0F,
                1.0F
        );

        Entity passenger = entity.getFirstPassenger();


        if (passenger instanceof AbstractClientPlayer rider) {
            float riderHeadYaw = Mth.rotLerp(partialTick, rider.yHeadRotO, rider.getYHeadRot());
            float riderPitch = Mth.lerp(partialTick, rider.xRotO, rider.getXRot());
            float relativeHeadYaw = Mth.wrapDegrees(riderHeadYaw - entityYaw);

            this.playerModel.setupAnim(entity, 0.0F, 0.0F, ageInTicks, relativeHeadYaw, riderPitch);

            Minecraft minecraft = Minecraft.getInstance();
            boolean hideHead = minecraft.cameraEntity == rider && minecraft.options.getCameraType().isFirstPerson();

            this.playerModel.setHeadVisible(!hideHead);

            VertexConsumer playerConsumer = buffer.getBuffer(RenderType.entityCutout(rider.getSkinTextureLocation()));
            this.playerModel.renderToBuffer(
                    poseStack,
                    playerConsumer,
                    packedLight,
                    OverlayTexture.NO_OVERLAY,
                    1.0F,
                    1.0F,
                    1.0F,
                    1.0F
            );

            this.playerModel.setHeadVisible(true);
        }

        poseStack.popPose();

        super.render(entity, entityYaw, partialTick, poseStack, buffer, packedLight);
    }

    @Override
    public ResourceLocation getTextureLocation(AugmentationStationTableEntity entity) {
        return TABLE_TEXTURE;
    }
}