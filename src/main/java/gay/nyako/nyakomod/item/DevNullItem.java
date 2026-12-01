package gay.nyako.nyakomod.item;

import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.NbtComponent;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.inventory.StackReference;
import net.minecraft.item.Item;
import net.minecraft.item.Item.TooltipContext;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemUsageContext;
import net.minecraft.item.tooltip.TooltipType;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.screen.slot.Slot;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.sound.SoundEvents;
import net.minecraft.text.Text;
import net.minecraft.util.ActionResult;
import net.minecraft.util.ClickType;
import net.minecraft.util.Hand;
import net.minecraft.util.TypedActionResult;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.World;

import java.util.List;

public class DevNullItem extends Item {
    public DevNullItem(Settings settings) {
        super(settings);
    }

    @Override
    public boolean onClicked(ItemStack stack, ItemStack otherStack, Slot slot, ClickType clickType, PlayerEntity player, StackReference cursorStackReference) {
        if (clickType == ClickType.LEFT) {
            return false;
        }

        if (!otherStack.isEmpty()) {
            var nbt = getCustomData(stack);
            if (nbt.contains("stored_item")) {
                var stored = getStoredItem(stack, player.getWorld().getRegistryManager());
                if (stored == null || stored.isEmpty()) {
                    return false;
                }
                if (ItemStack.areItemsAndComponentsEqual(otherStack, stored)) {
                    nbt.putInt("stored_count", nbt.getInt("stored_count") + otherStack.getCount());
                    stack.set(DataComponentTypes.CUSTOM_DATA, NbtComponent.of(nbt));
                    otherStack.setCount(0);
                    return true;
                } else {
                    return false;
                }
            }

            var count = otherStack.getCount();
            otherStack.setCount(1);

            nbt.put("stored_item", otherStack.encode(player.getWorld().getRegistryManager()));
            nbt.putInt("stored_count", count);
            nbt.putInt("stored_max_count", otherStack.getMaxCount());
            stack.set(DataComponentTypes.CUSTOM_DATA, NbtComponent.of(nbt));
            otherStack.setCount(0);

            return true;
        } else {
            var nbt = getCustomData(stack);
            if (!nbt.contains("stored_item")) {
                return false;
            }

            var stored = getStoredItem(stack, player.getWorld().getRegistryManager());
            if (stored == null || stored.isEmpty()) {
                return false;
            }
            var count = nbt.getInt("stored_count");
            var extra = Math.min(64, count);

            var holdStack = stored.copy();
            holdStack.setCount(extra);
            nbt.putInt("stored_count", count - extra);

            stack.set(DataComponentTypes.CUSTOM_DATA, NbtComponent.of(nbt));
            dropContents(stack, player);
            cursorStackReference.set(holdStack);
            return true;
        }
    }

    public static ItemStack getStoredItem(ItemStack stack, net.minecraft.registry.RegistryWrapper.WrapperLookup registryLookup) {
        var nbt = getCustomData(stack);
        if (nbt.contains("stored_item")) {
            var stored = ItemStack.fromNbtOrEmpty(registryLookup, nbt.getCompound("stored_item"));
            return stored.isEmpty() ? null : stored;
        }

        return null;
    }

    public ItemUsageContext cloneWithNewStack(ItemUsageContext context, ItemStack stack) {
        return new ItemUsageContext(context.getWorld(), context.getPlayer(), context.getHand(), stack,
                new BlockHitResult(context.getHitPos(), context.getSide(), context.getBlockPos(), context.hitsInsideBlock()));
    }

    @Override
    public ActionResult useOnBlock(ItemUsageContext context) {
        var stack = context.getStack();

        var stored = getStoredItem(stack, context.getWorld().getRegistryManager());
        if (stored != null && !stored.isEmpty()) {
            var nbt = getCustomData(stack);
            if (nbt.getInt("stored_count") <= 0) {
                return ActionResult.FAIL;
            }

            var player = context.getPlayer();
            var hand = context.getHand();
            player.setStackInHand(hand, stored);
            var originalCount = stored.getCount();

            var newContext = cloneWithNewStack(context, stored);

            var result = stored.getItem().useOnBlock(newContext);

            var diff = originalCount - stored.getCount();
            player.setStackInHand(hand, stack);
            nbt.putInt("stored_count", nbt.getInt("stored_count") - diff);
            stack.set(DataComponentTypes.CUSTOM_DATA, NbtComponent.of(nbt));

            return result;
        } else {
            return super.useOnBlock(context);
        }
    }

    @Override
    public TypedActionResult<ItemStack> use(World world, PlayerEntity user, Hand hand) {
        ItemStack itemStack = user.getStackInHand(hand);

        return TypedActionResult.fail(itemStack);
    }

    private void playDropContentsSound(Entity entity) {
        entity.playSound(SoundEvents.ITEM_BUNDLE_DROP_CONTENTS, 0.8f, 0.8f + entity.getWorld().getRandom().nextFloat() * 0.4f);
    }

    private static boolean dropContents(ItemStack stack, PlayerEntity player) {
        NbtCompound nbtCompound = getCustomData(stack);
        if (!nbtCompound.contains("stored_item")) {
            return false;
        }
        if (player instanceof ServerPlayerEntity) {
            var stored = getStoredItem(stack, player.getWorld().getRegistryManager());
            if (stored == null || stored.isEmpty()) {
                return false;
            }
            var count = nbtCompound.getInt("stored_count");

            var extra = count % stored.getMaxCount();
            var extraStack = stored.copy();
            extraStack.setCount(extra);
            player.dropItem(extraStack, true);

            count -= extra;

            for (int i = 0; i < count; i += stored.getMaxCount()) {
                var dropStack = stored.copy();

                dropStack.setCount(stored.getMaxCount());

                player.dropItem(dropStack, true);
            }
        }
        nbtCompound.remove("stored_item");
        nbtCompound.remove("stored_count");
        nbtCompound.remove("stored_max_count");
        stack.set(DataComponentTypes.CUSTOM_DATA, NbtComponent.of(nbtCompound));
        return true;
    }

    @Override
    public void appendTooltip(ItemStack stack, TooltipContext context, List<Text> tooltip, TooltipType type) {
        NbtCompound tag = getCustomData(stack);
        if (tag.contains("stored_item")) {
            var stored = tag.getCompound("stored_item");
            var s = ItemStack.fromNbtOrEmpty(context.getRegistryLookup(), stored);
            tooltip.add(Text.translatable("Stored: %s", s.getName()));
            tooltip.add(Text.translatable("Count: %s", tag.getInt("stored_count")));
        }
    }

    @Override
    public int getItemBarColor(ItemStack stack) {
        return MathHelper.packRgb(255, 0, 0);
    }

    @Override
    public boolean isItemBarVisible(ItemStack stack) {
        return getCustomData(stack).contains("stored_item");
    }

    @Override
    public int getItemBarStep(ItemStack stack) {
        var nbt = getCustomData(stack);
        if (nbt.contains("stored_item")) {
            var max = nbt.getInt("stored_max_count");
            if (max <= 0) {
                return 0;
            }
            var storedCount = max - Math.min(max, nbt.getInt("stored_count"));

            return Math.round(13.0f - (float)storedCount * 13.0f / (float)max);
        }

        return 0;
    }

    private static NbtCompound getCustomData(ItemStack stack) {
        return stack.getOrDefault(DataComponentTypes.CUSTOM_DATA, NbtComponent.DEFAULT).copyNbt();
    }
}
