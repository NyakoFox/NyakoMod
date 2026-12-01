package gay.nyako.nyakomod.mixin;

import gay.nyako.nyakomod.NyakoEnchantmentTags;
import gay.nyako.nyakomod.NyakoItems;
import gay.nyako.nyakomod.access.LivingEntityAccess;
import gay.nyako.nyakomod.access.PlayerEntityAccess;
import gay.nyako.nyakomod.data.CunkCoinData;
import gay.nyako.nyakomod.enchantment.NyakoEnchantmentEffectComponentTypes;
import gay.nyako.nyakomod.utils.CunkCoinUtils;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.enchantment.effect.EnchantmentEffectEntry;
import net.minecraft.enchantment.effect.EnchantmentValueEffect;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.attribute.EntityAttribute;
import net.minecraft.entity.attribute.EntityAttributeInstance;
import net.minecraft.entity.attribute.EntityAttributeModifier;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.boss.BossBar;
import net.minecraft.entity.boss.ServerBossBar;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.damage.DamageTypes;
import net.minecraft.entity.mob.SlimeEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.nbt.NbtElement;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.text.Text;
import net.minecraft.util.Hand;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.List;
import java.util.Map;

@Mixin(LivingEntity.class)
public abstract class LivingEntityMixin extends Entity implements LivingEntityAccess {
	public LivingEntityMixin(EntityType<?> type, World world) {
		super(type, world);
	}

	@Unique
    private static final Identifier MILK_BOOST_ID =
			Identifier.of("nyakomod", "milk_boost");

	@Unique
    private static final Identifier MILK_ATTACK_SPEED_ID =
			Identifier.of("nyakomod", "milk_attack_speed");

	@Unique
    private static final EntityAttributeModifier MILK_BOOST =
			new EntityAttributeModifier(
					MILK_BOOST_ID,
					0.2,
					EntityAttributeModifier.Operation.ADD_MULTIPLIED_TOTAL
			);

	@Unique
    private static final EntityAttributeModifier MILK_ATTACK_SPEED =
			new EntityAttributeModifier(
					MILK_ATTACK_SPEED_ID,
					0.4,
					EntityAttributeModifier.Operation.ADD_MULTIPLIED_TOTAL
			);

	@Unique
    private boolean fromSpawner = false;
	@Unique
    private float coinMultiplier = 1.0f;
	@Unique
    private boolean bossBar = false;

	@Unique
    private ServerBossBar serverBossBar = null;

	@Override
	public void setFromSpawner(boolean bool) {
		fromSpawner = bool;
	}
	@Override
	public boolean isFromSpawner() {
		return fromSpawner;
	}
	@Override
	public void setCoinMultiplier(float multiplier) {
		coinMultiplier = multiplier;
	}
	@Override
	public float getCoinMultiplier() {
		return coinMultiplier;
	}
	@Override
	public void setBossBar(boolean bool) {
		bossBar = bool;
	}
	@Override
	public boolean hasBossBar() {
		return bossBar;
	}

	@Shadow
	public abstract EntityAttributeInstance getAttributeInstance(RegistryEntry<EntityAttribute> attribute);

	@Shadow
	protected PlayerEntity attackingPlayer;

	@Shadow public abstract ItemStack getStackInHand(Hand hand);

	@Shadow public abstract int getXpToDrop();

	@Shadow public abstract float getHealth();

	@Shadow public abstract float getMaxHealth();

	@Inject(at = @At("TAIL"), method = "writeCustomDataToNbt(Lnet/minecraft/nbt/NbtCompound;)V")
	private void writeCustomDataToNbt(NbtCompound nbt, CallbackInfo ci) {
		var access = (LivingEntityAccess)this;
		var coinMult = access.getCoinMultiplier();
		if (coinMult != 1f) {
			nbt.putFloat("CunkCoinMultiplier", coinMult);
		}
		if (access.isFromSpawner()) {
			nbt.putBoolean("FromSpawner", true);
		}
		if (access.hasBossBar()) {
			nbt.putBoolean("BossBar", true);
		}
	}

