package gay.nyako.nyakomod.recipe;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.item.ItemStack;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.recipe.Ingredient;
import net.minecraft.recipe.RecipeSerializer;

public class FletchingSerializer implements RecipeSerializer<FletchingRecipe> {
    public static final MapCodec<FletchingRecipe> CODEC = RecordCodecBuilder.mapCodec(
            instance -> instance.group(
                            ItemStack.VALIDATED_CODEC.fieldOf("result").forGetter(FletchingRecipe::getOutput),
                            Ingredient.ALLOW_EMPTY_CODEC.fieldOf("head").forGetter(FletchingRecipe::getHead),
                            Ingredient.ALLOW_EMPTY_CODEC.fieldOf("shaft").forGetter(FletchingRecipe::getShaft),
                            Ingredient.ALLOW_EMPTY_CODEC.fieldOf("fletching").forGetter(FletchingRecipe::getFletching)
                    )
                    .apply(instance, FletchingRecipe::new)
    );
    public static final PacketCodec<RegistryByteBuf, FletchingRecipe> PACKET_CODEC = PacketCodec.tuple(
            ItemStack.PACKET_CODEC,
            FletchingRecipe::getOutput,
            Ingredient.PACKET_CODEC,
            FletchingRecipe::getHead,
            Ingredient.PACKET_CODEC,
            FletchingRecipe::getShaft,
            Ingredient.PACKET_CODEC,
            FletchingRecipe::getFletching,
            FletchingRecipe::new
    );

    @Override
    public MapCodec<FletchingRecipe> codec() {
        return CODEC;
    }

    @Override
    public PacketCodec<RegistryByteBuf, FletchingRecipe> packetCodec() {
        return PACKET_CODEC;
    }
}
