package gay.nyako.nyakomod.inventory;

import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.ContainerComponent;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.inventory.Inventories;
import net.minecraft.inventory.SimpleInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.nbt.NbtElement;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.collection.DefaultedList;

import java.util.Arrays;

public class ShulkerBoxInventory extends SimpleInventory {
    public final ItemStack itemStack;
    protected static final int SIZE = 27;

    static final String NBT_TAG = "BlockEntityTag";
    static final String NBT_ITEMS = "Items";

    public ShulkerBoxInventory(ItemStack stack) {
        super(getContents(stack));
        itemStack = stack;
    }

    static boolean hasItemsNbt(NbtCompound nbt) {
        return nbt.contains(NBT_ITEMS, NbtElement.LIST_TYPE);
    }

    static DefaultedList<ItemStack> defaultContents() {
        return DefaultedList.ofSize(SIZE, ItemStack.EMPTY);
    }

    public static ItemStack[] getContents(ItemStack stack) {
        ContainerComponent component = stack.get(DataComponentTypes.CONTAINER);

        DefaultedList<ItemStack> contents = defaultContents();

        if (component != null) {
            component.copyTo(contents);
        }

        return contents.toArray(new ItemStack[0]);
    }

    @Override
    public void markDirty() {
        super.markDirty();

        itemStack.set(
                DataComponentTypes.CONTAINER,
                ContainerComponent.fromStacks(Arrays.asList(getContents(itemStack)))
        );
    }

    @Override
    public void onClose(PlayerEntity player) {
        var pos = player.getPos();
        var world = player.getWorld();

        world.playSound(null, pos.getX() + 0.5, pos.getY() + 0.5, pos.getZ() + 0.5, SoundEvents.BLOCK_SHULKER_BOX_CLOSE, SoundCategory.BLOCKS, 0.5f, world.random.nextFloat() * 0.1f + 0.9f);

        markDirty();
    }
}