	@Inject(at = @At("TAIL"), method = "readCustomDataFromNbt(Lnet/minecraft/nbt/NbtCompound;)V")
	private void readCustomDataFromNbt(NbtCompound nbt, CallbackInfo ci) {
		var access = (LivingEntityAccess) this;
		if (nbt.contains("CunkCoinMultiplier")) {
			access.setCoinMultiplier(nbt.getFloat("CunkCoinMultiplier"));
		} else {
			access.setCoinMultiplier(1f);
		}
		if (nbt.contains("FromSpawner")) {
			access.setFromSpawner(nbt.getBoolean("FromSpawner"));
		}
		if (nbt.contains("BossBar")) {
			access.setBossBar(nbt.getBoolean("BossBar"));
			if (this.serverBossBar != null)
			{
				this.serverBossBar.clearPlayers();
				this.serverBossBar = null;
			}
			this.serverBossBar = new ServerBossBar(this.getDisplayName(), BossBar.Color.PURPLE, BossBar.Style.PROGRESS);
		} else
		{
			if (this.serverBossBar != null) {
				this.serverBossBar.clearPlayers();
				this.serverBossBar = null;
			}
		}
	}

	@Inject(at = @At("TAIL"), method = "tick")
	private void tick(CallbackInfo ci) {
		if (this.bossBar && this.serverBossBar != null) {
			this.serverBossBar.setPercent(this.getHealth() / this.getMaxHealth());
		}
	}

	@Override
	public void onStartedTrackingBy(ServerPlayerEntity player) {
		super.onStartedTrackingBy(player);
		if (this.serverBossBar == null) return;
		this.serverBossBar.addPlayer(player);
	}

	@Override
	public void onStoppedTrackingBy(ServerPlayerEntity player) {
		super.onStoppedTrackingBy(player);
		if (this.serverBossBar == null) return;
		this.serverBossBar.removePlayer(player);
	}

	@Override
	public void setCustomName(@Nullable Text name) {
		super.setCustomName(name);
		if (this.serverBossBar == null) return;
		this.serverBossBar.setName(this.getDisplayName());
	}

