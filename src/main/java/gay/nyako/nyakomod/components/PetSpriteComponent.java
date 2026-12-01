package gay.nyako.nyakomod.components;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;

public record PetSpriteComponent(String url, float size, boolean still) {
    public static final PetSpriteComponent DEFAULT = new PetSpriteComponent("", 2.0f, false);

    public PetSpriteComponent() {
        this("", 2.0f, false);
    }

    public static final Codec<PetSpriteComponent> CODEC = RecordCodecBuilder.create(instance -> instance.group(
            Codec.STRING.fieldOf("url").forGetter(PetSpriteComponent::url),
            Codec.FLOAT.fieldOf("size").forGetter(PetSpriteComponent::size),
            Codec.BOOL.fieldOf("still").forGetter(PetSpriteComponent::still)
    ).apply(instance, PetSpriteComponent::new));

    public static final PacketCodec<RegistryByteBuf, PetSpriteComponent> PACKET_CODEC = PacketCodec.tuple(
            PacketCodecs.STRING,
            PetSpriteComponent::url,
            PacketCodecs.FLOAT,
            PetSpriteComponent::size,
            PacketCodecs.BOOL,
            PetSpriteComponent::still,
            PetSpriteComponent::new
    );

}
