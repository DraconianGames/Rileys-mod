package net.riley.riley_mod;

import com.mojang.logging.LogUtils;
import net.minecraft.client.gui.screens.MenuScreens;
import net.minecraft.client.renderer.entity.EntityRenderers;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.common.brewing.BrewingRecipeRegistry;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.config.ModConfig;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.riley.riley_mod.block.RileyModBlocks;
import net.riley.riley_mod.block.entity.registry.RileyModBlockEntities;
import net.riley.riley_mod.brewing.FreezeBrewingRecipe;
import net.riley.riley_mod.effect.RileyModEffects;
import net.riley.riley_mod.entity.RileyModEntities;
import net.riley.riley_mod.entity.client.*;
import net.riley.riley_mod.entity.client.NetherTrisonRenderer;
import net.riley.riley_mod.item.RileyModCreativeModTabs;
import net.riley.riley_mod.item.RileyModItems;
import net.riley.riley_mod.loot.ModLootModifiers;
import net.riley.riley_mod.menu.RileyModMenuTypes;
import net.riley.riley_mod.network.RileyModPackets;
import net.riley.riley_mod.particle.RileyModParticles;
import net.riley.riley_mod.recipe.RileyModRecipes;
import net.riley.riley_mod.sound.RileyModSounds;
import net.riley.riley_mod.world.domain.RileyModDomains;


import net.riley.riley_mod.potion.RileyModPotions;
import org.slf4j.Logger;

import static net.riley.riley_mod.RileyMod.MODID;

// The value here should match an entry in the META-INF/mods.toml file
@Mod(MODID)
public class RileyMod
{
    // Define mod id in a common place for everything to reference
    public static final String MODID = "riley_mod";
    // Directly reference a slf4j logger
    private static final Logger LOGGER = LogUtils.getLogger();

    public RileyMod(FMLJavaModLoadingContext context)
    {
        IEventBus modEventBus = context.getModEventBus();


        RileyModCreativeModTabs.register(modEventBus);


//TODO Update model animations. Specifically the crab, my first one. Stinger attack for night stalker.
//TODO bane of the abyss, bane of the fallow, bane of the crystalic



        RileyModSounds.register(modEventBus);

        RileyModPackets.register();
        RileyModItems.register(modEventBus);
        RileyModEntities.register(modEventBus);
        RileyModBlocks.register(modEventBus);
        ModLootModifiers.register(modEventBus);
        RileyModMenuTypes.register(modEventBus);
        RileyModBlockEntities.register(modEventBus);
        RileyModEffects.register(modEventBus);
        RileyModPotions.register(modEventBus);
        RileyModRecipes.register(modEventBus);
        RileyModParticles.register(modEventBus);

        // Register the commonSetup method for modloading
        modEventBus.addListener(this::commonSetup);

        // Register ourselves for server and other game events we are interested in
        MinecraftForge.EVENT_BUS.register(this);

        // Register the item to a creative tab
        modEventBus.addListener(this::addCreative);

        // Register our mod's ForgeConfigSpec so that Forge can create and load the config file for us
        context.registerConfig(ModConfig.Type.COMMON, Config.SPEC);

    }

    private void commonSetup(final FMLCommonSetupEvent event)
    {
        // register brewing recipes on the main thread
        event.enqueueWork(() -> {
            BrewingRecipeRegistry.addRecipe(new FreezeBrewingRecipe());

            // Register all domain behaviors once during common setup
            RileyModDomains.registerAll();
        });


    }


    private void addCreative(BuildCreativeModeTabContentsEvent event) {

    }





