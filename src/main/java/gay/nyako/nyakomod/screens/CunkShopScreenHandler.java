package gay.nyako.nyakomod.screens;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import gay.nyako.nyakomod.CunkShop;
import gay.nyako.nyakomod.NyakoScreenHandlers;
import gay.nyako.nyakomod.block.codecs.GenericShopBlockData;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.screen.ScreenHandlerContext;
import net.minecraft.util.Identifier;

public class CunkShopScreenHandler extends ScreenHandler {
    public final ScreenHandlerContext context;
    public Identifier shopId;

    public CunkShopScreenHandler(int syncId, PlayerInventory inventory, GenericShopBlockData data) {
        this(syncId, inventory, ScreenHandlerContext.EMPTY);
        shopId = data.shopId();
        var json = data.string();

        var shopData = new ShopData(shopId);

        // Use GSon to parse the JSON file into a JsonObject
        JsonObject shopJson = JsonParser.parseString(json).getAsJsonObject();
        CunkShop.loadShopModelFromJson(shopJson, shopData, inventory.player.getWorld().getRegistryManager());
    }

    public CunkShopScreenHandler(int syncId, PlayerInventory inventory, ScreenHandlerContext context) {
        super(NyakoScreenHandlers.CUNK_SHOP_SCREEN_HANDLER_TYPE, syncId);
        this.context = context;
        enableSyncing();
    }

    @Override
    public ItemStack quickMove(PlayerEntity player, int index) {
        return null;
    }

    @Override
    public boolean canUse(PlayerEntity player) {
        return true;
    }


}
