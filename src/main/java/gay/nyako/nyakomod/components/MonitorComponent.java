package gay.nyako.nyakomod.components;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;

public record MonitorComponent(int width, int height, String url) {
    public static final MonitorComponent DEFAULT = new MonitorComponent(1, 1, "");

    public MonitorComponent() {
        this(1, 1, "");
    }

    public static final Codec<MonitorComponent> CODEC = RecordCodecBuilder.create(instance -> instance.group(
            Codec.INT.fieldOf("width").forGetter(MonitorComponent::width),
            Codec.INT.fieldOf("height").forGetter(MonitorComponent::height),
            Codec.STRING.fieldOf("url").forGetter(MonitorComponent::url)
    ).apply(instance, MonitorComponent::new));

    public static final PacketCodec<RegistryByteBuf, MonitorComponent> PACKET_CODEC = PacketCodec.tuple(
            PacketCodecs.INTEGER,
            MonitorComponent::width,
            PacketCodecs.INTEGER,
            MonitorComponent::height,
            PacketCodecs.STRING,
            MonitorComponent::url,
            MonitorComponent::new
    );

}
