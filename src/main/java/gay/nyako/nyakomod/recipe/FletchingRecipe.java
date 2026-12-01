package gay.nyako.nyakomod.recipe;

import gay.nyako.nyakomod.NyakoRecipeSerializers;
import gay.nyako.nyakomod.NyakoRecipeTypes;
import net.minecraft.item.ItemStack;
import net.minecraft.recipe.Ingredient;
import net.minecraft.recipe.Recipe;
import net.minecraft.recipe.RecipeSerializer;
import net.minecraft.recipe.RecipeType;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.world.World;

public class FletchingRecipe implements Recipe<FletchingRecipeInput> {
    protected final ItemStack output;
    protected final Ingredient head;
    protected final Ingredient shaft;
    protected final Ingredient fletching;

    public FletchingRecipe(ItemStack output, Ingredient head, Ingredient shaft, Ingredient fletching) {
        this.output = output;

        this.head = head;
        this.shaft = shaft;
        this.fletching = fletching;
    }

    public Ingredient getHead() {
        return head;
    }

    public Ingredient getShaft() {
        return shaft;
    }

    public Ingredient getFletching() {
        return fletching;
    }

    @Override
    public boolean matches(FletchingRecipeInput input, World world) {
        return getHead().test(input.getStackInSlot(0)) &&
               getShaft().test(input.getStackInSlot(1)) &&
               getFletching().test(input.getStackInSlot(2));
    }

    @Override
    public ItemStack craft(FletchingRecipeInput input, RegistryWrapper.WrapperLookup lookup) {
        return getResult(lookup).copy();
    }

    @Override
    public boolean fits(int width, int height) {
        return width == 1 && height == 3;
    }

    @Override
    public ItemStack getResult(RegistryWrapper.WrapperLookup registriesLookup) {
        return output;
    }

    public ItemStack getOutput() {
        return output.copy();
    }

    @Override
    public RecipeSerializer<?> getSerializer() {
        return NyakoRecipeSerializers.FLETCHING;
    }

    @Override
    public RecipeType<?> getType() {
        return NyakoRecipeTypes.FLETCHING;
    }

    public static class Type implements RecipeType<FletchingRecipe> {
    }
}
