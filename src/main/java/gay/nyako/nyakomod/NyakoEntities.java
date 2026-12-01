package gay.nyako.nyakomod;

import gay.nyako.nyakomod.block.*;
import gay.nyako.nyakomod.block.custom.CustomHangingSignBlockEntity;
import gay.nyako.nyakomod.block.custom.CustomSignBlockEntity;
import gay.nyako.nyakomod.entity.*;
import net.minecraft.block.Blocks;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.entity.BlockEntityType;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnGroup;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;

public class NyakoEntities {
    public static final BlockEntityType<BlueprintWorkbenchBlockEntity> BLUEPRINT_WORKBENCH_ENTITY = create("blueprint_workbench", BlockEntityType.Builder.create(BlueprintWorkbenchBlockEntity::new, NyakoBlocks.BLUEPRINT_WORKBENCH));
    public static final BlockEntityType<NoteBlockPlusBlockEntity> NOTE_BLOCK_PLUS_ENTITY = create("note_block_plus", BlockEntityType.Builder.create(NoteBlockPlusBlockEntity::new, NyakoBlocks.NOTE_BLOCK_PLUS));
    public static final BlockEntityType<PresentWrapperBlockEntity> PRESENT_WRAPPER_ENTITY = create("present_wrapper", BlockEntityType.Builder.create(PresentWrapperBlockEntity::new, NyakoBlocks.PRESENT_WRAPPER));
    public static final BlockEntityType<SmithingTableBlockEntity> SMITHING_TABLE_ENTITY = create("smithing_table", BlockEntityType.Builder.create(SmithingTableBlockEntity::new, Blocks.SMITHING_TABLE));
    public static final BlockEntityType<NetherReactorCoreBlockEntity> NETHER_REACTOR_ENTITY = create("nether_reactor", BlockEntityType.Builder.create(NetherReactorCoreBlockEntity::new, NyakoBlocks.NETHER_REACTOR_CORE));
    public static final BlockEntityType<CustomSignBlockEntity> CUSTOM_SIGN_BLOCK_ENTITY = create("custom_sign", BlockEntityType.Builder.create(CustomSignBlockEntity::new, NyakoBlocks.ECHO_SIGN, NyakoBlocks.ECHO_WALL_SIGN, NyakoBlocks.BENTHIC_SIGN, NyakoBlocks.BENTHIC_WALL_SIGN));
    public static final BlockEntityType<CustomHangingSignBlockEntity> CUSTOM_HANGING_SIGN_BLOCK_ENTITY = create("custom_hanging_sign", BlockEntityType.Builder.create(CustomHangingSignBlockEntity::new, NyakoBlocks.ECHO_HANGING_SIGN, NyakoBlocks.ECHO_WALL_HANGING_SIGN, NyakoBlocks.BENTHIC_HANGING_SIGN, NyakoBlocks.BENTHIC_WALL_HANGING_SIGN));
    public static final BlockEntityType<FanBlockEntity> FAN_BLOCK_ENTITY = create("fan", BlockEntityType.Builder.create(FanBlockEntity::new, NyakoBlocks.FAN));
    public static final BlockEntityType<GenericShopBlockEntity> GENERIC_SHOP_ENTITY = create("generic_shop", BlockEntityType.Builder.create(GenericShopBlockEntity::new, NyakoBlocks.GENERIC_SHOP));

