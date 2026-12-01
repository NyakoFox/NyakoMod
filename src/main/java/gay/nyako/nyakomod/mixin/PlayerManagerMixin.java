package gay.nyako.nyakomod.mixin;

import net.minecraft.entity.Entity;
import net.minecraft.server.PlayerManager;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.TeleportTarget;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import org.spongepowered.asm.mixin.injection.callback.LocalCapture;

import java.util.Optional;

@Mixin(PlayerManager.class)
public class PlayerManagerMixin {

    @Inject(method = "respawnPlayer",
            at = @At(
                    target = "Lnet/minecraft/server/network/ServerPlayerEntity;setHealth(F)V",
                    value = "INVOKE",
                    ordinal = 0
            ),
            locals = LocalCapture.CAPTURE_FAILSOFT
    )
    private void respawnPlayer(ServerPlayerEntity player, boolean alive, Entity.RemovalReason removalReason, CallbackInfoReturnable<ServerPlayerEntity> cir, TeleportTarget teleportTarget, ServerWorld serverWorld, ServerPlayerEntity serverPlayerEntity) {
        var manager = player.hungerManager;

        if (manager.getFoodLevel() < 8) {
            manager.setFoodLevel(8);
        }

        manager.setExhaustion(0);
        manager.setSaturationLevel(3);

        serverPlayerEntity.hungerManager = player.hungerManager;
    }
}
