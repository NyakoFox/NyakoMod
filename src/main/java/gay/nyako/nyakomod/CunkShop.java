package gay.nyako.nyakomod;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.JsonOps;
import gay.nyako.nyakomod.block.codecs.GenericShopBlockData;
import gay.nyako.nyakomod.screens.CunkShopScreenHandler;
import gay.nyako.nyakomod.screens.ShopData;
import gay.nyako.nyakomod.screens.ShopEntries;
import gay.nyako.nyakomod.screens.ShopEntry;
import net.fabricmc.fabric.api.screenhandler.v1.ExtendedScreenHandlerFactory;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.entity.projectile.FireworkRocketEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.nbt.NbtHelper;
import net.minecraft.registry.Registries;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.screen.ScreenHandlerContext;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.minecraft.world.World;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.Optional;

public class CunkShop {


    public static void openShop(PlayerEntity player, World world, Identifier shop) {
        player.openHandledScreen(new ExtendedScreenHandlerFactory() {
            @Override
            public Object getScreenOpeningData(ServerPlayerEntity player) {
                var string = ShopEntries.savedJson.get(shop).toString();
                return new GenericShopBlockData(shop, string);
            }

            @Override
            public Text getDisplayName() {
                return Text.literal("Shop");
            }

            @Override
            public @NotNull ScreenHandler createMenu(int syncId, PlayerInventory inv, PlayerEntity player) {
                return new CunkShopScreenHandler(syncId, inv, ScreenHandlerContext.create(world, player.getBlockPos()));
            }
        });
    }

    public static void storeShopModelJson(JsonObject shopJson, Identifier shop) {
        ShopEntries.savedJson.put(shop, shopJson);
    }

    public static ArrayList<ItemStack> loadItemStacksFromJson(JsonArray items, RegistryWrapper.WrapperLookup registries) {
        var stacks = new ArrayList<ItemStack>();
        var ops = registries.getOps(JsonOps.INSTANCE);
        items.forEach(item -> {
            DataResult<ItemStack> result = ItemStack.CODEC.parse(ops, item.getAsJsonObject());
            stacks.add(result.getOrThrow());
        });
        return stacks;
    }

    public static void loadShopModelFromJson(JsonObject shopJson, ShopData shopData, RegistryWrapper.WrapperLookup registries) {
        shopData.name = Text.Serialization.fromJsonTree(shopJson.get("name"), registries);
        shopJson.getAsJsonArray("entries").forEach(entry -> {
            JsonObject entryJson = entry.getAsJsonObject();
            var stacks = loadItemStacksFromJson(entryJson.getAsJsonArray("items"), registries);
            shopData.add(
                    new ShopEntry(
                            stacks,
                            entryJson.get("price").getAsInt(),
                            Text.Serialization.fromJsonTree(entryJson.get("name"), registries),
                            Text.Serialization.fromJsonTree(entryJson.get("description"), registries),
                            entryJson.get("pack") == null ? null : entryJson.get("pack").getAsString()
                    )
            );
        });

        ShopEntries.register(shopData);
    }
}
