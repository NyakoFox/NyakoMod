package gay.nyako.nyakomod.block;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import gay.nyako.nyakomod.NyakoEntities;
import gay.nyako.nyakomod.NyakoComponents;
import gay.nyako.nyakomod.block.codecs.GenericShopBlockData;
import gay.nyako.nyakomod.screens.CunkShopScreenHandler;
import gay.nyako.nyakomod.screens.ShopEntries;
import net.fabricmc.fabric.api.screenhandler.v1.ExtendedScreenHandlerFactory;
import net.minecraft.block.BlockState;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.component.ComponentMap;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.screen.ScreenHandlerContext;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.BlockPos;
import org.jetbrains.annotations.NotNull;

public class GenericShopBlockEntity extends BlockEntity implements ExtendedScreenHandlerFactory {
    private Identifier shopId;

    public GenericShopBlockEntity(BlockPos pos, BlockState state) {
        super(NyakoEntities.GENERIC_SHOP_ENTITY, pos, state);
        shopId = Identifier.of("nyakomod", "main");
    }

    @Override
    public void readNbt(NbtCompound nbt, RegistryWrapper.WrapperLookup lookup) {
        super.readNbt(nbt, lookup);
        this.shopId = Identifier.tryParse(nbt.getString("shop_id"));
        if (this.shopId == null) {
            this.shopId = Identifier.of("nyakomod", "main");
        }
    }

    @Override
    public void writeNbt(NbtCompound nbt, RegistryWrapper.WrapperLookup lookup) {
        super.writeNbt(nbt, lookup);
        nbt.putString("shop_id", this.shopId.toString());
    }

    @Override
    protected void readComponents(ComponentsAccess components) {
        super.readComponents(components);
        Identifier id = components.get(NyakoComponents.SHOP_ID);
        if (id != null) {
            this.shopId = id;
        }
    }

    @Override
    protected void addComponents(ComponentMap.Builder componentMapBuilder) {
        super.addComponents(componentMapBuilder);
        componentMapBuilder.add(NyakoComponents.SHOP_ID, this.shopId);
    }

    @Override
    public Object getScreenOpeningData(ServerPlayerEntity player) {
        JsonObject shopJson = ShopEntries.savedJson.get(shopId);

        if (shopJson == null) {
            shopJson = new JsonObject(); // Fallback to an empty JSON object if not found
            shopJson.addProperty("name", "Invalid Shop");
            shopJson.add("entries", new JsonArray());
        }

        var string = shopJson.toString();

        return new GenericShopBlockData(shopId, string);
    }

    @Override
    public Text getDisplayName() {
        return Text.literal("Shop");
    }

    @Override
    public @NotNull ScreenHandler createMenu(int syncId, PlayerInventory inv, PlayerEntity player) {
        return new CunkShopScreenHandler(syncId, inv, ScreenHandlerContext.create(world, player.getBlockPos()));
    }
}