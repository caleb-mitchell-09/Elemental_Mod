package com.caleb.elementalmod.datagen;

import com.caleb.elementalmod.block.ModBlocks;
import com.caleb.elementalmod.item.ModItems;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.loot.BlockLootSubProvider;
import net.minecraft.world.flag.FeatureFlagSet;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.registries.RegistryObject;

import java.util.Set;

public class ModBlockLootTableProvider extends BlockLootSubProvider {
    protected ModBlockLootTableProvider(HolderLookup.Provider pRegistries) {
        super(Set.of(), FeatureFlags.REGISTRY.allFlags(), pRegistries);
    }

    @Override
    protected void generate() {
        this.add(ModBlocks.FIRE_ORE.get(),
                block -> createOreDrop(ModBlocks.FIRE_ORE.get(), ModItems.FIRE_GEM.get()));
        this.add(ModBlocks.ICE_ORE.get(),
                block -> createOreDrop(ModBlocks.ICE_ORE.get(), ModItems.ICE_GEM.get()));
        this.add(ModBlocks.NATURE_ORE.get(),
                block -> createOreDrop(ModBlocks.NATURE_ORE.get(), ModItems.NATURE_GEM.get()));
        this.add(ModBlocks.ELECTRIC_ORE.get(),
                block -> createOreDrop(ModBlocks.ELECTRIC_ORE.get(), ModItems.ELECTRIC_GEM.get()));
        this.add(ModBlocks.WATER_ORE.get(),
                block -> createOreDrop(ModBlocks.WATER_ORE.get(), ModItems.WATER_GEM.get()));
        this.add(ModBlocks.DARK_ORE.get(),
                block -> createOreDrop(ModBlocks.DARK_ORE.get(), ModItems.DARK_GEM.get()));
        this.add(ModBlocks.LIGHT_ORE.get(),
                block -> createOreDrop(ModBlocks.LIGHT_ORE.get(), ModItems.LIGHT_GEM.get()));
    }

    @Override
    protected Iterable<Block> getKnownBlocks() {
        return ModBlocks.BLOCKS.getEntries().stream().map(RegistryObject::get)::iterator;
    }
}
