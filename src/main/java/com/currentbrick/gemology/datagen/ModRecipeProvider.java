package com.currentbrick.gemology.datagen;

import com.currentbrick.gemology.init.ModItems;
import net.minecraft.advancements.Advancement;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.MultiRegistryBootstrap;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.recipes.*;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.*;

import java.util.Set;

public class ModRecipeProvider extends RecipeProvider {


    protected ModRecipeProvider(BootstrapContext<Recipe<?>> recipeOutput, BootstrapContext<Advancement> advancementOutput) {
        super(recipeOutput, advancementOutput);

    }

    @Override
    protected void buildRecipes() {
        HolderGetter<Item> items = output.lookup(Registries.ITEM);

        ShapelessRecipeBuilder.shapeless(items, RecipeCategory.MISC, ModItems.TUNGSTEN_INGOT.get())
                .requires(ModItems.TUNGSTEN_NUGGET.get(), 9)
                .unlockedBy("has_tungsten_nugget", has(ModItems.TUNGSTEN_NUGGET.get()))
                .save(output, "gemology:tungsten_ingot_from_nuggets");

        ShapelessRecipeBuilder.shapeless(items, RecipeCategory.MISC, ModItems.TUNGSTEN_NUGGET.get(), 9)
                .requires(ModItems.TUNGSTEN_INGOT.get())
                .unlockedBy("has_tungsten_ingot", has(ModItems.TUNGSTEN_INGOT.get()))
                .save(output, "gemology:tungsten_nuggets_from_ingot");

        ShapelessRecipeBuilder.shapeless(items, RecipeCategory.MISC, ModItems.TUNGSTEN_BLOCK.get())
                .requires(ModItems.TUNGSTEN_INGOT.get(), 9)
                .unlockedBy("has_tungsten_ingot", has(ModItems.TUNGSTEN_INGOT.get()))
                .save(output);

        ShapelessRecipeBuilder.shapeless(items, RecipeCategory.MISC, ModItems.TUNGSTEN_INGOT.get(), 9)
                .requires(ModItems.TUNGSTEN_BLOCK.get())
                .unlockedBy("has_tungsten_block", has(ModItems.TUNGSTEN_BLOCK.get()))
                .save(output, "gemology:tungsten_ingots_from_block");

        ShapelessRecipeBuilder.shapeless(items, RecipeCategory.MISC, ModItems.RAW_TUNGSTEN_BLOCK.get())
                .requires(ModItems.RAW_TUNGSTEN.get(), 9)
                .unlockedBy("has_raw_tungsten", has(ModItems.RAW_TUNGSTEN.get()))
                .save(output);

        ShapelessRecipeBuilder.shapeless(items, RecipeCategory.MISC, ModItems.RAW_TUNGSTEN.get(), 9)
                .requires(ModItems.RAW_TUNGSTEN_BLOCK.get())
                .unlockedBy("has_raw_tungsten_block", has(ModItems.RAW_TUNGSTEN_BLOCK.get()))
                .save(output);


        SimpleCookingRecipeBuilder.smelting(Ingredient.of(ModItems.RAW_TUNGSTEN.get()),
                RecipeCategory.MISC,
                CookingBookCategory.MISC,
                ModItems.TUNGSTEN_INGOT.get(),
                0.7f,
                200)
                .unlockedBy("has_raw_tungsten", has(ModItems.RAW_TUNGSTEN.get()))
                .save(output, "gemology:raw_tungsten_smelting");

        SimpleCookingRecipeBuilder.blasting(Ingredient.of(ModItems.RAW_TUNGSTEN.get()),
                        RecipeCategory.MISC,
                        CookingBookCategory.MISC,
                        ModItems.TUNGSTEN_INGOT.get(),
                        0.7f,
                        100)
                .unlockedBy("has_raw_tungsten", has(ModItems.RAW_TUNGSTEN.get()))
                .save(output, "gemology:raw_tungsten_blasting");

        SimpleCookingRecipeBuilder.smelting(Ingredient.of(ModItems.TUNGSTEN_ORE.get()),
                        RecipeCategory.MISC,
                        CookingBookCategory.MISC,
                        ModItems.TUNGSTEN_INGOT.get(),
                        0.7f,
                        200)
                .unlockedBy("has_tungsten_ore", has(ModItems.TUNGSTEN_ORE.get()))
                .save(output, "gemology:tungsten_ore_smelting");

        SimpleCookingRecipeBuilder.blasting(Ingredient.of(ModItems.TUNGSTEN_ORE.get()),
                        RecipeCategory.MISC,
                        CookingBookCategory.MISC,
                        ModItems.TUNGSTEN_INGOT.get(),
                        0.7f,
                        100)
                .unlockedBy("has_tungsten_ore", has(ModItems.TUNGSTEN_ORE.get()))
                .save(output, "gemology:tungsten_ore_blasting");

        SimpleCookingRecipeBuilder.smelting(Ingredient.of(ModItems.DEEPSLATE_TUNGSTEN_ORE.get()),
                        RecipeCategory.MISC,
                        CookingBookCategory.MISC,
                        ModItems.TUNGSTEN_INGOT.get(),
                        0.7f,
                        200)
                .unlockedBy("has_deepslate_tungsten_ore", has(ModItems.DEEPSLATE_TUNGSTEN_ORE.get()))
                .save(output, "gemology:deepslate_tungsten_ore_smelting");

        SimpleCookingRecipeBuilder.blasting(Ingredient.of(ModItems.DEEPSLATE_TUNGSTEN_ORE.get()),
                        RecipeCategory.MISC,
                        CookingBookCategory.MISC,
                        ModItems.TUNGSTEN_INGOT.get(),
                        0.7f,
                        100)
                .unlockedBy("has_deepslate_tungsten_ore", has(ModItems.DEEPSLATE_TUNGSTEN_ORE.get()))
                .save(output, "gemology:deepslate_tungsten_ore_blasting");

        ShapedRecipeBuilder.shaped(items, RecipeCategory.MISC, ModItems.INCUBATOR.get())
                .pattern("TIT")
                .pattern("DBD")
                .pattern("TIT")
                .define('T', ModItems.TUNGSTEN_BLOCK.get())
                .define('I', Items.IRON_INGOT)
                .define('B', Items.BLAZE_ROD)
                .define('D', Items.DIAMOND)
                .unlockedBy("has_tungsten_ingot", has(ModItems.TUNGSTEN_INGOT.get()))
                .save(output);

        ShapedRecipeBuilder.shaped(items, RecipeCategory.MISC, ModItems.FUSION.get())
                .pattern("TWT")
                .pattern("YCB")
                .pattern("TPT")
                .define('T', ModItems.TUNGSTEN_BLOCK.get())
                .define('W', ModItems.WHITE_ESSENCE.get())
                .define('B', ModItems.BLUE_ESSENCE.get())
                .define('Y', ModItems.YELLOW_ESSENCE.get())
                .define('P', ModItems.PINK_ESSENCE.get())
                .define('C', ModItems.PRISMATIC_CHROMA.get())
                .unlockedBy("has_tungsten_ingot", has(ModItems.TUNGSTEN_INGOT.get()))
                .save(output);

        ShapelessRecipeBuilder.shapeless(items, RecipeCategory.MISC, ModItems.PRISMATIC_BLOCK.get())
                .requires(ModItems.PRISMATIC_INGOT.get(), 9)
                .unlockedBy("has_prismatic_ingot", has(ModItems.PRISMATIC_INGOT.get()))
                .save(output);

        ShapelessRecipeBuilder.shapeless(items, RecipeCategory.MISC, ModItems.PRISMATIC_INGOT.get(), 9)
                .requires(ModItems.PRISMATIC_BLOCK.get())
                .unlockedBy("has_prismatic_block", has(ModItems.PRISMATIC_BLOCK.get()))
                .save(output, "gemology:prismatic_ingots_from_block");

        prismaticSmithing(Items.DIAMOND_SWORD, ModItems.PRISMATIC_SWORD.get(), "sword");
        prismaticSmithing(Items.DIAMOND_PICKAXE, ModItems.PRISMATIC_PICKAXE.get(), "pickaxe");
        prismaticSmithing(Items.DIAMOND_AXE, ModItems.PRISMATIC_AXE.get(), "axe");
        prismaticSmithing(Items.DIAMOND_SHOVEL, ModItems.PRISMATIC_SHOVEL.get(), "shovel");
        prismaticSmithing(Items.DIAMOND_HOE, ModItems.PRISMATIC_HOE.get(), "hoe");
        prismaticSmithing(Items.DIAMOND_SPEAR, ModItems.PRISMATIC_SPEAR.get(), "spear");
    }

    private void prismaticSmithing(Item base, Item result, String name) {
        SmithingTransformRecipeBuilder.smithing(
                        Ingredient.of(ModItems.PRISMATIC_UPGRADE_SMITHING_TEMPLATE.get()),
                        Ingredient.of(base),
                        Ingredient.of(ModItems.PRISMATIC_INGOT.get()),
                        RecipeCategory.TOOLS,
                        result
                )
                .unlocks("has_prismatic_ingot", has(ModItems.PRISMATIC_INGOT.get()))
                .save(output, "gemology:prismatic_" + name + "_smithing");
    }

    public static MultiRegistryBootstrap create() {
        return new MultiRegistryBootstrap() {
            @Override
            public Set<ResourceKey<? extends Registry<?>>> requestedRegistries() {
                return Set.of(
                        Registries.RECIPE,
                        Registries.ADVANCEMENT
                );
            }

            @Override
            public void run(MultiRegistryBootstrap.BootstrapGetter registries) {
                new ModRecipeProvider(
                        registries.get(Registries.RECIPE),
                        registries.get(Registries.ADVANCEMENT)
                ).buildRecipes();
            }
        };
    }
}
