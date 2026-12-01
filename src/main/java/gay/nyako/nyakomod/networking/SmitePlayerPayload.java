package gay.nyako.nyakomod.networking;

import gay.nyako.nyakomod.NyakoMod;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.packet.CustomPayload;

public record SmitePlayerPayload() implements CustomPayload {
    public static final SmitePlayerPayload INSTANCE = new SmitePlayerPayload();
    public static final Id<SmitePlayerPayload> ID = new Id<>(NyakoMod.id("smite_player"));
    public static final PacketCodec<PacketByteBuf, SmitePlayerPayload> CODEC = PacketCodec.unit(INSTANCE);

    @Override
    public Id<? extends CustomPayload> getId() {
        return ID;
    }

    @Environment(EnvType.CLIENT)
    public static void receive(SmitePlayerPayload payload, ClientPlayNetworking.Context context) {
        context.client().execute(() -> {
            context.player().addVelocity(0D, 5D, 0D);
        });
    }
}
