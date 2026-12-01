package gay.nyako.nyakomod.item;

import gay.nyako.nyakomod.NyakoComponents;
import gay.nyako.nyakomod.NyakoSoundEvents;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.inventory.StackReference;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.tooltip.TooltipType;
import net.minecraft.screen.slot.Slot;
import net.minecraft.sound.SoundCategory;
import net.minecraft.text.Text;
import net.minecraft.util.ClickType;
import net.minecraft.util.Formatting;
import net.minecraft.world.World;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public class EncumberingStoneItem extends Item {
    public final boolean unlockable;

    public EncumberingStoneItem(Settings settings, boolean unlockable) {
        super(settings.component(NyakoComponents.ENCUMBERING_STONE_LOCKED, true));

        this.unlockable = unlockable;
    }

    @Override
    public boolean onClicked(ItemStack stack, ItemStack otherStack, Slot slot, ClickType clickType, PlayerEntity player, StackReference cursorStackReference) {
        if (!unlockable) {
            return false;
        }

        if (clickType == ClickType.LEFT) {
            return false;
        }

        if (otherStack.isEmpty()) {
            if (stack.getOrDefault(NyakoComponents.ENCUMBERING_STONE_LOCKED, true)) {
                stack.set(NyakoComponents.ENCUMBERING_STONE_LOCKED, false);
                player.playSoundToPlayer(NyakoSoundEvents.UNLOCK, SoundCategory.MASTER, 1f, 0.9f);
            } else {
                stack.set(NyakoComponents.ENCUMBERING_STONE_LOCKED, true);
                player.playSoundToPlayer(NyakoSoundEvents.UNLOCK, SoundCategory.MASTER, 1f, 1.1f);
            }

            return true;
        }

        return false;
    }

    @Override
    public void appendTooltip(ItemStack stack, TooltipContext context, List<Text> tooltip, TooltipType type) {
        if (unlockable) {
            tooltip.add(Text.literal("Prevents item pickups while locked").formatted(Formatting.GRAY));
            if (stack.getOrDefault(NyakoComponents.ENCUMBERING_STONE_LOCKED, true)) {
                tooltip.add(Text.literal("Right Click to unlock").formatted(Formatting.GRAY));
            } else {
                tooltip.add(Text.literal("Right Click to lock").formatted(Formatting.GRAY));
            }
        } else {
            tooltip.add(Text.literal("Prevents item pickups").formatted(Formatting.GRAY));
        }
        tooltip.add(Text.literal("'You are over-encumbered'").formatted(Formatting.GRAY));
    }

    @Override
    public Text getName(ItemStack stack) {
        if (unlockable) {
            if (!stack.getOrDefault(NyakoComponents.ENCUMBERING_STONE_LOCKED, true)) {
                return Text.translatable("item.nyakomod.encumbering_stone.unlocked");
            }
        }
        return Text.translatable(this.getTranslationKey());
    }
}
