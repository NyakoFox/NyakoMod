package gay.nyako.nyakomod.networking;

import gay.nyako.nyakomod.NyakoMod;
import gay.nyako.nyakomod.block.NoteBlockPlusBlockEntity;
import gay.nyako.nyakomod.entity.MonitorEntity;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.network.packet.CustomPayload;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.Uuids;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;

import java.util.UUID;

import static gay.nyako.nyakomod.NyakoNetworking.downloadFile;

public record MonitorSetURLPayload(String url, UUID entity, int width, int height, boolean fillMode) implements CustomPayload {
    public static final Id<MonitorSetURLPayload> ID = new Id<>(NyakoMod.id("monitor_set_url"));
    public static final PacketCodec<PacketByteBuf, MonitorSetURLPayload> CODEC = PacketCodec.tuple(
            PacketCodecs.STRING,
            MonitorSetURLPayload::url,
            Uuids.PACKET_CODEC,
            MonitorSetURLPayload::entity,
            PacketCodecs.INTEGER,
            MonitorSetURLPayload::width,
            PacketCodecs.INTEGER,
            MonitorSetURLPayload::height,
            PacketCodecs.BOOL,
            MonitorSetURLPayload::fillMode,
            MonitorSetURLPayload::new
    );

    @Override
    public Id<? extends CustomPayload> getId() {
        return ID;
    }

    public void receive(ServerPlayNetworking.Context context) {
        context.server().execute(() -> {
            ServerWorld world = context.player().getServerWorld();
            var entity = world.getEntity(entity());

            if (entity instanceof MonitorEntity monitorEntity) {
                monitorEntity.setURL(url());
                monitorEntity.setMonitorWidth(MathHelper.clamp(width, 1, 16));
                monitorEntity.setMonitorHeight(MathHelper.clamp(height, 1, 16));
                monitorEntity.setMonitorFillMode(fillMode);
            }
        });
    }
}
