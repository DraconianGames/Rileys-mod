package net.riley.riley_mod.entity;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import net.riley.riley_mod.RileyMod;
import net.riley.riley_mod.entity.custom.*;


public class RileyModEntities {
    public static final DeferredRegister<EntityType<?>> ENTITY_TYPES =
     DeferredRegister.create(ForgeRegistries.ENTITY_TYPES, RileyMod.MODID);

    public static final RegistryObject<EntityType<SunlessCrabEntity>> SUNLESS_CRAB =
            ENTITY_TYPES.register("sunless_crab",()-> EntityType.Builder.of(SunlessCrabEntity::new, MobCategory.MONSTER)
                    .sized(2.5f,1.5f).build("sunless_crab"));

public static final RegistryObject<EntityType<RapterEntity>> RAPTER =
        ENTITY_TYPES.register("rapter",()-> EntityType.Builder.of(RapterEntity::new,MobCategory.MONSTER)
                .sized(0.5f,1f).build("rapter"));
public static final RegistryObject<EntityType<NightTerrorEntity>> NIGHT_TERROR =
        ENTITY_TYPES.register("night_terror",()-> EntityType.Builder.of(NightTerrorEntity::new,MobCategory.MONSTER)
                .sized(2f,1.3f).build("night_terror"));
public static final RegistryObject<EntityType<WhaleHunterEntity>> WHALE_HUNTER =
        ENTITY_TYPES.register("whalehunter",()-> EntityType.Builder.of(WhaleHunterEntity::new,MobCategory.WATER_CREATURE)
                .sized(3f,1f).build("whalehunter"));
    public static final RegistryObject<EntityType<FrostHopperEntity>> FROST_HOPPER =
            ENTITY_TYPES.register("frost_hopper",()-> EntityType.Builder.of(FrostHopperEntity::new,MobCategory.MONSTER)
                    .sized(1f,1f).build("frost_hopper"));
public static final RegistryObject<EntityType<ToothFairyEntity>> TOOTHFAIRY =
        ENTITY_TYPES.register("toothfairy",()-> EntityType.Builder.of(ToothFairyEntity::new,MobCategory.CREATURE)
                .sized(.25f,0.75f).build("toothfairy"));
public static final RegistryObject<EntityType<BoneFairyEntity>> BONEFAIRY =
        ENTITY_TYPES.register("bonefairy",()-> EntityType.Builder.of(BoneFairyEntity::new,MobCategory.CREATURE)
                .sized(1f,2.5f).build("bonefairy"));
public static final RegistryObject<EntityType<SkeletonFairyEntity>> SKELETONFAIRY =
        ENTITY_TYPES.register("skeletonfairy",()-> EntityType.Builder.of(SkeletonFairyEntity::new,MobCategory.CREATURE)
                .sized(1.5f,1.5f).build("skeletonfairy"));
public static final RegistryObject<EntityType<SkullFairyEntity>> SKULL_FAIRY =
        ENTITY_TYPES.register("skull_fairy", ()-> EntityType.Builder.of(SkullFairyEntity::new,MobCategory.CREATURE)
                .sized(2.5f,2.3f).build("skull_fairy"));
public static final RegistryObject<EntityType<BisonEntity>> BISON =
        ENTITY_TYPES.register("bison",()-> EntityType.Builder.of(BisonEntity::new,MobCategory.CREATURE)
                .sized(1f,1.5f).build("bison"));
    public static final RegistryObject<EntityType<MechaRexBombEntity>> MECHAREXBOMB =
            ENTITY_TYPES.register("mecharexbomb", () ->
                    EntityType.Builder.<MechaRexBombEntity>of(MechaRexBombEntity::new, MobCategory.MISC)
                            .sized(0.75f, 0.75f)
                            .clientTrackingRange(4)
                            .updateInterval(10)
                            .build("mecharexbomb")
            );
    public static final RegistryObject<EntityType<MechaTerrorShotEntity>> MECHA_TERROR_SHOT =
            ENTITY_TYPES.register("mecha_terror_shot", () ->
                    EntityType.Builder.<MechaTerrorShotEntity>of(MechaTerrorShotEntity::new, MobCategory.MISC)
                            .sized(0.35F, 0.35F)
                            .clientTrackingRange(8)
                            .updateInterval(1)
                            .build("mecha_terror_shot")
            );
    public static final RegistryObject<EntityType<SummoningCircleEntity>> SUMMONING_CIRCLE_ENTITY =
            ENTITY_TYPES.register("summoning_circle_entity", () ->
                    EntityType.Builder.of(SummoningCircleEntity::new, MobCategory.MISC)
                            .sized(2F,.5F)
                            .clientTrackingRange(9)
                            .updateInterval(1)
                            .build("summoning_circle_entity")
            );
    public static final RegistryObject<EntityType<MechaRexEntity>> MECHAREX =
            ENTITY_TYPES.register("mecharex", ()-> EntityType.Builder.of(MechaRexEntity::new,MobCategory.CREATURE)
                    .sized(4f,3.5f).build("mecharex"));
    public static final RegistryObject<EntityType<MechaTerrorEntity>> MECHA_TERROR =
            ENTITY_TYPES.register("mecha_terror", ()-> EntityType.Builder.of(MechaTerrorEntity::new,MobCategory.CREATURE)
                    .sized(2.5f,2.5f).build("mecha_terror"));
    public static final RegistryObject<EntityType<NetherTrisonEntity>> NETHER_TRISON =
            ENTITY_TYPES.register("nether_trison",
                    () -> EntityType.Builder.of(NetherTrisonEntity::new, MobCategory.CREATURE)
                            .sized(2.5f,2.5f)
                            .fireImmune()
                            .build("nether_trison"));
    public static final RegistryObject<EntityType<TrisonEntity>> TRISON =
            ENTITY_TYPES.register("trison",()-> EntityType.Builder.of(TrisonEntity::new,MobCategory.CREATURE)
                    .sized(2f,2.3f).build("trison"));
    public static final RegistryObject<EntityType<EndTrisonEntity>> END_TRISON =
            ENTITY_TYPES.register("end_trison",()-> EntityType.Builder.of(EndTrisonEntity::new,MobCategory.CREATURE)
                    .sized(2f,2.3f).build("trison"));
    public static final RegistryObject<EntityType<MountainTrisonEntity>> MOUNTAIN_TRISON =
            ENTITY_TYPES.register("mountain_trison",()-> EntityType.Builder.of(MountainTrisonEntity::new,MobCategory.CREATURE)
                    .sized(2f,2.3f).build("trison"));
    public static final RegistryObject<EntityType<AbyssTrisonEntity>> ABYSS_TRISON =
            ENTITY_TYPES.register("abyss_trison",()-> EntityType.Builder.of(AbyssTrisonEntity::new,MobCategory.CREATURE)
                    .sized(2f,2.3f).build("trison"));
    public static final RegistryObject<EntityType<FallowTrisonEntity>> FALLOW_TRISON =
            ENTITY_TYPES.register("fallow_trison",()-> EntityType.Builder.of(FallowTrisonEntity::new,MobCategory.CREATURE)
                    .sized(2f,2.3f).build("trison"));
    public static final RegistryObject<EntityType<SkyQuadsonEntity>> SKY_QUADSON =
            ENTITY_TYPES.register("sky_quadson",()-> EntityType.Builder.of(SkyQuadsonEntity::new,MobCategory.CREATURE)
                    .sized(2f,2.3f).build("trison"));

