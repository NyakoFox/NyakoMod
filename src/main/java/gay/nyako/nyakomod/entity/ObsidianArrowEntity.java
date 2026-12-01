package gay.nyako.nyakomod.entity;

import gay.nyako.nyakomod.NyakoEntities;
import gay.nyako.nyakomod.NyakoItems;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.projectile.PersistentProjectileEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;
import org.jetbrains.annotations.Nullable;

public class ObsidianArrowEntity extends PersistentProjectileEntity {
    private final double damage = 4.0;

    public ObsidianArrowEntity(EntityType<ObsidianArrowEntity> entityType, World world) {
        super(entityType, world);
        setDamage(damage);
    }

    public ObsidianArrowEntity(World world, double x, double y, double z, ItemStack stack, @Nullable ItemStack shotFrom) {
        super(NyakoEntities.OBSIDIAN_ARROW, x, y, z, world, stack, shotFrom);
        setDamage(damage);
    }

    public ObsidianArrowEntity(World world, LivingEntity owner, ItemStack stack, @Nullable ItemStack shotFrom) {
        super(NyakoEntities.OBSIDIAN_ARROW, owner, world, stack, shotFrom);
        setDamage(damage);
    }

    @Override
    protected ItemStack getDefaultItemStack() {
        return new ItemStack(NyakoItems.OBSIDIAN_ARROW);
    }
}
