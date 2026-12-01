package gay.nyako.nyakomod.mixin;

import gay.nyako.nyakomod.utils.InventoryUtils;
import gay.nyako.nyakomod.utils.ShulkerUtils;
import net.minecraft.block.AbstractBlock;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.inventory.StackReference;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.screen.slot.Slot;
import net.minecraft.util.ClickType;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = ItemStack.class)
public abstract class ItemStackMixin {
    // Raise the stack limit from 99 to 100!

    @ModifyArg(
            method = "method_57371",
            at = @At(value = "INVOKE", target = "Lnet/minecraft/util/dynamic/Codecs;rangedInt(II)Lcom/mojang/serialization/Codec;"),
            index = 1
    )
    private static int raiseItemStackLimit(int i) {
        return 100;
    }



    @Inject(at = @At("HEAD"), method = "onClicked(Lnet/minecraft/item/ItemStack;Lnet/minecraft/screen/slot/Slot;Lnet/minecraft/util/ClickType;Lnet/minecraft/entity/player/PlayerEntity;Lnet/minecraft/inventory/StackReference;)Z", cancellable = true)
    public void onClicked(ItemStack heldStack, Slot slot, ClickType clickType, PlayerEntity player, StackReference cursorStackReference, CallbackInfoReturnable<Boolean> cir) {
        var stack = (ItemStack)(Object)this;
        if (clickType == ClickType.RIGHT && stack.getCount() == 1) {
            if (stack.isOf(Items.ENDER_CHEST)) {
                InventoryUtils.openEnderChest(slot, player);
                cir.setReturnValue(true);
            } else if (ShulkerUtils.IsShulkerBox(stack)) {
                InventoryUtils.openShulkerBox(slot, player);
                cir.setReturnValue(true);
            }
        }
    }
}