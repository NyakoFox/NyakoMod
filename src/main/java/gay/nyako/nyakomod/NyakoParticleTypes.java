package gay.nyako.nyakomod;

import net.fabricmc.fabric.api.particle.v1.FabricParticleTypes;
import net.minecraft.particle.SimpleParticleType;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;

public class NyakoParticleTypes {
    public static final SimpleParticleType ECHO_PORTAL = register("echo_portal", true);

    public static SimpleParticleType register(String id, boolean alwaysSpawn) {
        return Registry.register(Registries.PARTICLE_TYPE, NyakoMod.id(id), FabricParticleTypes.simple(alwaysSpawn));
    }

    public static void register() {
        // include the class
    }
}
