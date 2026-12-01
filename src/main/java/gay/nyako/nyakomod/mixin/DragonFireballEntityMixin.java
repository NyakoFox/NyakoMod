package gay.nyako.nyakomod.mixin;

import gay.nyako.nyakomod.access.DragonFireballEntityAccess;
import net.minecraft.entity.AreaEffectCloudEntity;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.projectile.DragonFireballEntity;
import net.minecraft.entity.projectile.ExplosiveProjectileEntity;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(DragonFireballEntity.class)
public abstract class DragonFireballEntityMixin extends ExplosiveProjectileEntity implements DragonFireballEntityAccess {
    @Unique
    private boolean isFromAttack = false;

    protected DragonFireballEntityMixin(EntityType<? extends ExplosiveProjectileEntity> entityType, World world) {
        super(entityType, world);
    }

    @Override
    public void nyakoMod$setFromAttack(boolean fromAttack) {
        this.isFromAttack = fromAttack;
    }

    @Override
    public boolean nyakoMod$isFromAttack() {
        return this.isFromAttack;
    }

    @Override
    public void writeCustomDataToNbt(NbtCompound nbt) {
        nbt.putBoolean("isFromAttack", isFromAttack);
        super.writeCustomDataToNbt(nbt);
    }

    @Override
    public void readCustomDataFromNbt(NbtCompound nbt) {
        isFromAttack = nbt.getBoolean("isFromAttack");
        super.readCustomDataFromNbt(nbt);
    }

    /**
     * @author NyakoFox
     */
    @Override
    public boolean canHit(Entity entity) {
        return isFromAttack;
    }

    /**
     * @author NyakoFox
     * @reason Restore default behavior
     */
    @Overwrite
    @Override
    public boolean damage(DamageSource source, float amount) {
        if (!isFromAttack) {
            return false;
        }
        return isInvulnerableTo(source);
    }

    @Redirect(method = "onCollision(Lnet/minecraft/util/hit/HitResult;)V", at = @At(value = "INVOKE", target = "Lnet/minecraft/entity/AreaEffectCloudEntity;addEffect(Lnet/minecraft/entity/effect/StatusEffectInstance;)V"))
    private void injected(AreaEffectCloudEntity instance, StatusEffectInstance effect) {
        if (this.nyakoMod$isFromAttack()) {
            instance.setParticleType(ParticleTypes.EXPLOSION);
            instance.setRadius(2.0f);
            instance.setDuration(20);
            instance.setRadiusGrowth(0);
            instance.setWaitTime(0);
            instance.addEffect(new StatusEffectInstance(StatusEffects.INSTANT_DAMAGE, 20 * 10, 1));
        } else {
            instance.addEffect(effect);
        }
    }
}