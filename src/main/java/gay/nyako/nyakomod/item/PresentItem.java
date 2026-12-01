package gay.nyako.nyakomod.item;

import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.ContainerComponent;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.tooltip.TooltipType;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.nbt.NbtList;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.stat.Stats;
import net.minecraft.text.Text;
import net.minecraft.util.Hand;
import net.minecraft.util.TypedActionResult;
import net.minecraft.world.World;

import java.util.ArrayList;
import java.util.List;

public class PresentItem extends Item {

    public PresentItem(Settings settings) {
        super(settings.component(DataComponentTypes.CONTAINER, ContainerComponent.DEFAULT));
    }

    public static void addToPresent(ItemStack present, ItemStack newStack) {
        if (newStack.isEmpty() || !newStack.getItem().canBeNested()) {
            return;
        }

        ContainerComponent component = present.getOrDefault(DataComponentTypes.CONTAINER, ContainerComponent.DEFAULT);
        ArrayList<ItemStack> items = new ArrayList<>(component.streamNonEmpty().toList());

        items.add(newStack.copy());

        present.set(DataComponentTypes.CONTAINER, ContainerComponent.fromStacks(items));
    }

    @Override
    public boolean canBeNested() {
        return false;
    }

    @Override
    public TypedActionResult<ItemStack> use(World world, PlayerEntity user, Hand hand) {
        ItemStack itemStack = user.getStackInHand(hand);
        if (world.isClient()) return TypedActionResult.success(itemStack);
        user.playSoundToPlayer(SoundEvents.ENTITY_ITEM_PICKUP, SoundCategory.MASTER, 0.2f, ((user.getRandom().nextFloat() - user.getRandom().nextFloat()) * 0.7f + 1.0f) * 2.0f);

        user.setStackInHand(hand, ItemStack.EMPTY);

        PresentItem.dropAllItems(itemStack, user);
        user.incrementStat(Stats.USED.getOrCreateStat(this));
        return TypedActionResult.success(itemStack, true);
    }

    private static void dropAllItems(ItemStack stack, PlayerEntity player) {
        ContainerComponent component = stack.getOrDefault(DataComponentTypes.CONTAINER, ContainerComponent.DEFAULT);

        component.iterateNonEmpty().forEach(itemStack -> {
            if (!player.giveItemStack(itemStack)) {
                player.dropItem(itemStack, true);
            }
        });

        stack.remove(DataComponentTypes.CONTAINER);
    }

    @Override
    public void appendTooltip(ItemStack stack, TooltipContext context, List<Text> tooltip, TooltipType type) {
        tooltip.add(Text.literal("§7§oRight-click to open this present!"));
    }
}
