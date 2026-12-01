package gay.nyako.nyakomod.screens;

import gay.nyako.nyakomod.NyakoComponents;
import gay.nyako.nyakomod.NyakoItems;
import gay.nyako.nyakomod.NyakoMod;
import gay.nyako.nyakomod.NyakoScreenHandlers;
import gay.nyako.nyakomod.screens.codecs.IconScreenData;
import io.wispforest.owo.client.screens.ScreenUtils;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.inventory.Inventory;
import net.minecraft.inventory.SimpleInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.screen.ScreenHandlerContext;
import net.minecraft.screen.ScreenHandlerType;
import net.minecraft.screen.slot.Slot;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.Identifier;
import net.minecraft.util.Pair;
import org.json.JSONObject;

import java.util.List;

public class IconScreenHandler extends ScreenHandler {

    private final ScreenHandlerContext context;
    long lastTakeTime;
    Slot inputSlot;
    Slot copySlot;
    Runnable contentsChangedListener = () -> {};
    public final Inventory inventory = new SimpleInventory(2) {
        @Override
        public void markDirty() {
            super.markDirty();
            updateToClient();
            onContentChanged(this);
            contentsChangedListener.run();
        }
    };

    public IconScreenHandler(int syncId, PlayerInventory inventory) {
        this(syncId, inventory, ScreenHandlerContext.EMPTY);
    }

    private void copyStackToBase(ItemStack inputStack, ItemStack copyStack)
    {
        if (copyStack.isEmpty()) return;

        if (copyStack.isOf(NyakoItems.BLUEPRINT))
        {
            // Blueprints are special!

            if (copyStack.contains(NyakoComponents.BLUEPRINT_CUSTOM_NAME))
            {
                inputStack.set(DataComponentTypes.CUSTOM_NAME, copyStack.get(NyakoComponents.BLUEPRINT_CUSTOM_NAME));
            }
            else
            {
                inputStack.remove(DataComponentTypes.CUSTOM_NAME);
            }

            if (copyStack.contains(NyakoComponents.BLUEPRINT_CUSTOM_MODEL))
            {
                inputStack.set(NyakoComponents.CUSTOM_MODEL, copyStack.get(NyakoComponents.BLUEPRINT_CUSTOM_MODEL));
            }
            else
            {
                inputStack.remove(NyakoComponents.CUSTOM_MODEL);
            }

            if (copyStack.contains(NyakoComponents.BLUEPRINT_LORE))
            {
                inputStack.set(NyakoComponents.BLUEPRINT_LORE, copyStack.get(NyakoComponents.BLUEPRINT_LORE));
            }
            else
            {
                inputStack.remove(NyakoComponents.BLUEPRINT_LORE);
            }
            return;
        }

        Identifier copyID = copyStack.getOrDefault(NyakoComponents.CUSTOM_MODEL, Registries.ITEM.getId(copyStack.getItem()));
        inputStack.set(NyakoComponents.CUSTOM_MODEL, copyID);
    }

    public IconScreenHandler(int syncId, PlayerInventory inventory, ScreenHandlerContext context) {
        super(NyakoScreenHandlers.ICON_SCREEN_HANDLER_TYPE, syncId);
        int i;
        this.context = context;
        this.inputSlot = this.addSlot(new Slot(this.inventory, 0, 143 - 2 - 32 + 2, 33 + 2) {
            @Override
            public boolean canInsert(ItemStack stack) {
                return true;
            }

            @Override
            public void setStack(ItemStack inputStack) {
                var oldStack = inventory.getStack(0);
                var copyStack = inventory.getStack(1);

                if (oldStack.isEmpty() && !inputStack.isEmpty()) {
                    // We're filling the slot for the first time.
                    if (copyStack.isEmpty()) {
                        // Let's reset our model ID, cause we don't want to copy anything
                        inputStack.remove(NyakoComponents.CUSTOM_MODEL);
                    }
                    else
                    {
                        // Copying something!
                        copyStackToBase(inputStack, copyStack);
                    }
                }
                super.setStack(inputStack);
            }

            @Override
            public void onTakeItem(PlayerEntity player, ItemStack stack) {
                context.run((world, pos) -> {
                    long l = world.getTime();
                    if (lastTakeTime != l) {
                        world.playSound(null, pos, SoundEvents.UI_STONECUTTER_TAKE_RESULT, SoundCategory.BLOCKS, 1.0f, 1.0f);
                        lastTakeTime = l;
                    }
                });
                super.onTakeItem(player, stack);
            }
        });

        this.copySlot = this.addSlot(new Slot(this.inventory, 1, 143 - 2 + 3, 33 + 2) {
            @Override
            public boolean canInsert(ItemStack stack) {
                return true;
            }

            @Override
            public void setStack(ItemStack copyStack) {
                super.setStack(copyStack);

                var inputStack = inventory.getStack(0);
                if (!inputStack.isEmpty()) {
                    copyStackToBase(inputStack, copyStack);
                }
            }

            @Override
            public void onTakeItem(PlayerEntity player, ItemStack stack) {
                context.run((world, pos) -> {
                    // Well, seems like we don't want to copy anything.
                    // (TODO: This might be weird with blueprints, since they apply more than just model...)
                    var inputStack = inventory.getStack(0);
                    inputStack.remove(NyakoComponents.CUSTOM_MODEL);
                });
                super.onTakeItem(player, stack);
            }
        });
        for (i = 0; i < 3; ++i) {
            for (int j = 0; j < 9; ++j) {
                this.addSlot(new Slot(inventory, j + i * 9 + 9, 8 + j * 18, 84 + i * 18));
            }
        }
        for (i = 0; i < 9; ++i) {
            this.addSlot(new Slot(inventory, i, 8 + i * 18, 142));
        }
    }

    @Override
    public boolean canUse(PlayerEntity player) {
        return true;
    }

    public boolean canCraft() {
        return inputSlot.hasStack();
    }

    @Override
    public ScreenHandlerType<?> getType() {
        return NyakoScreenHandlers.ICON_SCREEN_HANDLER_TYPE;
    }

    public void setContentsChangedListener(Runnable contentsChangedListener) {
        this.contentsChangedListener = contentsChangedListener;
    }
    @Override
    public ItemStack quickMove(PlayerEntity player, int index) {
        return ScreenUtils.handleSlotTransfer(this, index, 1);
    }

    @Override
    public void onClosed(PlayerEntity player) {
        super.onClosed(player);
        this.context.run((world, pos) -> {
            this.dropInventory(player, inventory);
        });
    }
}