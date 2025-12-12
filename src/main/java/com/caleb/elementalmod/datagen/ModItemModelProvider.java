package com.caleb.elementalmod.datagen;

import com.caleb.elementalmod.ElementalMod;
import com.caleb.elementalmod.item.ModItems;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraftforge.client.model.generators.ItemModelBuilder;
import net.minecraftforge.client.model.generators.ItemModelProvider;
import net.minecraftforge.common.data.ExistingFileHelper;
import net.minecraftforge.registries.RegistryObject;

public class ModItemModelProvider extends ItemModelProvider {
    public ModItemModelProvider(PackOutput output, ExistingFileHelper existingFileHelper) {
        super(output, ElementalMod.MOD_ID, existingFileHelper);
    }

    @Override
    protected void registerModels() {
        handheldItem(ModItems.FIRE_SWORD);
        handheldItem(ModItems.ICE_SWORD);
        handheldItem(ModItems.NATURE_SWORD);
        handheldItem(ModItems.ELECTRIC_SWORD);
        handheldItem(ModItems.WATER_SWORD);
        handheldItem(ModItems.LIGHT_SWORD);
        handheldItem(ModItems.DARK_SWORD);
    }

    private ItemModelBuilder handheldItem(RegistryObject<Item> item) {
        return withExistingParent(item.getId().getPath(),
                ResourceLocation.parse("item/handheld")).texture("layer0",
                ResourceLocation.fromNamespaceAndPath(ElementalMod.MOD_ID, "item/" + item.getId().getPath()));
    }
}
