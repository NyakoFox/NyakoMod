package gay.nyako.nyakomod.item;

import gay.nyako.nyakomod.NyakoItems;
import gay.nyako.nyakomod.NyakoSoundEvents;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.NbtComponent;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.inventory.StackReference;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.tooltip.TooltipType;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.screen.slot.Slot;
import net.minecraft.sound.SoundCategory;
import net.minecraft.text.Text;
import net.minecraft.util.ActionResult;
import net.minecraft.util.ClickType;
import net.minecraft.util.Hand;
import net.minecraft.util.TypedActionResult;
import net.minecraft.world.World;

import java.util.List;

public class BagOfCoinsItem extends Item {
    public static boolean EMPTYING_BAG = false;

    public BagOfCoinsItem(Settings settings) {
        super(settings);
    }

    @Override
    public boolean onClicked(ItemStack stack, ItemStack otherStack, Slot slot, ClickType clickType, PlayerEntity player, StackReference cursorStackReference) {
        if (!otherStack.isEmpty()) {
            if (otherStack.isOf(NyakoItems.COPPER_COIN) ||
                    otherStack.isOf(NyakoItems.GOLD_COIN) ||
                    otherStack.isOf(NyakoItems.EMERALD_COIN) ||
                    otherStack.isOf(NyakoItems.DIAMOND_COIN) ||
                    otherStack.isOf(NyakoItems.NETHERITE_COIN)) {

                player.playSoundToPlayer(NyakoSoundEvents.COIN_COLLECT, SoundCategory.MASTER, 0.7f, 1f);

                NbtComponent customData = stack.getComponents().getOrDefault(DataComponentTypes.CUSTOM_DATA, NbtComponent.DEFAULT);
                NbtCompound tag = customData.copyNbt();
                int copper = tag.getInt("copper");
                int gold = tag.getInt("gold");
                int emerald = tag.getInt("emerald");
                int diamond = tag.getInt("diamond");
                int netherite = tag.getInt("netherite");

                if (otherStack.isOf(NyakoItems.COPPER_COIN)) {
                    copper += otherStack.getCount();
                }
                if (otherStack.isOf(NyakoItems.GOLD_COIN)) {
                    gold += otherStack.getCount();
                }
                if (otherStack.isOf(NyakoItems.EMERALD_COIN)) {
                    emerald += otherStack.getCount();
                }
                if (otherStack.isOf(NyakoItems.DIAMOND_COIN)) {
                    diamond += otherStack.getCount();
                }
                if (otherStack.isOf(NyakoItems.NETHERITE_COIN)) {
                    netherite += otherStack.getCount();
                }

                otherStack.setCount(0);

                tag.putInt("copper", copper);
                tag.putInt("gold", gold);
                tag.putInt("emerald", emerald);
                tag.putInt("diamond", diamond);
                tag.putInt("netherite", netherite);

                stack.set(DataComponentTypes.CUSTOM_DATA, NbtComponent.of(tag));

                rebalance(stack);
                return true;
            }
        }
        return super.onClicked(stack, otherStack, slot, clickType, player, cursorStackReference);
    }

    @Override
    public TypedActionResult<ItemStack> use(World world, PlayerEntity user, Hand hand) {
        ItemStack stack = user.getStackInHand(hand);
        NbtComponent customData = stack.getComponents().getOrDefault(DataComponentTypes.CUSTOM_DATA, NbtComponent.DEFAULT);

        NbtCompound tag = customData.copyNbt();
        int copper = tag.getInt("copper");
        int gold = tag.getInt("gold");
        int emerald = tag.getInt("emerald");
        int diamond = tag.getInt("diamond");
        int netherite = tag.getInt("netherite");

        if ((copper + gold + emerald + diamond + netherite) <= 0) {
            return super.use(world, user, hand);
        }

        EMPTYING_BAG = true;

        ItemStack copperStack = new ItemStack(NyakoItems.COPPER_COIN);
        copperStack.setCount(copper);

        ItemStack goldStack = new ItemStack(NyakoItems.GOLD_COIN);
        goldStack.setCount(gold);

        ItemStack emeraldStack = new ItemStack(NyakoItems.EMERALD_COIN);
        emeraldStack.setCount(emerald);

        ItemStack diamondStack = new ItemStack(NyakoItems.DIAMOND_COIN);
        diamondStack.setCount(diamond);

        ItemStack netheriteStack = new ItemStack(NyakoItems.NETHERITE_COIN);
        netheriteStack.setCount(netherite);

        if (copper    > 0) copper    = user.getInventory().addStack(copperStack);
        if (gold      > 0) gold      = user.getInventory().addStack(goldStack);
        if (emerald   > 0) emerald   = user.getInventory().addStack(emeraldStack);
        if (diamond   > 0) diamond   = user.getInventory().addStack(diamondStack);
        if (netherite > 0) netherite = user.getInventory().addStack(netheriteStack);

        user.playSoundToPlayer(NyakoSoundEvents.COIN_COLLECT, SoundCategory.MASTER, 0.7f, 1f);

        tag.putInt("copper", copper);
        tag.putInt("gold", gold);
        tag.putInt("emerald", emerald);
        tag.putInt("diamond", diamond);
        tag.putInt("netherite", netherite);

        stack.set(DataComponentTypes.CUSTOM_DATA, NbtComponent.of(tag));

        EMPTYING_BAG = false;

        return new TypedActionResult<>(ActionResult.SUCCESS, user.getStackInHand(hand));
    }

    public void rebalance(ItemStack stack) {
        NbtComponent customData = stack.getComponents().getOrDefault(DataComponentTypes.CUSTOM_DATA, NbtComponent.DEFAULT);
        NbtCompound tag = customData.copyNbt();
        rebalanceCoin(tag, "copper", "gold");
        rebalanceCoin(tag, "gold", "emerald");
        rebalanceCoin(tag, "emerald", "diamond");
        rebalanceCoin(tag, "diamond", "netherite");
        stack.set(DataComponentTypes.CUSTOM_DATA, NbtComponent.of(tag));
    }

    public void rebalanceCoin(NbtCompound tag, String key, String nextKey) {
        int value = tag.getInt(key);
        int nextValue = tag.getInt(nextKey);
        while (value >= 100) {
            value -= 100;
            nextValue += 1;
        }

        tag.putInt(key, value);
        tag.putInt(nextKey, nextValue);
    }

    @Override
    public void appendTooltip(ItemStack stack, TooltipContext context, List<Text> tooltip, TooltipType type) {
        NbtComponent customData = stack.getComponents().getOrDefault(DataComponentTypes.CUSTOM_DATA, NbtComponent.DEFAULT);
        NbtCompound tag = customData.copyNbt();

        int copper = tag.getInt("copper");
        int gold = tag.getInt("gold");
        int emerald = tag.getInt("emerald");
        int diamond = tag.getInt("diamond");
        int netherite = tag.getInt("netherite");

        if ((copper + gold + emerald + diamond + netherite) <= 0) {
            tooltip.add(Text.literal("§7§oThis bag is empty."));
        } else {
            tooltip.add(Text.literal("Copper: §6" + copper));
            tooltip.add(Text.literal("Gold: §e" + gold));
            tooltip.add(Text.literal("Emerald: §2" + emerald));
            tooltip.add(Text.literal("Diamond: §b" + diamond));
            tooltip.add(Text.literal("Netherite: §8" + netherite));
        }
    }
}
