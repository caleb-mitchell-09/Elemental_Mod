package com.caleb.elementalmod.datagen;

import com.caleb.elementalmod.ElementalMod;
import com.caleb.elementalmod.block.ModBlocks;
import net.minecraft.data.PackOutput;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.client.model.generators.BlockStateProvider;
import net.minecraftforge.common.data.ExistingFileHelper;
import net.minecraftforge.registries.RegistryObject;

public class ModBlockStateProvider extends BlockStateProvider {

    public ModBlockStateProvider(PackOutput output, ExistingFileHelper exFileHelper) {
        super(output, ElementalMod.MOD_ID, exFileHelper);
    }

    @Override
    protected void registerStatesAndModels() {
        blockWithItem(ModBlocks.FIRE_ORE);
        blockWithItem(ModBlocks.ICE_ORE);
        blockWithItem(ModBlocks.NATURE_ORE);
        blockWithItem(ModBlocks.ELECTRIC_ORE);
        blockWithItem(ModBlocks.WATER_ORE);
        blockWithItem(ModBlocks.LIGHT_ORE);
        blockWithItem(ModBlocks.DARK_ORE);
    }

    private void blockWithItem(RegistryObject<Block> blockRegistryObject) {
        simpleBlockWithItem(blockRegistryObject.get(), cubeAll(blockRegistryObject.get()));
    }
}
