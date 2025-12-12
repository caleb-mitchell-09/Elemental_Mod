package com.caleb.elementalmod.item;

import com.caleb.elementalmod.ElementalMod;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.SwordItem;
import net.minecraft.world.item.Tiers;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModItems {
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, ElementalMod.MOD_ID);

    public static final RegistryObject<Item> FIRE_CHROMITE = ITEMS.register("fire_chromite",
            () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> ICE_CHROMITE = ITEMS.register("ice_chromite",
            () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> ELECTRIC_CHROMITE = ITEMS.register("electric_chromite",
            () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> NATURE_CHROMITE = ITEMS.register("nature_chromite",
            () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> WATER_CHROMITE = ITEMS.register("water_chromite",
            () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> LIGHT_CHROMITE = ITEMS.register("light_chromite",
            () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> DARK_CHROMITE = ITEMS.register("dark_chromite",
            () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> BLANK_CHROMITE = ITEMS.register("blank_chromite",
            () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> FIRE_GEM = ITEMS.register("fire_gem",
            () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> ICE_GEM = ITEMS.register("ice_gem",
            () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> ELECTRIC_GEM = ITEMS.register("electric_gem",
            () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> NATURE_GEM = ITEMS.register("nature_gem",
            () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> WATER_GEM = ITEMS.register("water_gem",
            () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> LIGHT_GEM = ITEMS.register("light_gem",
            () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> DARK_GEM = ITEMS.register("dark_gem",
            () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> FIRE_SWORD = ITEMS.register("fire_sword",
            () -> new SwordItem(Tiers.DIAMOND, new Item.Properties()
                    .attributes(SwordItem.createAttributes(Tiers.DIAMOND, 3, -2.4f))));

    public static final RegistryObject<Item> ICE_SWORD = ITEMS.register("ice_sword",
            () -> new SwordItem(Tiers.DIAMOND, new Item.Properties()
                    .attributes(SwordItem.createAttributes(Tiers.DIAMOND, 3, -2.4f))));

    public static final RegistryObject<Item> NATURE_SWORD = ITEMS.register("nature_sword",
            () -> new SwordItem(Tiers.DIAMOND, new Item.Properties()
                    .attributes(SwordItem.createAttributes(Tiers.DIAMOND, 3, -2.4f))));

    public static final RegistryObject<Item> ELECTRIC_SWORD = ITEMS.register("electric_sword",
            () -> new SwordItem(Tiers.DIAMOND, new Item.Properties()
                    .attributes(SwordItem.createAttributes(Tiers.DIAMOND, 3, -2.4f))));

    public static final RegistryObject<Item> WATER_SWORD = ITEMS.register("water_sword",
            () -> new SwordItem(Tiers.DIAMOND, new Item.Properties()
                    .attributes(SwordItem.createAttributes(Tiers.DIAMOND, 3, -2.4f))));

    public static final RegistryObject<Item> LIGHT_SWORD = ITEMS.register("light_sword",
            () -> new SwordItem(Tiers.DIAMOND, new Item.Properties()
                    .attributes(SwordItem.createAttributes(Tiers.DIAMOND, 3, -2.4f))));

    public static final RegistryObject<Item> DARK_SWORD = ITEMS.register("dark_sword",
            () -> new SwordItem(Tiers.DIAMOND, new Item.Properties()
                    .attributes(SwordItem.createAttributes(Tiers.DIAMOND, 3, -2.4f))));

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}
