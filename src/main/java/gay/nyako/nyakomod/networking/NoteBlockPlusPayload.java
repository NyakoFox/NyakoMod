package gay.nyako.nyakomod.networking;

import gay.nyako.nyakomod.NyakoComponents;
import gay.nyako.nyakomod.NyakoItems;
import gay.nyako.nyakomod.NyakoMod;
import gay.nyako.nyakomod.block.NoteBlockPlusBlockEntity;
import gay.nyako.nyakomod.components.PetSpriteComponent;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.network.packet.CustomPayload;
import net.minecraft.util.math.BlockPos;

import static gay.nyako.nyakomod.NyakoNetworking.downloadFile;

public record NoteBlockPlusPayload(BlockPos pos, String url) implements CustomPayload {
    public static final Id<NoteBlockPlusPayload> ID = new Id<>(NyakoMod.id("nbp_settings"));
    public static final PacketCodec<PacketByteBuf, NoteBlockPlusPayload> CODEC = PacketCodec.tuple(
            BlockPos.PACKET_CODEC,
            NoteBlockPlusPayload::pos,
            PacketCodecs.STRING,
            NoteBlockPlusPayload::url,
            NoteBlockPlusPayload::new
    );

    @Override
    public Id<? extends CustomPayload> getId() {
        return ID;
    }

    public void receive(ServerPlayNetworking.Context context) {
        context.server().execute(() -> {
            if (!context.player().getWorld().isOutOfHeightLimit(pos)) {
                var blockEntity = context.player().getWorld().getBlockEntity(pos);

                if (blockEntity instanceof NoteBlockPlusBlockEntity noteEntity) {
                    var contents = downloadFile(url);
                    if (contents != null && contents.startsWith("X:")) {
                        noteEntity.songContents = contents;
                        noteEntity.markDirty();
                    }
                }
            }
        });
    }
}
