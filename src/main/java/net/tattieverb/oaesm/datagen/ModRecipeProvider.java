package net.tattieverb.oaesm.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.minecraft.data.server.recipe.CookingRecipeJsonBuilder;
import net.minecraft.data.server.recipe.RecipeJsonProvider;
import net.minecraft.data.server.recipe.ShapedRecipeJsonBuilder;
import net.minecraft.data.server.recipe.ShapelessRecipeJsonBuilder;
import net.minecraft.item.Items;
import net.minecraft.recipe.Ingredient;
import net.minecraft.recipe.RecipeSerializer;
import net.minecraft.recipe.book.RecipeCategory;
import net.minecraft.util.Identifier;
import net.tattieverb.oaesm.block.ModBlocks;
import net.tattieverb.oaesm.item.ModItems;

import java.util.function.Consumer;

public class ModRecipeProvider extends FabricRecipeProvider {
    public ModRecipeProvider(FabricDataOutput output) {
        super(output);
    }

    @Override
    public void generate(Consumer<RecipeJsonProvider> exporter) {

        ShapedRecipeJsonBuilder.create(RecipeCategory.MISC, ModBlocks.BALL_BLOCK, 8)
                .pattern("BWB")
                .pattern("W W")
                .pattern("BWB")
                .input('B', Items.BLACK_WOOL)
                .input('W', Items.WHITE_WOOL)
                .criterion(hasItem(Items.WHITE_WOOL), conditionsFromItem(Items.WHITE_WOOL))
                .criterion(hasItem(Items.BLACK_WOOL), conditionsFromItem(Items.BLACK_WOOL))
                .offerTo(exporter, new Identifier(getRecipeName(ModBlocks.BALL_BLOCK)));

        ShapedRecipeJsonBuilder.create(RecipeCategory.FOOD, ModItems.HAGGIS, 1)
                .pattern(" M ")
                .pattern("OOO")
                .pattern(" B ")
                .input('B', Items.BOWL)
                .input('M', Items.COOKED_MUTTON)
                .input('O', ModItems.PREPARED_OATS)
                .criterion(hasItem(Items.BOWL), conditionsFromItem(Items.BOWL))
                .criterion(hasItem(ModItems.PREPARED_OATS), conditionsFromItem(ModItems.PREPARED_OATS))
                .offerTo(exporter, new Identifier(getRecipeName(ModItems.HAGGIS)));

        ShapelessRecipeJsonBuilder.create(RecipeCategory.FOOD, ModItems.TSCONE, 4)
                .input(Items.POTATO)
                .criterion(hasItem(Items.POTATO), conditionsFromItem(Items.POTATO))
                .offerTo(exporter, new Identifier(getRecipeName(ModItems.TSCONE)));

        CookingRecipeJsonBuilder.create(Ingredient.ofItems(ModItems.TSCONE), RecipeCategory.FOOD, ModItems.TSCONE_COOKED, 0.35f, 300, RecipeSerializer.SMOKING)
                .criterion(hasItem(ModItems.TSCONE), conditionsFromItem(ModItems.TSCONE))
                .offerTo(exporter, new Identifier(getItemPath(ModItems.TSCONE_COOKED)));

        ShapedRecipeJsonBuilder.create(RecipeCategory.FOOD, ModItems.PORRIDGE_COLD, 1)
                .pattern(" W ")
                .pattern("OOO")
                .pattern(" B ")
                .input('B', Items.BOWL)
                .input('O', ModItems.PREPARED_OATS)
                .input('W', Items.WATER_BUCKET)
                .criterion(hasItem(Items.BOWL), conditionsFromItem(Items.BOWL))
                .criterion(hasItem(ModItems.PREPARED_OATS), conditionsFromItem(ModItems.PREPARED_OATS))
                .offerTo(exporter, new Identifier(getRecipeName(ModItems.PORRIDGE_COLD)));

        CookingRecipeJsonBuilder.create(Ingredient.ofItems(ModItems.PORRIDGE_COLD), RecipeCategory.FOOD, ModItems.PORRIDGE_COOKED, 0.35f, 300, RecipeSerializer.SMOKING)
                .criterion(hasItem(ModItems.PORRIDGE_COLD), conditionsFromItem(ModItems.PORRIDGE_COLD))
                .offerTo(exporter, new Identifier(getItemPath(ModItems.PORRIDGE_COOKED)));

    }
}
