package com.caleb.elementalmod.datagen;

import com.caleb.elementalmod.ElementalMod;
import com.caleb.elementalmod.block.ModBlocks;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.tags.BlockTags;
import net.minecraftforge.common.data.BlockTagsProvider;
import net.minecraftforge.common.data.ExistingFileHelper;
import org.jetbrains.annotations.Nullable;

import java.util.concurrent.CompletableFuture;

public class ModBlockTagProvider extends BlockTagsProvider {
    public ModBlockTagProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider, @Nullable ExistingFileHelper existingFileHelper) {
        super(output, lookupProvider, ElementalMod.MOD_ID, existingFileHelper);
    }

    @Override
    protected void addTags(HolderLookup.Provider pProvider) {
        tag(BlockTags.MINEABLE_WITH_PICKAXE)
                .add(ModBlocks.FIRE_ORE.get())
                .add(ModBlocks.ICE_ORE.get())
                .add(ModBlocks.NATURE_ORE.get())
                .add(ModBlocks.ELECTRIC_ORE.get())
                .add(ModBlocks.WATER_ORE.get())
                .add(ModBlocks.LIGHT_ORE.get())
                .add(ModBlocks.DARK_ORE.get());

        tag(BlockTags.NEEDS_IRON_TOOL)
                .add(ModBlocks.FIRE_ORE.get())
                .add(ModBlocks.ICE_ORE.get())
                .add(ModBlocks.NATURE_ORE.get())
                .add(ModBlocks.ELECTRIC_ORE.get())
                .add(ModBlocks.WATER_ORE.get())
                .add(ModBlocks.LIGHT_ORE.get())
                .add(ModBlocks.DARK_ORE.get());
    }
}
