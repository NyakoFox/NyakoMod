package gay.nyako.nyakomod.screens.codecs;

import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;

public record IconScreenData(String manifestJson) {
    public static final PacketCodec<RegistryByteBuf, IconScreenData> PACKET_CODEC =
            PacketCodec.tuple(PacketCodecs.STRING, IconScreenData::manifestJson, IconScreenData::new);
}
