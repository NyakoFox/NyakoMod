package gay.nyako.nyakomod.mixin;

import gay.nyako.nyakomod.NyakoEnchantmentTags;
import gay.nyako.nyakomod.NyakoItems;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.ItemEntity;
import net.minecraft.entity.boss.WitherEntity;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.mob.HostileEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Items;
import net.minecraft.registry.tag.EnchantmentTags;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;

@Mixin(WitherEntity.class)
public abstract class WitherEntityMixin extends HostileEntity {
	protected WitherEntityMixin(EntityType<? extends HostileEntity> entityType, World world) {
		super(entityType, world);
	}

	/**
	 * @author NyakoFox
	 * @reason Leaving out the nether star
	 */
	@Overwrite
	@Override
	public void dropEquipment(ServerWorld world, DamageSource source, boolean causedByPlayer) {
		super.dropEquipment(world, source, causedByPlayer);

		if (attackingPlayer != null && source.getSource() instanceof PlayerEntity && EnchantmentHelper.hasAnyEnchantmentsIn(attackingPlayer.getMainHandStack(), NyakoEnchantmentTags.DROPS_ENTITY_BLOCK))
		{
			ItemEntity itemEntity = dropItem(NyakoItems.WITHER);
			if (itemEntity != null) {
				itemEntity.setCovetedItem();
			}
			return;
		}

		ItemEntity itemEntity = this.dropItem(Items.NETHER_STAR);
		if (itemEntity != null) {
			itemEntity.setCovetedItem();
		}
	}
}
