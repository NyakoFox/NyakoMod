package gay.nyako.nyakomod.networking;

import gay.nyako.nyakomod.NyakoMod;
import gay.nyako.nyakomod.screens.ShopEntries;
import gay.nyako.nyakomod.utils.CunkCoinUtils;
import gay.nyako.nyakomod.utils.InventoryUtils;
import gay.nyako.nyakomod.utils.ShulkerUtils;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.network.packet.CustomPayload;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.util.Identifier;

public record InventoryRightClickPayload(int index) implements CustomPayload {
    public static final Id<InventoryRightClickPayload> ID = new Id<>(NyakoMod.id("inventory_right_click"));
    public static final PacketCodec<PacketByteBuf, InventoryRightClickPayload> CODEC = PacketCodec.tuple(
            PacketCodecs.INTEGER,
            InventoryRightClickPayload::index,
            InventoryRightClickPayload::new
    );

    @Override
    public Id<? extends CustomPayload> getId() {
        return ID;
    }

    public void receive(ServerPlayNetworking.Context context) {
        context.server().execute(() -> {
            var slot = context.player().currentScreenHandler.slots.get(this.index());
            var stack = slot.getStack();

            if (stack.isOf(Items.ENDER_CHEST)) {
                InventoryUtils.openEnderChest(slot, context.player());
            } else if (ShulkerUtils.IsShulkerBox(stack)) {
                // TODO: Fix this, adding items does NOT update the shulker box's content.
                //InventoryUtils.openShulkerBox(slot, context.player());
            }
        });
    }
}
