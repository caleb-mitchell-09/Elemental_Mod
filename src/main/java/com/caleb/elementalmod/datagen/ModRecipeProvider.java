package com.caleb.elementalmod.datagen;

import com.caleb.elementalmod.item.ModItems;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.recipes.ShapedRecipeBuilder;
import net.minecraft.world.item.Items;
import net.minecraftforge.common.crafting.conditions.IConditionBuilder;

import java.util.concurrent.CompletableFuture;

public class ModRecipeProvider extends RecipeProvider implements IConditionBuilder {
    public ModRecipeProvider(PackOutput pOutput, CompletableFuture<HolderLookup.Provider> pRegistries) {
        super(pOutput, pRegistries);
    }

    @Override
    protected void buildRecipes(RecipeOutput pRecipeOutput) {

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModItems.FIRE_CHROMITE.get())
                .pattern(" G ")
                .pattern("GCG")
                .pattern(" G ")
                .define('C', ModItems.BLANK_CHROMITE.get())
                .define('G', ModItems.FIRE_GEM.get())
                .unlockedBy(getHasName(ModItems.BLANK_CHROMITE.get()), has(ModItems.BLANK_CHROMITE.get()))
                .unlockedBy(getHasName(ModItems.FIRE_GEM.get()), has(ModItems.FIRE_GEM.get())).save(pRecipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModItems.ICE_CHROMITE.get())
                .pattern(" G ")
                .pattern("GCG")
                .pattern(" G ")
                .define('C', ModItems.BLANK_CHROMITE.get())
                .define('G', ModItems.ICE_GEM.get())
                .unlockedBy(getHasName(ModItems.BLANK_CHROMITE.get()), has(ModItems.BLANK_CHROMITE.get()))
                .unlockedBy(getHasName(ModItems.ICE_GEM.get()), has(ModItems.ICE_GEM.get())).save(pRecipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModItems.NATURE_CHROMITE.get())
                .pattern(" G ")
                .pattern("GCG")
                .pattern(" G ")
                .define('C', ModItems.BLANK_CHROMITE.get())
                .define('G', ModItems.NATURE_GEM.get())
                .unlockedBy(getHasName(ModItems.BLANK_CHROMITE.get()), has(ModItems.BLANK_CHROMITE.get()))
                .unlockedBy(getHasName(ModItems.NATURE_GEM.get()), has(ModItems.NATURE_GEM.get())).save(pRecipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModItems.ELECTRIC_CHROMITE.get())
                .pattern(" G ")
                .pattern("GCG")
                .pattern(" G ")
                .define('C', ModItems.BLANK_CHROMITE.get())
                .define('G', ModItems.ELECTRIC_GEM.get())
                .unlockedBy(getHasName(ModItems.BLANK_CHROMITE.get()), has(ModItems.BLANK_CHROMITE.get()))
                .unlockedBy(getHasName(ModItems.ELECTRIC_GEM.get()), has(ModItems.ELECTRIC_GEM.get())).save(pRecipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModItems.WATER_CHROMITE.get())
                .pattern(" G ")
                .pattern("GCG")
                .pattern(" G ")
                .define('C', ModItems.BLANK_CHROMITE.get())
                .define('G', ModItems.WATER_GEM.get())
                .unlockedBy(getHasName(ModItems.BLANK_CHROMITE.get()), has(ModItems.BLANK_CHROMITE.get()))
                .unlockedBy(getHasName(ModItems.WATER_GEM.get()), has(ModItems.WATER_GEM.get())).save(pRecipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModItems.LIGHT_CHROMITE.get())
                .pattern(" G ")
                .pattern("GCG")
                .pattern(" G ")
                .define('C', ModItems.BLANK_CHROMITE.get())
                .define('G', ModItems.LIGHT_GEM.get())
                .unlockedBy(getHasName(ModItems.BLANK_CHROMITE.get()), has(ModItems.BLANK_CHROMITE.get()))
                .unlockedBy(getHasName(ModItems.LIGHT_GEM.get()), has(ModItems.LIGHT_GEM.get())).save(pRecipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModItems.DARK_CHROMITE.get())
                .pattern(" G ")
                .pattern("GCG")
                .pattern(" G ")
                .define('C', ModItems.BLANK_CHROMITE.get())
                .define('G', ModItems.DARK_GEM.get())
                .unlockedBy(getHasName(ModItems.BLANK_CHROMITE.get()), has(ModItems.BLANK_CHROMITE.get()))
                .unlockedBy(getHasName(ModItems.DARK_GEM.get()), has(ModItems.DARK_GEM.get())).save(pRecipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModItems.FIRE_SWORD.get())
                .pattern(" G ")
                .pattern(" G ")
                .pattern(" C ")
                .define('C', Items.STICK.asItem())
                .define('G', ModItems.FIRE_CHROMITE.get())
                .unlockedBy(getHasName(ModItems.FIRE_CHROMITE.get()), has(ModItems.FIRE_CHROMITE.get()))
                .unlockedBy(getHasName(Items.STICK.asItem()), has(Items.STICK.asItem())).save(pRecipeOutput);
    }
}