    public static final EntityType<TickerEntity> TICKER = register("ticker", EntityType.Builder.<TickerEntity>create(TickerEntity::new, SpawnGroup.MISC).dimensions(1F, 1F).build("ticker"));
    public static final EntityType<PetSpriteEntity> PET_SPRITE = register("petsprite", EntityType.Builder.<PetSpriteEntity>create(PetSpriteEntity::new, SpawnGroup.MISC).dimensions(0.1f, 0.9f).maxTrackingRange(32).build("petsprite"));
    public static final EntityType<PetDragonEntity> PET_DRAGON = register("petdragon", EntityType.Builder.<PetDragonEntity>create(PetDragonEntity::new, SpawnGroup.MISC).dimensions(0.6f, 1f).maxTrackingRange(32).build("petdragon"));
    public static final EntityType<MonitorEntity> MONITOR = register("monitor", EntityType.Builder.<MonitorEntity>create(MonitorEntity::new, SpawnGroup.MISC).dimensions(1f, 1f).build("monitor"));
    public static final EntityType<NetherPortalProjectileEntity> NETHER_PORTAL = register("nether_portal", EntityType.Builder.<NetherPortalProjectileEntity>create(NetherPortalProjectileEntity::new, SpawnGroup.MISC).dimensions(0.25f, 0.25f).maxTrackingRange(4).trackingTickInterval(10).build("nether_portal"));

    public static final EntityType<HerobrineEntity> HEROBRINE = register("herobrine", EntityType.Builder.<HerobrineEntity>create(HerobrineEntity::new, SpawnGroup.MONSTER).dimensions(0.6f, 1.95f).maxTrackingRange(32).build("herobrine"));
    public static final EntityType<DecayedEntity> DECAYED = register("decayed", EntityType.Builder.create(DecayedEntity::new, SpawnGroup.MONSTER).dimensions(0.6f, 1.95f).maxTrackingRange(32).build("decayed"));
    public static final EntityType<ObsidianArrowEntity> OBSIDIAN_ARROW = register("obsidian_arrow", EntityType.Builder.<ObsidianArrowEntity>create(ObsidianArrowEntity::new, SpawnGroup.MISC).dimensions(0.5f, 0.5f).maxTrackingRange(4).trackingTickInterval(20).build("obsidian_arrow"));
    public static final EntityType<FireArrowEntity> FIRE_ARROW = register("fire_arrow", EntityType.Builder.<FireArrowEntity>create(FireArrowEntity::new, SpawnGroup.MISC).dimensions(0.5f, 0.5f).maxTrackingRange(4).trackingTickInterval(20).build("fire_arrow"));

    public static final EntityType<BombEntity> BOMB = register(
            "bomb",
            EntityType.Builder.<BombEntity>create(BombEntity::new, SpawnGroup.MISC).dimensions(0.25F, 0.25F).maxTrackingRange(4).trackingTickInterval(10).build("bomb")
    );

    public static final EntityType<SafetyBombEntity> SAFETY_BOMB = register(
            "safety_bomb",
            EntityType.Builder.<SafetyBombEntity>create(SafetyBombEntity::new, SpawnGroup.MISC).dimensions(0.25F, 0.25F).maxTrackingRange(4).trackingTickInterval(10).build("safety_bomb")
    );

    public static final EntityType<GrenadeEntity> GRENADE = register(
            "grenade",
            EntityType.Builder.<GrenadeEntity>create(GrenadeEntity::new, SpawnGroup.MISC).dimensions(0.25F, 0.25F).maxTrackingRange(4).trackingTickInterval(10).build("grenade")
    );

    public static final EntityType<MossBombEntity> MOSS_BOMB = register(
            "moss_bomb",
            EntityType.Builder.<MossBombEntity>create(MossBombEntity::new, SpawnGroup.MISC).dimensions(0.25F, 0.25F).maxTrackingRange(4).trackingTickInterval(10).build("moss_bomb")
    );

    public static final EntityType<BobmEntity> BOBM = register(
            "bobm",
            EntityType.Builder.<BobmEntity>create(BobmEntity::new, SpawnGroup.MISC).dimensions(0.25F, 0.25F).maxTrackingRange(4).trackingTickInterval(10).build("bobm")
    );

    public static <T extends Entity> EntityType<T> register(String name, EntityType<T> entityType) {
        return Registry.register(Registries.ENTITY_TYPE, NyakoMod.id(name), entityType);
    }

    private static <T extends BlockEntity> BlockEntityType<T> create(String id, BlockEntityType.Builder<T> builder) {
        return Registry.register(Registries.BLOCK_ENTITY_TYPE, NyakoMod.id(id), builder.build());
    }
}
