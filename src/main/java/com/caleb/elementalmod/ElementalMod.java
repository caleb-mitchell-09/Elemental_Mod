package com.caleb.elementalmod;

import com.caleb.elementalmod.block.ModBlocks;
import com.caleb.elementalmod.item.ModCreativeModeTabs;
import com.caleb.elementalmod.item.ModItems;
import com.mojang.logging.LogUtils;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;
import net.minecraftforge.event.server.ServerStartingEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.ModLoadingContext;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.config.ModConfig;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import org.slf4j.Logger;

// The value here should match an entry in the META-INF/mods.toml file
@Mod(ElementalMod.MOD_ID)
public class ElementalMod {
    // Define mod id in a common place for everything to reference
    public static final String MOD_ID = "elementalmod";
    // Directly reference a slf4j logger
    public static final Logger LOGGER = LogUtils.getLogger();

    public ElementalMod() {
        IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();
        modEventBus.addListener(this::commonSetup);
        MinecraftForge.EVENT_BUS.register(this);

        ModCreativeModeTabs.register(modEventBus);
        ModItems.register(modEventBus);
        ModBlocks.register(modEventBus);

        // Register the item to a creative tab
        modEventBus.addListener(this::addCreative);

        // Register our mod's ForgeConfigSpec so that Forge can create and load the config file for us
        ModLoadingContext.get().registerConfig(ModConfig.Type.COMMON, Config.SPEC);
    }

    private void commonSetup(final FMLCommonSetupEvent event) {

    }

    // Add the example block item to the building blocks tab
    private void addCreative(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey() == CreativeModeTabs.INGREDIENTS) {
            event.accept(ModItems.FIRE_CHROMITE);
            event.accept(ModItems.ICE_CHROMITE);
            event.accept(ModItems.ELECTRIC_CHROMITE);
            event.accept(ModItems.NATURE_CHROMITE);
            event.accept(ModItems.WATER_CHROMITE);
            event.accept(ModItems.LIGHT_CHROMITE);
            event.accept(ModItems.DARK_CHROMITE);
            event.accept(ModItems.BLANK_CHROMITE);
            event.accept(ModItems.FIRE_GEM);
            event.accept(ModItems.ICE_GEM);
            event.accept(ModItems.ELECTRIC_GEM);
            event.accept(ModItems.NATURE_GEM);
            event.accept(ModItems.WATER_GEM);
            event.accept(ModItems.LIGHT_GEM);
            event.accept(ModItems.DARK_GEM);
        }

        if (event.getTabKey() == CreativeModeTabs.NATURAL_BLOCKS) {
            event.accept(ModBlocks.FIRE_ORE);
            event.accept(ModBlocks.NATURE_ORE);
            event.accept(ModBlocks.LIGHT_ORE);
            event.accept(ModBlocks.WATER_ORE);
            event.accept(ModBlocks.ICE_ORE);
            event.accept(ModBlocks.ELECTRIC_ORE);
            event.accept(ModBlocks.DARK_ORE);
        }
    }

    // You can use SubscribeEvent and let the Event Bus discover methods to call
    @SubscribeEvent
    public void onServerStarting(ServerStartingEvent event) {

    }

    // You can use EventBusSubscriber to automatically register all static methods in the class annotated with @SubscribeEvent
    @Mod.EventBusSubscriber(modid = MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
    public static class ClientModEvents {
        @SubscribeEvent
        public static void onClientSetup(FMLClientSetupEvent event) {

        }
    }
}
