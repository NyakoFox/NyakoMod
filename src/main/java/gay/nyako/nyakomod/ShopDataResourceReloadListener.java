package gay.nyako.nyakomod;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import gay.nyako.nyakomod.screens.ShopData;
import gay.nyako.nyakomod.screens.ShopEntries;
import net.fabricmc.fabric.api.resource.SimpleSynchronousResourceReloadListener;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.resource.ResourceManager;
import net.minecraft.util.Identifier;

import java.io.InputStreamReader;

public class ShopDataResourceReloadListener implements SimpleSynchronousResourceReloadListener {
    private final RegistryWrapper.WrapperLookup registries;

    public ShopDataResourceReloadListener(RegistryWrapper.WrapperLookup registries) {
        this.registries = registries;
    }

    @Override
    public Identifier getFabricId() {
        return NyakoMod.id("shop");
    }

    @Override
    public void reload(ResourceManager manager) {
        ShopEntries.shops.clear();

        manager.findResources("shop", identifier -> identifier.getPath().endsWith(".json")).forEach((resourceId, resource) -> {
            try {
                var shopId = Identifier.of(
                        resourceId.getNamespace(),
                        resourceId.getPath().substring(5, resourceId.getPath().length() - 5)
                );

                // Use GSon to parse the JSON file into a JsonObject
                JsonObject shopJson = JsonParser.parseReader(new InputStreamReader(resource.getInputStream())).getAsJsonObject();
                var shopData = new ShopData(shopId);
                CunkShop.loadShopModelFromJson(shopJson, shopData, registries);
                CunkShop.storeShopModelJson(shopJson, shopId);
            } catch (Exception e) {
                NyakoMod.LOGGER.error("Error occurred while loading resource json " + resourceId, e);
            }
        });
    }
}
