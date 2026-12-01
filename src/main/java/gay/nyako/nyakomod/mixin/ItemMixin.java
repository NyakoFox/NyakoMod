package gay.nyako.nyakomod.mixin;

import gay.nyako.nyakomod.NyakoComponents;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.tooltip.TooltipType;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.List;

@Mixin(Item.class)
public abstract class ItemMixin {
    @Inject(method = "appendTooltip", at = @At("HEAD"))
    private void injected(ItemStack stack, Item.TooltipContext context, List<Text> tooltip, TooltipType type, CallbackInfo ci) {
        if (stack.contains(NyakoComponents.PLAYER_MILK_SOURCE)) {
            var player = stack.get(NyakoComponents.PLAYER_MILK_SOURCE).player();
            tooltip.add(Text.translatable("item.nyakomod.milk_bucket.tooltip", player).formatted(Formatting.GRAY));
        }
    }
}
