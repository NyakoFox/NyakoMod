package gay.nyako.nyakomod.networking;

import gay.nyako.nyakomod.NyakoMod;
import gay.nyako.nyakomod.entity.MonitorEntity;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.network.packet.CustomPayload;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.Uuids;
import net.minecraft.util.math.MathHelper;

import java.util.UUID;

public record MonitorMovePayload(UUID entity, int offX, int offY, int offZ) implements CustomPayload {
    public static final Id<MonitorMovePayload> ID = new Id<>(NyakoMod.id("monitor_move"));
    public static final PacketCodec<PacketByteBuf, MonitorMovePayload> CODEC = PacketCodec.tuple(
            Uuids.PACKET_CODEC,
            MonitorMovePayload::entity,
            PacketCodecs.INTEGER,
            MonitorMovePayload::offX,
            PacketCodecs.INTEGER,
            MonitorMovePayload::offY,
            PacketCodecs.INTEGER,
            MonitorMovePayload::offZ,
            MonitorMovePayload::new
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
                monitorEntity.setOffset(offX, offY, offZ);
            }
        });
    }
}
