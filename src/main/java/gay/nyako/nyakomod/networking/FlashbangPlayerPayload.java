package gay.nyako.nyakomod.networking;

import gay.nyako.nyakomod.NyakoMod;
import gay.nyako.nyakomod.NyakoSoundEvents;
import gay.nyako.nyakomod.access.ClientPlayerEntityAccess;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.network.packet.CustomPayload;

public record FlashbangPlayerPayload(double strength) implements CustomPayload {
    public static final Id<FlashbangPlayerPayload> ID = new CustomPayload.Id<>(NyakoMod.id("flashbang_player"));
    public static final PacketCodec<PacketByteBuf, FlashbangPlayerPayload> CODEC = PacketCodec.tuple(
            PacketCodecs.DOUBLE,
            FlashbangPlayerPayload::strength,
            FlashbangPlayerPayload::new
    );

    @Override
    public Id<? extends CustomPayload> getId() {
        return ID;
    }

    @Environment(EnvType.CLIENT)
    public static void receive(FlashbangPlayerPayload payload, ClientPlayNetworking.Context context) {
        context.client().execute(() -> {
            context.player().playSound(NyakoSoundEvents.FLASHBANG, 1.0f, 1.0f);
            ((ClientPlayerEntityAccess) context.player()).setFlashbangDistance((float) payload.strength());
            ((ClientPlayerEntityAccess) context.player()).setFlashbangStrength(1);
        });
    }
}
