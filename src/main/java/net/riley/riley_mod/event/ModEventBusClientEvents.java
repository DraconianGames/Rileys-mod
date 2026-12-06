package net.riley.riley_mod.event;

import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.riley.riley_mod.RileyMod;
import net.riley.riley_mod.entity.client.*;
import net.riley.riley_mod.entity.custom.MechaRexEntity;

@Mod.EventBusSubscriber(modid = RileyMod.MODID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class ModEventBusClientEvents {
@SubscribeEvent
    public static void registerLayer(EntityRenderersEvent.RegisterLayerDefinitions event)
    {
        event.registerLayerDefinition(RileyModModelLayers.TOOTHFAIRY_LAYER, ToothFairyModel::createBodyLayer);
        event.registerLayerDefinition(RileyModModelLayers.SUNLESS_CRAB_LAYER, SunlessCrabModel::createBodyLayer);
        event.registerLayerDefinition(RileyModModelLayers.RAPTER_LAYER, RapterModel::createBodyLayer);
        event.registerLayerDefinition(RileyModModelLayers.NIGHT_TERROR_LAYER, NightTerrorModel::createBodyLayer);
        event.registerLayerDefinition(RileyModModelLayers.WHALE_HUNTER_LAYER, WhaleHunterModel::createBodyLayer);
        event.registerLayerDefinition(RileyModModelLayers.FROST_HOPPER_LAYER, FrostHopperModel::createBodyLayer);
        event.registerLayerDefinition(RileyModModelLayers.BONEFAIRY_LAYER, BoneFairyModel::createBodyLayer);
        event.registerLayerDefinition(RileyModModelLayers.SKELETONFAIRY_LAYER, SkeletonFairyModel::createBodyLayer);
        event.registerLayerDefinition(RileyModModelLayers.SKULL_FAIRY_LAYER, SkullFairyModel::createBodyLayer);
        event.registerLayerDefinition(RileyModModelLayers.BISON_LAYER, BisonModel::createBodyLayer);
        event.registerLayerDefinition(RileyModModelLayers.MECHAREXBOMB_LAYER, MechaRex_Bomb_Model::createBodyLayer);
        event.registerLayerDefinition(RileyModModelLayers.MECHAREX_LAYER, MechaRexModel::createBodyLayer);
        event.registerLayerDefinition(RileyModModelLayers.MECHA_TERROR_LAYER, MechaTerrorModel::createBodyLayer);
        event.registerLayerDefinition(RileyModModelLayers.TRISON_LAYER, TrisonModel::createBodyLayer);
        event.registerLayerDefinition(RileyModModelLayers.TRISON_CART_LAYER, TrisonCartModel::createBodyLayer);
        event.registerLayerDefinition(RileyModModelLayers.TEST_LAYER, TestModel::createBodyLayer);
        event.registerLayerDefinition(RileyModModelLayers.MECHA_PARASITE_LAYER, MechaParasiteModel::createBodyLayer);
        event.registerLayerDefinition(RileyModModelLayers.PARASITE_CARRIER_LAYER, ParasiteCarrierModel::createBodyLayer);
        event.registerLayerDefinition(RileyModModelLayers.TRUCK_LAYER, TruckModel::createBodyLayer);
        event.registerLayerDefinition(RileyModModelLayers.TRUCK_WRECKER_UPGRADE_LAYER, TruckWreckerUpgrade::createBodyLayer);
        event.registerLayerDefinition(RileyModModelLayers.TRUCK_CARGO_UPGRADE_LAYER, TruckCargoUpgrade::createBodyLayer);
        event.registerLayerDefinition(RileyModModelLayers.TRUCK_ARMOR_UPGRADE_LAYER, TruckArmorUpgrade::createBodyLayer);
        event.registerLayerDefinition(RileyModModelLayers.SUMMONING_CIRCLE_LAYER, SummoningCircleModel::createBodyLayer);
        event.registerLayerDefinition(RileyModModelLayers.SKY_QUADSON_LAYER, SkyQuadsonModel::createBodyLayer);
        event.registerLayerDefinition(RileyModModelLayers.AUGMENTATION_STATION_TABLE_LAYER, AugmentationStationTableModel::createBodyLayer);
        event.registerLayerDefinition(RileyModModelLayers.PLAYER_TABLE_LAYER, PlayerTableModel::createBodyLayer);


    }
}
