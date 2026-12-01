package gay.nyako.nyakomod;

import gay.nyako.nyakomod.access.PlayerEntityAccess;
import gay.nyako.nyakomod.access.ServerPlayerEntityAccess;
import gay.nyako.nyakomod.behavior.CoinBagItemDispenserBehavior;
import gay.nyako.nyakomod.behavior.NetherPortalStructureItemDispenserBehavior;
import gay.nyako.nyakomod.behavior.SoulJarItemDispenserBehavior;
import gay.nyako.nyakomod.block.SingleCoinBlock;
import gay.nyako.nyakomod.command.*;
import gay.nyako.nyakomod.enchantment.NyakoEnchantmentEffectComponentTypes;
import gay.nyako.nyakomod.entity.*;
import gay.nyako.nyakomod.mixin.ScoreboardCriterionMixin;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectors;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.fabricmc.fabric.api.item.v1.EnchantmentEvents;
import net.fabricmc.fabric.api.networking.v1.ServerPlayConnectionEvents;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.fabricmc.fabric.api.registry.StrippableBlockRegistry;
import net.fabricmc.fabric.api.resource.ResourceManagerHelper;
import net.minecraft.advancement.criterion.Criteria;
import net.minecraft.block.DispenserBlock;
import net.minecraft.block.dispenser.ItemDispenserBehavior;
import net.minecraft.block.dispenser.ProjectileDispenserBehavior;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.EnchantmentLevelBasedValue;
import net.minecraft.enchantment.Enchantments;
import net.minecraft.enchantment.effect.value.AddEnchantmentEffect;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.ItemEntity;
import net.minecraft.entity.boss.WitherEntity;
import net.minecraft.entity.damage.DamageType;
import net.minecraft.entity.mob.CreeperEntity;
import net.minecraft.entity.mob.ZombieEntity;
import net.minecraft.entity.projectile.ProjectileEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.resource.ResourceType;
import net.minecraft.scoreboard.ScoreboardCriterion;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.state.property.IntProperty;
import net.minecraft.util.Identifier;
import net.minecraft.util.Util;
import net.minecraft.util.math.BlockPointer;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Position;
import net.minecraft.world.World;
import net.minecraft.world.dimension.DimensionType;
import net.minecraft.world.gen.GenerationStep;
import net.minecraft.world.gen.feature.ConfiguredFeature;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class NyakoMod implements ModInitializer {
    public static final String MOD_ID = "nyakomod";

    public static Identifier id(String path) {
        return Identifier.of(MOD_ID, path);
    }

    public static final Logger LOGGER = LogManager.getLogger(MOD_ID);

    public static final gay.nyako.nyakomod.NyakoConfig CONFIG = gay.nyako.nyakomod.NyakoConfig.createAndLoad();

    public static final IntProperty COINS_PROPERTY = IntProperty.of("coins", 1, SingleCoinBlock.MAX_COINS);
    public static SlimeSkyManager SLIME_SKY_MANAGER;
    public static final ScoreboardCriterion COIN_CRITERIA = ScoreboardCriterionMixin.create("nyakomod:coins");
    public static final ScoreboardCriterion TIMES_MILKED_CRITERIA = ScoreboardCriterionMixin.create("nyakomod:times_milked");
    public static final ScoreboardCriterion PLAYERS_MILKED_CRITERIA = ScoreboardCriterionMixin.create("nyakomod:players_milked");
    public static final ScoreboardCriterion PLAYER_MILK_CONSUMED_CRITERIA = ScoreboardCriterionMixin.create("nyakomod:player_milk_consumed");
    public static final ScoreboardCriterion MILK_CONSUMED_CRITERIA = ScoreboardCriterionMixin.create("nyakomod:milk_consumed");

    public static final RegistryKey<Enchantment> CUNKLESS_CURSE_ENCHANTMENT = RegistryKey.of(RegistryKeys.ENCHANTMENT, id("cunkless_curse"));

    public static RegistryKey<World> ECHOLANDS_KEY = RegistryKey.of(RegistryKeys.WORLD, id("echolands"));
    public static RegistryKey<DimensionType> ECHOLANDS_TYPE = RegistryKey.of(RegistryKeys.DIMENSION_TYPE, id("echolands"));

    public static final RegistryKey<DamageType> LACTOSE_INTOLERANCE_DAMAGE_TYPE = RegistryKey.of(RegistryKeys.DAMAGE_TYPE, id("lactose_intolerance"));
    public static final RegistryKey<DamageType> EAT_PICKAXE_DAMAGE_TYPE = RegistryKey.of(RegistryKeys.DAMAGE_TYPE, id("eat_pickaxe"));
    public static final RegistryKey<DamageType> KILLBIND_DAMAGE_TYPE = RegistryKey.of(RegistryKeys.DAMAGE_TYPE, id("killbind"));
    public static final RegistryKey<DamageType> TOTEM_OF_DYING_DAMAGE_TYPE = RegistryKey.of(RegistryKeys.DAMAGE_TYPE, id("totem_of_dying"));

    public static final RegistryKey<ConfiguredFeature<?, ?>> BOMB_MOSS_PATCH = RegistryKey.of(RegistryKeys.CONFIGURED_FEATURE, id("bomb_moss_patch"));
    public static final RegistryKey<ConfiguredFeature<?, ?>> BOMB_MOSS_PATCH_CEILING = RegistryKey.of(RegistryKeys.CONFIGURED_FEATURE, id("bomb_moss_patch_ceiling"));

    @Override
    public void onInitialize() {

        ResourceManagerHelper.get(ResourceType.SERVER_DATA).registerReloadListener(NyakoMod.id("shop"), ShopDataResourceReloadListener::new);
        ResourceManagerHelper.get(ResourceType.SERVER_DATA).registerReloadListener(new CoinDataResourceReloadListener());
        ResourceManagerHelper.get(ResourceType.SERVER_DATA).registerReloadListener(NyakoMod.id("condensed_matter_block_outcome"), CondensedMatterBlockResourceReloadListener::new);

        NyakoJukeboxSongs.register();
        NyakoEnchantmentEffectComponentTypes.register();
        NyakoComponents.register();
        NyakoArmorMaterials.register();
        NyakoLoot.register();
        NyakoGacha.register();
        InstrumentRegistry.register();
        NyakoSoundEvents.register();
        NyakoCriteria.register();
        NyakoScreenHandlers.register();
        NyakoPaintingVariants.register();
        NyakoItemGroups.register();
        NyakoFeatures.register();
        NyakoRecipeSerializers.register();
        NyakoRecipeTypes.register();

        NyakoNetworking.registerPayloads();
        NyakoNetworking.registerServerReceivers();

        StrippableBlockRegistry.register(NyakoBlocks.ECHO_SPINE, NyakoBlocks.STRIPPED_ECHO_SPINE);
        StrippableBlockRegistry.register(NyakoBlocks.ECHO_SPUR, NyakoBlocks.STRIPPED_ECHO_SPUR);

        FabricDefaultAttributeRegistry.register(NyakoEntities.PET_SPRITE, PetSpriteEntity.createPetAttributes());
        FabricDefaultAttributeRegistry.register(NyakoEntities.PET_DRAGON, PetDragonEntity.createPetAttributes());
        FabricDefaultAttributeRegistry.register(NyakoEntities.HEROBRINE, HerobrineEntity.createHerobrineAttributes());
        FabricDefaultAttributeRegistry.register(NyakoEntities.DECAYED, ZombieEntity.createZombieAttributes());

        DispenserBlock.registerBehavior(NyakoItems.SOUL_JAR, new SoulJarItemDispenserBehavior());
        DispenserBlock.registerBehavior(NyakoItems.BAG_OF_COINS, new CoinBagItemDispenserBehavior());
        DispenserBlock.registerBehavior(NyakoItems.HUNGRY_BAG_OF_COINS, new CoinBagItemDispenserBehavior());
        DispenserBlock.registerBehavior(NyakoItems.NETHER_PORTAL_STRUCTURE, new NetherPortalStructureItemDispenserBehavior());

        DispenserBlock.registerBehavior(NyakoItems.BOMB, new ProjectileDispenserBehavior(NyakoItems.BOMB));
        DispenserBlock.registerBehavior(NyakoItems.BOBM, new ProjectileDispenserBehavior(NyakoItems.BOBM));
        DispenserBlock.registerBehavior(NyakoItems.SAFETY_BOMB, new ProjectileDispenserBehavior(NyakoItems.SAFETY_BOMB));
        DispenserBlock.registerBehavior(NyakoItems.GRENADE, new ProjectileDispenserBehavior(NyakoItems.GRENADE));
        DispenserBlock.registerBehavior(NyakoItems.MOSS_BOMB, new ProjectileDispenserBehavior(NyakoItems.MOSS_BOMB));

        DispenserBlock.registerBehavior(NyakoItems.WITHER, new ItemDispenserBehavior() {
            @Override
            protected ItemStack dispenseSilently(BlockPointer pointer, ItemStack stack) {
                World world = pointer.world();
                Position position = DispenserBlock.getOutputLocation(pointer);
                Direction direction = pointer.state().get(DispenserBlock.FACING);
                WitherEntity witherEntity = EntityType.WITHER.create(world);
                float rotation = direction.asRotation();

                double spawnX = position.getX() + 0.5 * direction.getOffsetX();
                double spawnY = position.getY();
                double spawnZ = position.getZ() + 0.5 * direction.getOffsetZ();

                switch (direction) {
                    case DOWN:
                        spawnY -= 3;
                        break;
                    case UP:
                        break;
                    default:
                        spawnY -= 0.5;
                        break;
                }

                witherEntity.refreshPositionAndAngles(
                        spawnX, spawnY, spawnZ, rotation, 0.0F
                );
                witherEntity.setHeadYaw(rotation);
                witherEntity.setBodyYaw(rotation);
                witherEntity.onSummoned();

                for (ServerPlayerEntity serverPlayerEntity : world.getNonSpectatingEntities(ServerPlayerEntity.class, witherEntity.getBoundingBox().expand(50.0))) {
                    Criteria.SUMMONED_ENTITY.trigger(serverPlayerEntity, witherEntity);
                }

                world.spawnEntity(witherEntity);
                stack.decrement(1);
                return stack;
            }
        });

        DispenserBlock.registerBehavior(NyakoItems.CREEPER, new ItemDispenserBehavior() {
            @Override
            protected ItemStack dispenseSilently(BlockPointer pointer, ItemStack stack) {
                World world = pointer.world();
                Position position = DispenserBlock.getOutputLocation(pointer);
                Direction direction = pointer.state().get(DispenserBlock.FACING);
                CreeperEntity creeperEntity = EntityType.CREEPER.create(world);
                float rotation = direction.asRotation();

                double spawnX = position.getX() + 0.5 * direction.getOffsetX();
                double spawnY = position.getY();
                double spawnZ = position.getZ() + 0.5 * direction.getOffsetZ();

                switch (direction) {
                    case DOWN:
                        spawnY -= 1.5;
                        break;
                    case UP:
                        break;
                    default:
                        spawnY -= 0.5;
                        break;
                }

                creeperEntity.refreshPositionAndAngles(
                        spawnX, spawnY, spawnZ, rotation, 0.0F
                );
                creeperEntity.setHeadYaw(rotation);
                creeperEntity.setBodyYaw(rotation);

                world.spawnEntity(creeperEntity);
                stack.decrement(1);
                return stack;
            }
        });

        NyakoPotions.registerPotionsRecipes();

        registerCommands();

        ServerPlayConnectionEvents.JOIN.register(((handler, sender, server) -> {
            ((ServerPlayerEntityAccess)handler.player).setSafeMode(true);

            // Pool of strings:
            String[][] randomText = {
                    {
                            "You have caught <gold>%player:statistic minecraft:fish_caught%</gold> fish!",
                            "Maybe today you could make that more."
                    },
                    {
                            "You've jumped <gold>%player:statistic minecraft:jump%</gold> times!",
                            "Maybe today you could make that more."
                    },
                    {
                            "You've killed <gold>%player:statistic minecraft:player_kills%</gold> players!",
                            "Maybe today you could make that more...?"
                    },
                    {
                            "Did you know that <gold>80%</gold> of gamblers",
                            "quit right before they're about to hit it big?"
                    },
                    {
                            "You're hiding something. That's okay.",
                            "We are, too."
                    },
                    {
                            "You can place milk in cauldrons.",
                            "It's easier to drink that way."
                    },
                    {
                            "Creepers drop <gold>100%</gold> of the blocks they explode!",
                            "This is because Ally got tired of losing things."
                    },
                    {
                            "You miss <gold>99%</gold> of the shots you don't take.",
                            "And around <gold>74%</gold> of the ones you do."
                    },
                    {
                            "Make sure to check out the shop every once in a while!",
                            "Maybe you'll find something you like."
                    },
                    {
                            "You have new mail!",
                            "...just kidding, we don't have mail."
                    },
                    {
                        "True!", "True!"
                    },
                    {
                        "You can't milk a milk bucket.",
                        "You can't milk a milk bucket.",
                    },
                    {
                        "Give a man some milk, his bar will be filled for 30 minutes.",
                        "Teach a man to milk, his bar will be filled for life."
                    },
                    {
                        "Teach a milk to man, his minutes will be 30 bars.",
                        "Milk a man for life, his teach will be bars filled."
                    }
            };

            // Pick a random array from the pool
            /*String[] randomTextArray = randomText[(int) (Math.random() * randomText.length)];

            if (server.getServerIp() != null && server.getServerIp().equals("51.222.14.126"))
            {
                ChatUtils.send(handler.player, "Welcome back to <gradient:aqua:light_purple>Allybox</gradient>!", ChatPrefixes.INFO);

                for (String string : randomTextArray) {
                    ChatUtils.send(handler.player, string, ChatPrefixes.INFO);
                }
            }*/
        }));

        ServerLifecycleEvents.SERVER_STARTED.register(server -> {
            SLIME_SKY_MANAGER = SlimeSkyManager.forWorld(server.getWorld(World.OVERWORLD));
        });

        BiomeModifications.addFeature(BiomeSelectors.foundInOverworld(),
                GenerationStep.Feature.UNDERGROUND_DECORATION,
                RegistryKey.of(RegistryKeys.PLACED_FEATURE, id("cave_coins")));

        BiomeModifications.addFeature(BiomeSelectors.foundInTheNether(),
                GenerationStep.Feature.UNDERGROUND_DECORATION,
                RegistryKey.of(RegistryKeys.PLACED_FEATURE, id("nether_coins")));

        ServerTickEvents.END_WORLD_TICK.register(world -> {
            for (ServerPlayerEntity player : world.getPlayers()) {
                var access = (ServerPlayerEntityAccess) player;
                if (access.isInSafeMode()) {
                    if (!access.getJoinPos().equals(player.getPos())) {
                        access.setSafeMode(false);
                    } 
                }
            }

            if (world.getServer().getTickManager().shouldTick()) {
                for (ServerPlayerEntity player : world.getPlayers()) {
                    if (player.abilities.invulnerable) continue;
                    if (player.isDead()) continue;

                    var access = (PlayerEntityAccess) player;

                    int increase = 1;
                    if (player.isSprinting()) increase += 1;
                    access.setMilkTimer(access.getMilkTimer() + increase);

                    if (access.getMilkTimer() >= (10 * 60 * 20)) { // every 10 minutes (unless u sprint
                        access.setMilkTimer(0);
                        if (access.getMilkSaturation() > 0) {
                            access.setMilkSaturation(access.getMilkSaturation() - 1);
                            continue;
                        }
                        if (access.getMilk() > 0) {
                            access.setMilk(access.getMilk() - 1);
                        }
                    }
                }

                // Loop through all entities in all loaded worlds
                for (ServerWorld serverWorld : world.getServer().getWorlds()) {
                    for (ItemEntity entity : serverWorld.getEntitiesByType(EntityType.ITEM, entity -> entity instanceof ItemEntity)) {
                        if (entity.isSubmergedInWater()) {
                            ItemStack stack = entity.getStack();
                            if (stack.getItem() == NyakoItems.FOAM_ZOMBIE) {
                                // Change the item to a grown foam zombie
                                ItemStack newStack = new ItemStack(NyakoItems.GROWN_FOAM_ZOMBIE);
                                newStack.applyComponentsFrom(stack.getComponents());
                                entity.setStack(newStack);
                            }
                        }
                    }
                }

                if (world.getRegistryKey() == World.OVERWORLD) {
                    if (SLIME_SKY_MANAGER == null) return;

                    SLIME_SKY_MANAGER.tick();
                }
            }
        });

        EnchantmentEvents.MODIFY.register((key, builder, source) -> {
            // Check that it's a built-in/vanilla enchantment and matches Sharpness
            if (source.isBuiltin() && key.equals(Enchantments.LOOTING)) {
                builder.addEffect(
                        NyakoEnchantmentEffectComponentTypes.COIN_DROP_MODIFIER,
                        new AddEnchantmentEffect(
                                new EnchantmentLevelBasedValue.Linear(0.1f, 0.1f)
                        )
                );
            }
            if (source.isBuiltin() && key.equals(Enchantments.FIRE_ASPECT)) {
                builder.addEffect(
                        NyakoEnchantmentEffectComponentTypes.COIN_DROP_MODIFIER,
                        new AddEnchantmentEffect(
                                new EnchantmentLevelBasedValue.Linear(0.02f, 0.02f)
                        )
                );
            }
            if (source.isBuiltin() && key.equals(Enchantments.FLAME)) {
                builder.addEffect(
                        NyakoEnchantmentEffectComponentTypes.COIN_DROP_MODIFIER,
                        new AddEnchantmentEffect(
                                new EnchantmentLevelBasedValue.Linear(0.02f, 0.02f)
                        )
                );
            }
        });
    }

    public static void registerCommands() {
        CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) -> {
            BackCommand.register(dispatcher);
            XpCommand.register(dispatcher);
            FakeCountCommand.register(dispatcher);
            SmiteCommand.register(dispatcher);
            SlimeDebugCommand.register(dispatcher);
            OutcomeCommand.register(dispatcher);
            ShopCommand.register(dispatcher);
            AFKCommand.register(dispatcher);
            HelpCommand.register(dispatcher);
            IconsCommand.register(dispatcher);
        });
    }

}