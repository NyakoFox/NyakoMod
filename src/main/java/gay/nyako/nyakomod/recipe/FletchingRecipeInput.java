package gay.nyako.nyakomod.recipe;

import net.minecraft.item.ItemStack;
import net.minecraft.recipe.input.RecipeInput;

public record FletchingRecipeInput(
        ItemStack head,
        ItemStack shaft,
        ItemStack fletching
) implements RecipeInput {

    @Override
    public ItemStack getStackInSlot(int slot) {
        return switch (slot) {
            case 0 -> head;
            case 1 -> shaft;
            case 2 -> fletching;
            default -> ItemStack.EMPTY;
        };
    }

    @Override
    public int getSize() {
        return 3;
    }
}
