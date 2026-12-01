package gay.nyako.nyakomod;

import gay.nyako.nyakomod.networking.*;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.util.Identifier;

import java.net.URL;
import java.net.URLConnection;
import java.nio.charset.StandardCharsets;

public class NyakoNetworking {
    // Setting monitor URLs
    public static final Identifier MONITOR_SET_URL = NyakoMod.id("set_monitor_sprite");
    public static final Identifier MONITOR_MOVE = NyakoMod.id("monitor_move");

    public static void registerPayloads() {
        // Server -> client
        PayloadTypeRegistry.playS2C().register(FlashbangPlayerPayload.ID, FlashbangPlayerPayload.CODEC);
        PayloadTypeRegistry.playS2C().register(SmitePlayerPayload.ID, SmitePlayerPayload.CODEC);

        // Client -> server
        PayloadTypeRegistry.playC2S().register(KillBindPayload.ID, KillBindPayload.CODEC);
        PayloadTypeRegistry.playC2S().register(ShopPurchasePayload.ID, ShopPurchasePayload.CODEC);
        PayloadTypeRegistry.playC2S().register(InventoryRightClickPayload.ID, InventoryRightClickPayload.CODEC);
        PayloadTypeRegistry.playC2S().register(SetPetSpriteSettingsPayload.ID, SetPetSpriteSettingsPayload.CODEC);
        PayloadTypeRegistry.playC2S().register(MonitorSetURLPayload.ID, MonitorSetURLPayload.CODEC);
        PayloadTypeRegistry.playC2S().register(MonitorMovePayload.ID, MonitorMovePayload.CODEC);
        PayloadTypeRegistry.playC2S().register(NoteBlockPlusPayload.ID, NoteBlockPlusPayload.CODEC);
    }


    @Environment(EnvType.CLIENT)
    public static void registerReceiversClient() {
        ClientPlayNetworking.registerGlobalReceiver(FlashbangPlayerPayload.ID, FlashbangPlayerPayload::receive);
        ClientPlayNetworking.registerGlobalReceiver(SmitePlayerPayload.ID, SmitePlayerPayload::receive);
    }

    public static void registerServerReceivers() {
        ServerPlayNetworking.registerGlobalReceiver(KillBindPayload.ID, KillBindPayload::receive);
        ServerPlayNetworking.registerGlobalReceiver(ShopPurchasePayload.ID, ShopPurchasePayload::receive);
        ServerPlayNetworking.registerGlobalReceiver(InventoryRightClickPayload.ID, InventoryRightClickPayload::receive);
        ServerPlayNetworking.registerGlobalReceiver(SetPetSpriteSettingsPayload.ID, SetPetSpriteSettingsPayload::receive);
        ServerPlayNetworking.registerGlobalReceiver(MonitorSetURLPayload.ID, MonitorSetURLPayload::receive);
        ServerPlayNetworking.registerGlobalReceiver(MonitorMovePayload.ID, MonitorMovePayload::receive);
        ServerPlayNetworking.registerGlobalReceiver(NoteBlockPlusPayload.ID, NoteBlockPlusPayload::receive);
    }

    public static String downloadFile(String urlPath) {
        URL url;

        try {
            url = new URL(urlPath);
            URLConnection connection = url.openConnection();
            connection.setRequestProperty("User-Agent", "NyakoMod");
            connection.connect();
            return new String(connection.getInputStream().readAllBytes(), StandardCharsets.UTF_8);
        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }
}
