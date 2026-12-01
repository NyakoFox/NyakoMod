package gay.nyako.nyakomod.mixin;

import net.minecraft.component.DataComponentTypes;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

@Mixin(value = DataComponentTypes.class)
public abstract class DataComponentTypesMixin {
    // Raise the stack limit from 99 to 100!

    @ModifyArg(
            method = "method_58570",
            at = @At(value = "INVOKE", target = "Lnet/minecraft/util/dynamic/Codecs;rangedInt(II)Lcom/mojang/serialization/Codec;"),
            index = 1
    )
    private static int raiseItemStackLimit(int i) {
        return 100;
    }
}