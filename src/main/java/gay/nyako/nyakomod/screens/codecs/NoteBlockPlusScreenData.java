package gay.nyako.nyakomod.screens.codecs;

import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.util.math.BlockPos;

public record NoteBlockPlusScreenData(BlockPos blockPos) {
    public static final PacketCodec<RegistryByteBuf, NoteBlockPlusScreenData> PACKET_CODEC =
            PacketCodec.tuple(BlockPos.PACKET_CODEC, NoteBlockPlusScreenData::blockPos, NoteBlockPlusScreenData::new);
}
