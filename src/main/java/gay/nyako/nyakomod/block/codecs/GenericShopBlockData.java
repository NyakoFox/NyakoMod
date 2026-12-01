package gay.nyako.nyakomod.block.codecs;

import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.util.Identifier;

public record GenericShopBlockData(Identifier shopId, String string) {
    public static final PacketCodec<RegistryByteBuf, GenericShopBlockData> PACKET_CODEC = PacketCodec.tuple(Identifier.PACKET_CODEC, GenericShopBlockData::shopId, PacketCodecs.STRING, GenericShopBlockData::string, GenericShopBlockData::new);
}
