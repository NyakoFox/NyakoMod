package gay.nyako.nyakomod.compat;

import gay.nyako.nyakomod.recipe.FletchingRecipe;
import me.shedaniel.rei.api.common.category.CategoryIdentifier;
import me.shedaniel.rei.api.common.display.Display;
import me.shedaniel.rei.api.common.entry.EntryIngredient;
import me.shedaniel.rei.api.common.util.EntryIngredients;
import net.minecraft.recipe.RecipeEntry;

import java.util.List;

public class FletchingREIDisplay implements Display {
    private final RecipeEntry<FletchingRecipe> recipe;

    public FletchingREIDisplay(RecipeEntry<FletchingRecipe> recipe) {
        this.recipe = recipe;
    }

    @Override
    public List<EntryIngredient> getInputEntries() {
        return List.of(
                EntryIngredients.ofIngredient(recipe.value().getHead()),
                EntryIngredients.ofIngredient(recipe.value().getShaft()),
                EntryIngredients.ofIngredient(recipe.value().getFletching())
        );
    }

    @Override
    public List<EntryIngredient> getOutputEntries() {
        return List.of(EntryIngredients.of(recipe.value().getOutput()));
    }

    @Override
    public CategoryIdentifier<?> getCategoryIdentifier() {
        return NyakoModREIClientPlugin.FLETCHING;
    }
}