    // You can use EventBusSubscriber to automatically register all static methods in the class annotated with @SubscribeEvent
    @Mod.EventBusSubscriber(modid = MODID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
    public static class ClientModEvents {
        @SubscribeEvent
        public static void onClientSetup(FMLClientSetupEvent event) {
            EntityRenderers.register(RileyModEntities.SUNLESS_CRAB.get(), SunlessCrabRenderer::new);
            EntityRenderers.register(RileyModEntities.SKULL_FAIRY.get(), SkullFairyRenderer::new);
            EntityRenderers.register(RileyModEntities.RAPTER.get(), RapterRenderer::new);
            EntityRenderers.register(RileyModEntities.TOOTHFAIRY.get(), ToothFairyRenderer::new);
            EntityRenderers.register(RileyModEntities.BONEFAIRY.get(), BoneFairyRenderer::new);
            EntityRenderers.register(RileyModEntities.SKELETONFAIRY.get(), SkeletonFairyRenderer::new);
            EntityRenderers.register(RileyModEntities.NIGHT_TERROR.get(), NightTerrorRenderer::new);
            EntityRenderers.register(RileyModEntities.FROST_HOPPER.get(), FrostHopperRenderer::new);
            EntityRenderers.register(RileyModEntities.WHALE_HUNTER.get(), WhaleHunterRenderer::new);
            EntityRenderers.register(RileyModEntities.NETHER_TRISON.get(), NetherTrisonRenderer::new);
            EntityRenderers.register(RileyModEntities.MOUNTAIN_TRISON.get(), MountianTrisonRenderer::new);
            EntityRenderers.register(RileyModEntities.FALLOW_TRISON.get(), FallowTrisonRenderer::new);
            EntityRenderers.register(RileyModEntities.SKY_QUADSON.get(), SkyQuadsonRenderer::new);
            EntityRenderers.register(RileyModEntities.ABYSS_TRISON.get(), AbyssTrisonRenderer::new);
            EntityRenderers.register(RileyModEntities.END_TRISON.get(), EndTrisonRenderer::new);
            EntityRenderers.register(RileyModEntities.BISON.get(), BisonRenderer::new);
            EntityRenderers.register(RileyModEntities.MECHAREXBOMB.get(), MechaRexBombRenderer::new);
            EntityRenderers.register(RileyModEntities.MECHA_TERROR_SHOT.get(), MechaTerrorShotRenderer::new);
            EntityRenderers.register(RileyModEntities.SUMMONING_CIRCLE_ENTITY.get(), SummoningCircleRenderer::new);
            EntityRenderers.register(RileyModEntities.MECHAREX.get(), MechaRexRenderer::new);
            EntityRenderers.register(RileyModEntities.TRISON.get(), TrisonRenderer::new);
            EntityRenderers.register(RileyModEntities.TRISON_CART.get(), TrisonCartRenderer::new);
            EntityRenderers.register(RileyModEntities.TRUCK.get(), TruckRenderer::new);
            EntityRenderers.register(RileyModEntities.TEST.get(), TestRenderer::new);
            EntityRenderers.register(RileyModEntities.MECHA_TERROR.get(), MechaTerrorRenderer:: new);//TODO FINNISH the mecha terror
            EntityRenderers.register(RileyModEntities.MECHA_PARASITE.get(), MechaParasiteRenderer:: new);
            EntityRenderers.register(RileyModEntities.PARASITE_CARRIER.get(), ParasiteCarrierRenderer:: new);
            EntityRenderers.register(RileyModEntities.AUGMENTATION_STATION_TABLE_ENTITY.get(), AugmentationStationTableRenderer:: new);

            event.enqueueWork(() -> {
                MenuScreens.register(RileyModMenuTypes.SPECIAL_SPAWNER_MENU.get(), SpecialSpawnerScreen::new);
                MenuScreens.register(RileyModMenuTypes.MACHINE_CORE_SCREEN_MENU.get(), MachineCoreScreen::new);
                MenuScreens.register(RileyModMenuTypes.AUGMENTATION_STATION_MENU.get(), AugmentationStationScreen::new);
                MenuScreens.register(RileyModMenuTypes.ENCHANTER_MENU.get(), EnchanterScreen::new);
                MenuScreens.register(RileyModMenuTypes.CUSTOM_MOUNT_MENU.get(), CustomMountScreen::new);
                MenuScreens.register(RileyModMenuTypes.TRISON_CART_MENU.get(), TrisonCartScreen::new);
                MenuScreens.register(RileyModMenuTypes.BASE_VEHICLE_MENU.get(), BaseVehicleScreen::new);


            });
        }
    }
}
