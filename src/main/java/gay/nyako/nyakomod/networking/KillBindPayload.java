package gay.nyako.nyakomod.networking;

import gay.nyako.nyakomod.NyakoMod;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.network.packet.CustomPayload;
import net.minecraft.registry.RegistryKeys;

public record KillBindPayload() implements CustomPayload {
    public static final KillBindPayload INSTANCE = new KillBindPayload();
    public static final Id<KillBindPayload> ID = new Id<>(NyakoMod.id("killbind"));
    public static final PacketCodec<PacketByteBuf, KillBindPayload> CODEC = PacketCodec.unit(INSTANCE);

    @Override
    public Id<? extends CustomPayload> getId() {
        return ID;
    }

    public void receive(ServerPlayNetworking.Context context) {
        context.server().execute(() -> {
            context.player().damage(new DamageSource(
                    context.player().getWorld().getRegistryManager()
                            .get(RegistryKeys.DAMAGE_TYPE)
                            .entryOf(NyakoMod.KILLBIND_DAMAGE_TYPE)), Float.MAX_VALUE);
        });
    }
}
