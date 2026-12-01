package gay.nyako.nyakomod;

import gay.nyako.nyakomod.access.LivingEntityAccess;
import gay.nyako.nyakomod.utils.ChatPrefixes;
import net.minecraft.datafixer.DataFixTypes;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.mob.SlimeEntity;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.world.PersistentState;

public class SlimeSkyManager extends PersistentState {

    public static PersistentState.Type<SlimeSkyManager> getPersistentStateType(ServerWorld world) {
        return new PersistentState.Type<>(SlimeSkyManager::new, SlimeSkyManager::new, DataFixTypes.SAVED_DATA_RAIDS);
    }

    public enum SlimeSkyState {
        INACTIVE,
        ACTIVE
    }

    public ServerWorld world;
    public long stateLength = 7 * 24000;
    public SlimeSkyState state = SlimeSkyState.INACTIVE;

    public SlimeSkyManager() {}

    public SlimeSkyManager(NbtCompound nbt, RegistryWrapper.WrapperLookup registryLookup) {
        stateLength = nbt.getLong("stateLength");
        state = SlimeSkyState.valueOf(nbt.getString("state"));
    }

    @Override
    public NbtCompound writeNbt(NbtCompound nbt, RegistryWrapper.WrapperLookup registryLookup) {
        nbt.putLong("stateLength", stateLength);
        nbt.putString("state", state.name());
        return nbt;
    }

    public void tick() {
        if (world.getServer().getPlayerManager().getCurrentPlayerCount() == 0) {
            return;
        }

        stateLength--;

        if (stateLength % (20 * 60 * 10) == 0) {
            // Save every 10 minutes
            markDirty();
        }

        switch (state) {
            case INACTIVE:
                // Make the slime rain active
                if (stateLength <= 0) {
                    state = SlimeSkyState.ACTIVE;
                    stateLength = (world.getRandom().nextBetween(6, 9) * 60L) * 20;
                    world.getServer().getPlayerManager().broadcast(ChatPrefixes.SLIME.apply("<color:#32FF82>Slime is falling from the sky!</color>"), false);
                    markDirty();
                }
                break;
            case ACTIVE:
                // Loop through all players

                // Spawn a slime every 40 ticks (2 seconds)
                // This was 20 ticks (1 second) before! Test it!
                if (stateLength % 40 == 0) {
                    var randomPlayer = world.getRandomAlivePlayer();
                    if (randomPlayer != null) {
                        var pos = randomPlayer.getBlockPos();
                        // Pick a random position within 128 blocks of the player
                        var randomPos = pos.add(world.getRandom().nextBetween(-64, 64), world.getRandom().nextBetween(64, 96), world.getRandom().nextBetween(-64, 64));

                        // Spawn a slime
                        var slime = new SlimeEntity(EntityType.SLIME, world);
                        slime.setPosition(randomPos.getX(), randomPos.getY(), randomPos.getZ());
                        slime.setSize(world.getRandom().nextBetween(1, 3), true);
                        ((LivingEntityAccess)slime).setFromSpawner(true);
                        slime.addStatusEffect(new StatusEffectInstance(StatusEffects.SLOW_FALLING, 20 * 15, 0, false, false, false));

                        world.spawnEntity(slime);
                    }
                }

                // We're done slime rain
                if (stateLength <= 0) {
                    state = SlimeSkyState.INACTIVE;
                    stateLength = world.getRandom().nextBetween((80 * 24000), (120 * 24000)); // 80 - 120 days
                    world.getServer().getPlayerManager().broadcast(ChatPrefixes.SLIME.apply("<color:#32FF82>Slime has stopped falling from the sky.</color>"), false);
                    markDirty();
                }
                break;
        }
    }

    public static SlimeSkyManager forWorld(ServerWorld world) {
        var slimeSkyManager = world.getPersistentStateManager().getOrCreate(SlimeSkyManager.getPersistentStateType(world), "slime_sky_manager");
        slimeSkyManager.world = world;
        return slimeSkyManager;
    }
}
