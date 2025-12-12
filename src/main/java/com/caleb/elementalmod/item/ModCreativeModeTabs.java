package com.caleb.elementalmod.item;

import com.caleb.elementalmod.ElementalMod;
import com.caleb.elementalmod.block.ModBlocks;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

public class ModCreativeModeTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, ElementalMod.MOD_ID);

    public static final RegistryObject<CreativeModeTab> ELEMENTAL_ITEMS_TAB = CREATIVE_MODE_TABS.register("elemental_items_tab",
            () -> CreativeModeTab.builder().icon(() -> new ItemStack(ModItems.FIRE_CHROMITE.get()))
                    .title(Component.translatable("creativetab.elementalmod.elemental_items"))
                    .displayItems((itemDisplayParameters, output) -> {
                        output.accept(ModItems.FIRE_CHROMITE.get());
                        output.accept(ModItems.ICE_CHROMITE.get());
                        output.accept(ModItems.ELECTRIC_CHROMITE.get());
                        output.accept(ModItems.NATURE_CHROMITE.get());
                        output.accept(ModItems.WATER_CHROMITE.get());
                        output.accept(ModItems.LIGHT_CHROMITE.get());
                        output.accept(ModItems.DARK_CHROMITE.get());
                        output.accept(ModItems.BLANK_CHROMITE.get());
                        output.accept(ModItems.FIRE_GEM.get());
                        output.accept(ModItems.ICE_GEM.get());
                        output.accept(ModItems.ELECTRIC_GEM.get());
                        output.accept(ModItems.NATURE_GEM.get());
                        output.accept(ModItems.WATER_GEM.get());
                        output.accept(ModItems.LIGHT_GEM.get());
                        output.accept(ModItems.DARK_GEM.get());
                        output.accept(ModItems.FIRE_SWORD.get());
                        output.accept(ModItems.ICE_SWORD.get());
                        output.accept(ModItems.ELECTRIC_SWORD.get());
                        output.accept(ModItems.NATURE_SWORD.get());
                        output.accept(ModItems.WATER_SWORD.get());
                        output.accept(ModItems.LIGHT_SWORD.get());
                        output.accept(ModItems.DARK_SWORD.get());


                    }).build());

    public static final RegistryObject<CreativeModeTab> ELEMENTAL_BLOCKS_TAB = CREATIVE_MODE_TABS.register("elemental_blocks_tab",
            () -> CreativeModeTab.builder().icon(() -> new ItemStack(ModBlocks.FIRE_ORE.get()))
                    .title(Component.translatable("creativetab.elementalmod.elemental_blocks"))
                    .displayItems((itemDisplayParameters, output) -> {
                        output.accept(ModBlocks.FIRE_ORE.get());
                        output.accept(ModBlocks.NATURE_ORE.get());
                        output.accept(ModBlocks.LIGHT_ORE.get());
                        output.accept(ModBlocks.WATER_ORE.get());
                        output.accept(ModBlocks.ICE_ORE.get());
                        output.accept(ModBlocks.ELECTRIC_ORE.get());
                        output.accept(ModBlocks.DARK_ORE.get());


                    }).build());



    public static void register(IEventBus eventBus) {
        CREATIVE_MODE_TABS.register(eventBus);
    }
}