	@Inject(at = @At("HEAD"), method = "dropLoot(Lnet/minecraft/entity/damage/DamageSource;Z)V", cancellable = true)
	private void injected(DamageSource source, boolean causedByPlayer, CallbackInfo ci) {
		if (!causedByPlayer) return;
		if (attackingPlayer == null) return;

		EntityType<?> type = getType();

		if (this.isPlayer()) return;

		if (type == EntityType.ENDERMAN) {
			if (this.getWorld().getRegistryKey() != World.END) {
				if (random.nextBetween(1, 100) == 1) {
					dropItem(NyakoItems.ROD_OF_DISCORD);
				}
			}
		}
		else if (type == EntityType.CREEPER)
		{
			if (EnchantmentHelper.hasAnyEnchantmentsIn(attackingPlayer.getMainHandStack(), NyakoEnchantmentTags.DROPS_ENTITY_BLOCK))
			{
				dropItem(NyakoItems.CREEPER);
				ci.cancel();
				return;
			}
		}
		else if (type == EntityType.WITHER)
		{
			if (EnchantmentHelper.hasAnyEnchantmentsIn(attackingPlayer.getMainHandStack(), NyakoEnchantmentTags.DROPS_ENTITY_BLOCK))
			{
				//dropItem(NyakoItems.WITHER);
				// Check WitherEntityMixin instead
				ci.cancel();
				return;
			}
		}

		// get the amount of coins to give based off of the entity type
		CunkCoinData coinData = CunkCoinUtils.getCoinData(type);

		if (coinData == null)
		{
			return;
		}

		long coinValue = coinData.getValue();

		if (coinValue == 0) return;

		double baseCoinAmount = coinValue;

		if ((Object) this instanceof SlimeEntity slime) {
			baseCoinAmount *= (slime.getSize() / 5d);
		}

		Identifier dimensionId = getWorld().getRegistryKey().getValue();
		baseCoinAmount *= coinData.getMultiplier(dimensionId);

		// NBT conditions
		List<CunkCoinData.NBTMultiplierCondition> conditions = coinData.getNBTConditions();

		// get our NBT
		NbtCompound entityNBT = this.writeNbt(new NbtCompound());

		for (CunkCoinData.NBTMultiplierCondition condition : conditions) {
			if (entityNBT.contains(condition.key())) {
				NbtElement element = entityNBT.get(condition.key());
				if (element != null && element.asString().equals(condition.value())) {
					baseCoinAmount *= condition.multiplier();
				}
			}
		}

		// pick a random number between 0.8 and 1.2
		double randomRange = ((Math.random() * (1.2 - 0.8)) + 0.8);

		// multiply the coin amount by that
		double coinAmount = baseCoinAmount * randomRange;

		if (source.isOf(DamageTypes.MAGIC) || source.isOf(DamageTypes.INDIRECT_MAGIC)) coinAmount *= 1.05; // give a 5% bonus if magic is used
		if (source.isOf(DamageTypes.MOB_PROJECTILE) || source.isOf(DamageTypes.ARROW)) coinAmount *= 1.02; // give a 2% bonus if a projectile is used

		// get item in main hand
		ItemStack handStack = attackingPlayer.getMainHandStack();

		// if the player has luck, increase it by their luck level.
		// the luck status effect gives you +1 luck, so this should be 20% more coins if you have it...
		coinAmount += coinAmount * (0.2 * attackingPlayer.getLuck());

		// Increase the coin amount depending on the local difficulty
		// Minimum is a 0% increase, maximum is a 12% increase.
		// FORMULA: (localDifficulty / 6.75) * 0.12

		// RANGES:
		//              increase       difficulty
		// Peaceful:    0% - 0%        (0    -    0)
		// Easy:        1% - 3%        (0.75 -  1.5)
		// Normal:      3% - 7%        (1.5  -  4.0)
		// Hard:        4% - 12%       (2.25 - 6.75)

		float localDifficulty = getWorld().getLocalDifficulty(getBlockPos()).getLocalDifficulty();
		coinAmount += coinAmount * (0.12 * (localDifficulty / 6.75));

		float[] modifiedCoinAmount = {(float) coinAmount};
		for (ItemStack armorStack : attackingPlayer.getArmorItems()) {
			EnchantmentHelper.forEachEnchantment(armorStack, (enchantment, level) -> {
				for (EnchantmentEffectEntry<EnchantmentValueEffect> effect : enchantment.value().getEffect(NyakoEnchantmentEffectComponentTypes.COIN_DROP_MODIFIER)) {
					modifiedCoinAmount[0] = effect.effect().apply(level, getWorld().getRandom(), modifiedCoinAmount[0]);
				}
			});
		}

		coinAmount = modifiedCoinAmount[0];

		if (((LivingEntityAccess)this).isFromSpawner()) {
			coinAmount *= 0.05; // Harshly drop if the entity was spawned from a spawner
		}

		coinAmount *= ((LivingEntityAccess)this).getCoinMultiplier();

		// split the coin value we have into individual coin values
		Map<CunkCoinUtils.CoinValue, Integer> map = CunkCoinUtils.valueToSplit((int) coinAmount);

		Integer copper = map.get(CunkCoinUtils.CoinValue.COPPER);
		Integer gold = map.get(CunkCoinUtils.CoinValue.GOLD);
		Integer emerald = map.get(CunkCoinUtils.CoinValue.EMERALD);
		Integer diamond = map.get(CunkCoinUtils.CoinValue.DIAMOND);
		Integer netherite = map.get(CunkCoinUtils.CoinValue.NETHERITE);

		// drop coins
		if (copper    > 0) dropStack(new ItemStack(NyakoItems.COPPER_COIN,    copper));
		if (gold      > 0) dropStack(new ItemStack(NyakoItems.GOLD_COIN,      gold));
		if (emerald   > 0) dropStack(new ItemStack(NyakoItems.EMERALD_COIN,   emerald));
		if (diamond   > 0) dropStack(new ItemStack(NyakoItems.DIAMOND_COIN,   diamond));
		if (netherite > 0) dropStack(new ItemStack(NyakoItems.NETHERITE_COIN, netherite));
	}

	@Inject(at = @At("HEAD"), method = "applyMovementEffects(Lnet/minecraft/server/world/ServerWorld;Lnet/minecraft/util/math/BlockPos;)V")
	private void applyMovementEffects(ServerWorld world, BlockPos pos, CallbackInfo ci) {
		var entity = (LivingEntity)(Object)this;

		if (!(entity instanceof PlayerEntity player)) {
			return;
		}

		if (world.isClient()) {
			return;
		}

		EntityAttributeInstance speedInstance = getAttributeInstance(EntityAttributes.GENERIC_MOVEMENT_SPEED);

		if (speedInstance == null) {
			return;
		}

		EntityAttributeInstance attackSpeedInstance = getAttributeInstance(EntityAttributes.GENERIC_ATTACK_SPEED);

		if (attackSpeedInstance == null) {
			return;
		}

		var playerAccess = (PlayerEntityAccess)player;

		if (playerAccess.getMilk() >= 18) {
			if (!speedInstance.hasModifier(MILK_BOOST_ID)) {
				speedInstance.addTemporaryModifier(MILK_BOOST);
			}

			if (!attackSpeedInstance.hasModifier(MILK_ATTACK_SPEED_ID)) {
				attackSpeedInstance.addTemporaryModifier(MILK_ATTACK_SPEED);
			}
		} else {
			speedInstance.removeModifier(MILK_BOOST_ID);
			attackSpeedInstance.removeModifier(MILK_ATTACK_SPEED_ID);
		}
	}
}
