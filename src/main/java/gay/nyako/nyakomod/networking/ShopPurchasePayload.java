package gay.nyako.nyakomod.networking;

import gay.nyako.nyakomod.CunkShop;
import gay.nyako.nyakomod.NyakoMod;
import gay.nyako.nyakomod.screens.ShopEntries;
import gay.nyako.nyakomod.utils.CunkCoinUtils;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.item.ItemStack;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.network.packet.CustomPayload;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.util.Identifier;

public record ShopPurchasePayload(Identifier shop, int entry, int amount) implements CustomPayload {
    public static final Id<ShopPurchasePayload> ID = new Id<>(NyakoMod.id("shop_purchase"));
    public static final PacketCodec<PacketByteBuf, ShopPurchasePayload> CODEC = PacketCodec.tuple(
            Identifier.PACKET_CODEC,
            ShopPurchasePayload::shop,
            PacketCodecs.INTEGER,
            ShopPurchasePayload::entry,
            PacketCodecs.INTEGER,
            ShopPurchasePayload::amount,
            ShopPurchasePayload::new
    );

    @Override
    public Id<? extends CustomPayload> getId() {
        return ID;
    }

    public void receive(ServerPlayNetworking.Context context) {
        context.server().execute(() -> {
            var shop = ShopEntries.getShop(this.shop());
            if (shop == null) {
                return;
            }

            ServerPlayerEntity player = context.player();

            var shopJson = ShopEntries.savedJson.get(this.shop());
            if (shopJson == null || entry < 0 || entry >= shop.entries.size() || amount < 1 || amount > 128) {
                return;
            }

            var jsonEntries = shopJson.getAsJsonArray("entries");
            if (entry >= jsonEntries.size()) {
                return;
            }

            var currentEntry = shop.entries.get(entry);
            var cost = (long) currentEntry.price() * amount;
            var entryJson = jsonEntries.get(entry).getAsJsonObject();
            var stacks = CunkShop.loadItemStacksFromJson(
                    entryJson.getAsJsonArray("items"),
                    player.getWorld().getRegistryManager()
            );

            var count = CunkCoinUtils.countInventoryCoins(player.getInventory()) + CunkCoinUtils.countInventoryCoins(player.getEnderChestInventory());
            if (count < cost) {
                return;
            }

            CunkCoinUtils.removeCoins(player, cost);
            player.getInventory().markDirty();
            player.getInventory().updateItems();

            if (player.playerScreenHandler != null) {
                player.playerScreenHandler.sendContentUpdates();
                player.playerScreenHandler.syncState();
                player.playerScreenHandler.updateToClient();
            }
            if (player.currentScreenHandler != null) {
                player.currentScreenHandler.sendContentUpdates();
                player.currentScreenHandler.syncState();
                player.currentScreenHandler.updateToClient();
            }

            for (ItemStack stack : stacks) {
                for (int i = 0; i < amount; i++) {
                    player.getInventory().offerOrDrop(stack.copy());
                }
            }
        });
    }
}