    public static final RegistryObject<EntityType<TrisonCartEntity>> TRISON_CART =
            ENTITY_TYPES.register("trison_cart",()-> EntityType.Builder.of(TrisonCartEntity::new,MobCategory.CREATURE)
                    .sized(4f,3f).build("trison_cart"));
    public static final RegistryObject<EntityType<TestEntity>> TEST =
            ENTITY_TYPES.register("test",()-> EntityType.Builder.of(TestEntity::new,MobCategory.CREATURE)
                    .sized(1f,1f).build("test"));
    public static final RegistryObject<EntityType<MechaParasiteEntity>> MECHA_PARASITE =
            ENTITY_TYPES.register("mecha_parasite",()-> EntityType.Builder.of(MechaParasiteEntity::new,MobCategory.CREATURE)
                    .sized(.5f,.25f).build("mecha_parasite"));
    public static final RegistryObject<EntityType<ParasiteCarrierEntity>> PARASITE_CARRIER =
            ENTITY_TYPES.register("parasite_carrier",()-> EntityType.Builder.of(ParasiteCarrierEntity::new,MobCategory.CREATURE)
                    .sized(5f,5f).build("parasite_carrier"));

    public static final RegistryObject<EntityType<TruckEntity>> TRUCK =
            ENTITY_TYPES.register("truck", ()-> EntityType.Builder.of(TruckEntity::new, MobCategory.CREATURE)
                    .sized(1f,1f).build("truck"));
    public static final RegistryObject<EntityType<AugmentationStationTableEntity>> AUGMENTATION_STATION_TABLE_ENTITY =
            ENTITY_TYPES.register("augmentation_station_table_entity", ()-> EntityType.Builder.of(AugmentationStationTableEntity::new, MobCategory.MISC)
                    .sized(1.5f,1.5f).build("augmentation_station_table_entity"));

    public static void register(IEventBus eventBus){
        ENTITY_TYPES.register(eventBus);
    }
}
//TODO use ender dragon parts to fix rendering issues with large entities
