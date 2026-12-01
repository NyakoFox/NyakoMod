package gay.nyako.nyakomod;

import gay.nyako.nyakomod.entity.PetDragonEntity;
import gay.nyako.nyakomod.item.*;
import gay.nyako.nyakomod.item.gacha.DiscordGachaItem;
import gay.nyako.nyakomod.item.gacha.GachaItem;
import net.minecraft.block.Blocks;
import net.minecraft.component.type.FoodComponents;
import net.minecraft.item.*;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.text.MutableText;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.minecraft.util.Rarity;

import java.util.Arrays;

public class NyakoItems {

    public static final Item SPUNCH_BLOCK               = register("spunch_block",              new BlockItem(NyakoBlocks.SPUNCH_BLOCK, new Item.Settings().rarity(Rarity.UNCOMMON)));
    public static final Item LAUNCHER                   = register("launcher",                  new BlockItem(NyakoBlocks.LAUNCHER, new Item.Settings().rarity(Rarity.RARE)));
    public static final Item VENT                       = register("vent",                      new BlockItem(NyakoBlocks.VENT, new Item.Settings().rarity(Rarity.RARE)));
    public static final Item BRICKUS                    = register("brickus",                   new BlockItem(NyakoBlocks.BRICKUS, new Item.Settings()));
    public static final Item BRICKUS_STAIRS             = register("brickus_stairs",            new BlockItem(NyakoBlocks.BRICKUS_STAIRS, new Item.Settings()));
    public static final Item BRICKUS_SLAB               = register("brickus_slab",              new BlockItem(NyakoBlocks.BRICKUS_SLAB, new Item.Settings()));
    public static final Item BRICKUS_WALL               = register("brickus_wall",              new BlockItem(NyakoBlocks.BRICKUS_WALL, new Item.Settings()));
    public static final Item MAIN_SHOP                  = register("main_shop",                 new BlockItem(NyakoBlocks.MAIN_SHOP, new Item.Settings().rarity(Rarity.RARE)));
    public static final Item GENERIC_SHOP               = register("generic_shop",              new BlockItem(NyakoBlocks.GENERIC_SHOP, new Item.Settings().rarity(Rarity.RARE)));
    public static final Item DRAFTING_TABLE             = register("drafting_table",            new BlockItem(NyakoBlocks.DRAFTING_TABLE, new Item.Settings()));
    public static final Item PLASTEEL_CASING            = register("plasteel_casing",           new BlockItem(NyakoBlocks.PLASTEEL_CASING, new Item.Settings()));
    public static final Item PLASTEEL_SMOOTH_CASING     = register("plasteel_smooth_casing",    new BlockItem(NyakoBlocks.PLASTEEL_SMOOTH_CASING, new Item.Settings()));
    public static final Item PLASTEEL_PLATING           = register("plasteel_plating",          new BlockItem(NyakoBlocks.PLASTEEL_PLATING, new Item.Settings()));
    public static final Item PLASTEEL_PILLAR            = register("plasteel_pillar",           new BlockItem(NyakoBlocks.PLASTEEL_PILLAR, new Item.Settings()));
    public static final Item FIREBLU                    = register("fireblu",                   new BlockItem(NyakoBlocks.FIREBLU, new Item.Settings()));
    public static final Item MATTER_VORTEX              = register("matter_vortex",             new BlockItem(NyakoBlocks.MATTER_VORTEX, new Item.Settings().rarity(Rarity.RARE)));
    public static final Item TRUE_BLOCK                 = register("true_block",                new BlockItem(NyakoBlocks.TRUE_BLOCK, new Item.Settings()));

    public static final Item DRIP_JACKET                = register("drip_jacket",               new ArmorItem(NyakoArmorMaterials.DRIP, ArmorItem.Type.CHESTPLATE, new Item.Settings().fireproof().maxDamage(ArmorItem.Type.CHESTPLATE.getMaxDamage(5))));
    public static final Item STAFF_OF_SMITING           = register("staff_of_smiting",          new StaffOfSmitingItem(new Item.Settings().maxCount(1).fireproof().rarity(Rarity.RARE)));
    public static final Item PRESENT                    = register("present",                   new PresentItem(new Item.Settings().maxCount(1)));
    public static final Item CUSTOM_ITEM                = register("custom",                    new CustomItem(new Item.Settings().maxCount(69).rarity(Rarity.EPIC)));
    public static final Item DEV_NULL                   = register("dev_null",                  new DevNullItem(new Item.Settings().maxCount(1).rarity(Rarity.UNCOMMON)));
    public static final Item RETENTIVE_BALL             = register("retentive_ball",            new RetentiveBallItem(new Item.Settings().maxCount(1).rarity(Rarity.UNCOMMON)));
    public static final Item BLUEPRINT_WORKBENCH        = register("blueprint_workbench",       new BlockItem(NyakoBlocks.BLUEPRINT_WORKBENCH, new Item.Settings()));
    public static final Item COPPER_COIN                = register("copper_coin",               new CoinItem(new Item.Settings().maxCount(100), NyakoBlocks.COPPER_SINGLE_COIN, "copper", 1));
    public static final Item GOLD_COIN                  = register("gold_coin",                 new CoinItem(new Item.Settings().maxCount(100), NyakoBlocks.GOLD_SINGLE_COIN, "gold", 100));
    public static final Item EMERALD_COIN               = register("emerald_coin",              new CoinItem(new Item.Settings().maxCount(100), NyakoBlocks.EMERALD_SINGLE_COIN, "emerald", 10000));
    public static final Item DIAMOND_COIN               = register("diamond_coin",              new CoinItem(new Item.Settings().maxCount(100), NyakoBlocks.DIAMOND_SINGLE_COIN, "diamond", 1000000));
    public static final Item NETHERITE_COIN             = register("netherite_coin",            new CoinItem(new Item.Settings().maxCount(100).fireproof(), NyakoBlocks.NETHERITE_SINGLE_COIN, "netherite", 100000000));
    public static final Item BAG_OF_COINS               = register("bag_of_coins",              new BagOfCoinsItem(new Item.Settings().maxCount(1)));
    public static final Item HUNGRY_BAG_OF_COINS        = register("hungry_bag_of_coins",       new BagOfCoinsItem(new Item.Settings().maxCount(1).rarity(Rarity.UNCOMMON)));
    public static final Item TIME_IN_A_BOTTLE           = register("time_in_a_bottle",          new TimeInABottleItem(new Item.Settings().maxCount(1)));
    public static final Item SOUL_JAR                   = register("soul_jar",                  new SoulJarItem(new Item.Settings().maxCount(1).rarity(Rarity.UNCOMMON)));
    public static final Item TEST_ITEM                  = register("test_item",                 new TestItem(new Item.Settings().maxCount(1)));
    public static final Item BLUEPRINT                  = register("blueprint",                 new BlueprintItem(new Item.Settings().maxCount(16)));
    public static final Item DIAMOND_GACHA              = register("diamond_gacha",             new GachaItem(new Item.Settings().food(FoodComponents.GOLDEN_CARROT), 2, Arrays.asList((MutableText) Text.of("You can't make tools out of these,"), (MutableText) Text.of("but at least they're healthy!"))));
    public static final Item MARIO_GACHA                = register("mario_gacha",               new GachaItem(new Item.Settings(), 4, (MutableText) Text.of("The lovable plumber!")));
    public static final Item LUIGI_GACHA                = register("luigi_gacha",               new GachaItem(new Item.Settings(), 4, (MutableText) Text.of("The lovable plumber's brother!")));
    public static final Item DISCORD_GACHA              = register("discord_gacha",             new DiscordGachaItem(new Item.Settings()));
    public static final Item STAFF_OF_VORBULATION       = register("staff_of_vorbulation",      new StaffOfVorbulationItem(new Item.Settings().maxCount(1).fireproof().rarity(Rarity.EPIC)));
    public static final Item PET_SPRITE_SUMMON          = register("pet_sprite_summon",         new PetSpriteSummonItem(new Item.Settings().maxCount(1).fireproof()));
    public static final Item PET_DRAGON_SUMMON          = register("pet_dragon_summon",         new PetChangeSummonItem<>(new Item.Settings().maxCount(1).fireproof(), NyakoEntities.PET_DRAGON, PetDragonEntity::createPet)
            .addVariation(Text.literal("Red Dragon"), "dragonpet_red")
            .addVariation(Text.literal("Lavender Dragon"), "dragonpet_lavender")
            .addVariation(Text.literal("Blue Dragon"), "dragonpet_blue")
            .addVariation(Text.literal("Green Dragon"), "dragonpet_green")
            .addVariation(Text.literal("Flame Dragon"), "dragonpet_flame")
            .addVariation(Text.literal("Gray Dragon"), "dragonpet_gray")
            .addVariation(Text.literal("Golden Dragon"), "dragonpet_golden")
            .addVariation(Text.literal("Diamond Dragon"), "dragonpet_diamond")
            .addVariation(Text.literal("Ashen Dragon"), "dragonpet_ashen")
            .addVariation(Text.literal("Trans Dragon"), "dragonpet_trans")
    );
    public static final Item PIAMOND_DICKAXE            = register("piamond_dickaxe",           new PiamondDickaxeItem(NyakoToolMaterials.DIAMOND_WOOD, new Item.Settings().maxCount(1)));
    public static final Item TWO_TALL                   = register("two_tall",                  new Item(new Item.Settings().maxCount(1)));
    public static final Item NETHER_PORTAL              = registerMC("nether_portal",           new BlockItem(Blocks.NETHER_PORTAL, new Item.Settings()));
    public static final Item FIRE                       = registerMC("fire",                    new BlockItem(Blocks.FIRE,          new Item.Settings()));
    public static final Item SOUL_FIRE                  = registerMC("soul_fire",               new BlockItem(Blocks.SOUL_FIRE,     new Item.Settings()));
    public static final Item WATER                      = registerMC("water",                   new BlockItem(Blocks.WATER,         new Item.Settings()));
    public static final Item LAVA                       = registerMC("lava",                    new BlockItem(Blocks.LAVA,          new Item.Settings()));
    public static final Item NOTE_BLOCK_PLUS            = register("note_block_plus",           new BlockItem(NyakoBlocks.NOTE_BLOCK_PLUS, new Item.Settings()));
    public static final Item PRESENT_WRAPPER            = register("present_wrapper",           new BlockItem(NyakoBlocks.PRESENT_WRAPPER, new Item.Settings()));
    public static final Item NETHER_PORTAL_BUCKET       = register("nether_portal_bucket",      new NetherPortalBucketItem(new Item.Settings().maxCount(1)));
    public static final Item NETHER_PORTAL_STRUCTURE    = register("nether_portal_structure",   new Item(new Item.Settings().maxCount(1)));
    public static final Item LEFT_DIAMOND               = register("left_diamond",              new Item(new Item.Settings()));
    public static final Item RIGHT_DIAMOND              = register("right_diamond",             new Item(new Item.Settings()));
    public static final Item BOOKSHELF_STAIRS           = register("bookshelf_stairs",          new BlockItem(NyakoBlocks.BOOKSHELF_STAIRS, new Item.Settings()));
    public static final Item GOLD_STARRY_BLOCK          = register("gold_starry_block",         new BlockItem(NyakoBlocks.GOLD_STARRY_BLOCK, new Item.Settings()));
    public static final Item BLUE_STARRY_BLOCK          = register("blue_starry_block",         new BlockItem(NyakoBlocks.BLUE_STARRY_BLOCK, new Item.Settings()));
    public static final Item TITANSTONE                 = register("titanstone",                new BlockItem(NyakoBlocks.TITANSTONE, new Item.Settings()));
    public static final Item ALLYBOX                    = register("allybox",                   new BlockItem(NyakoBlocks.ALLYBOX, new Item.Settings()));
    public static final Item DRAGON_MILK_BUCKET         = register("dragon_milk_bucket",        new Item(new Item.Settings().maxCount(1).rarity(Rarity.UNCOMMON)));
    public static final Item MONITOR                    = register("monitor",                   new MonitorItem(new Item.Settings().maxCount(64)));
    public static final Item FLINT_AND_STEEL_PLUS       = register("flint_and_steel_plus",      new FlintAndSteelPlusItem(new Item.Settings().maxDamage(16)));
    public static final Item CREEPER                    = register("creeper",                   new BlockItem(NyakoBlocks.CREEPER, new Item.Settings()));
    public static final Item WITHER                     = register("wither",                    new BlockItem(NyakoBlocks.WITHER, new Item.Settings()));
    public static final Item HORSE_MILK_BUCKET          = register("horse_milk_bucket",         new Item(new Item.Settings().maxCount(1)));
    public static final Item MAGNET                     = register("magnet",                    new MagnetItem(new Item.Settings().maxDamage(60 * 4)));
    public static final Item ENCUMBERING_STONE          = register("encumbering_stone",         new EncumberingStoneItem(new Item.Settings().maxCount(1), true));
    public static final Item SUPER_ENCUMBERING_STONE    = register("super_encumbering_stone",   new EncumberingStoneItem(new Item.Settings().maxCount(1), false));
    public static final Item DRAGON_SCALE               = register("dragon_scale",              new DragonScaleItem(new Item.Settings()));
    public static final Item JEAN_JACKET                = register("jean_jacket",               new ArmorItem(NyakoArmorMaterials.JEAN, ArmorItem.Type.CHESTPLATE, new Item.Settings().fireproof().maxDamage(ArmorItem.Type.CHESTPLATE.getMaxDamage(5))));
    public static final Item JEAN_HAT                   = register("jean_hat",                  new ArmorItem(NyakoArmorMaterials.JEAN, ArmorItem.Type.HELMET,  new Item.Settings().fireproof().maxDamage(ArmorItem.Type.HELMET.getMaxDamage(5))));
    public static final Item JEANS                      = register("jeans",                     new ArmorItem(NyakoArmorMaterials.JEAN, ArmorItem.Type.LEGGINGS,  new Item.Settings().fireproof().maxDamage(ArmorItem.Type.LEGGINGS.getMaxDamage(5))));
    public static final Item JEAN_SOCKS                 = register("jean_socks",                new ArmorItem(NyakoArmorMaterials.JEAN, ArmorItem.Type.BOOTS,  new Item.Settings().fireproof().maxDamage(ArmorItem.Type.BOOTS.getMaxDamage(5))));
    public static final Item TOTEM_OF_DYING             = register("totem_of_dying",            new TotemOfDyingItem(new Item.Settings().maxCount(1).rarity(Rarity.UNCOMMON)));
    public static final Item FOAM_ZOMBIE                = register("foam_zombie",               new FoamZombieItem(new Item.Settings()));
    public static final Item GROWN_FOAM_ZOMBIE          = register("grown_foam_zombie",         new GrownFoamZombieItem(new Item.Settings()));
    public static final Item MEGA_DIAMOND_PICKAXE       = register("mega_diamond_pickaxe",      new MegaDiamondPickaxeItem(new Item.Settings()));
    public static final Item SMITHING_HAMMER            = register("smithing_hammer",           new SmithingHammerItem(new Item.Settings().maxDamage(250)));
    public static final Item ROD_OF_DISCORD             = register("rod_of_discord",            new RodOfDiscordItem(new Item.Settings().maxCount(1).rarity(Rarity.EPIC)));
    public static final Item DIAMOND_APPLE              = register("diamond_apple",             new Item(new Item.Settings().rarity(Rarity.RARE).food(NyakoFoodComponents.DIAMOND_APPLE)));
    public static final Item EMERALD_APPLE              = register("emerald_apple",             new Item(new Item.Settings().rarity(Rarity.RARE).food(NyakoFoodComponents.EMERALD_APPLE)));
    public static final Item GREEN_APPLE                = register("green_apple",               new Item(new Item.Settings().food(FoodComponents.APPLE)));
    public static final Item SPECULAR_FISH              = register("specular_fish",             new Item(new Item.Settings().food(NyakoFoodComponents.SPECULAR_FISH)));
    public static final Item RECALL_POTION              = register("recall_potion",             new RecallPotionItem(new Item.Settings().maxCount(1)));
    public static final Item NETHER_REACTOR_CORE        = register("nether_reactor_core",       new BlockItem(NyakoBlocks.NETHER_REACTOR_CORE, new Item.Settings()));
    public static final Item GLOWING_OBSIDIAN           = register("glowing_obsidian",          new BlockItem(NyakoBlocks.GLOWING_OBSIDIAN, new Item.Settings()));
    public static final Item ENDER_GEM                  = register("ender_gem",                 new Item(new Item.Settings().rarity(Rarity.EPIC)));
    public static final Item ECHO_PEARL                 = register("echo_pearl",                new EchoPearlItem(new Item.Settings().rarity(Rarity.EPIC).maxCount(16)));

    public static final Item MUSIC_DISC_WOLVES = register("music_disc_wolves", new Item(new Item.Settings().maxCount(1).rarity(Rarity.RARE).jukeboxPlayable(NyakoJukeboxSongs.WOLVES)));
    public static final Item MUSIC_DISC_MASK = register("music_disc_mask", new Item(new Item.Settings().maxCount(1).rarity(Rarity.RARE).jukeboxPlayable(NyakoJukeboxSongs.MASK)));
    public static final Item MUSIC_DISC_CLUNK = register("music_disc_clunk", new Item(new Item.Settings().maxCount(1).rarity(Rarity.RARE).jukeboxPlayable(NyakoJukeboxSongs.CLUNK)));
    public static final Item MUSIC_DISC_MERRY = register("music_disc_merry", new Item(new Item.Settings().maxCount(1).rarity(Rarity.RARE).jukeboxPlayable(NyakoJukeboxSongs.MERRY)));
    public static final Item MUSIC_DISC_SAY_IT_AINT_SO = register("music_disc_say_it_aint_so", new Item(new Item.Settings().maxCount(1).rarity(Rarity.RARE).jukeboxPlayable(NyakoJukeboxSongs.SAY_IT_AINT_SO)));
    public static final Item MUSIC_DISC_MOONLIGHT = register("music_disc_moonlight", new Item(new Item.Settings().maxCount(1).rarity(Rarity.RARE).jukeboxPlayable(NyakoJukeboxSongs.MOONLIGHT)));
    public static final Item MUSIC_DISC_WELCOME = register("music_disc_welcome", new Item(new Item.Settings().maxCount(1).rarity(Rarity.RARE).jukeboxPlayable(NyakoJukeboxSongs.WELCOME)));
    public static final Item MUSIC_DISC_SKIBIDI = register("music_disc_skibidi", new Item(new Item.Settings().maxCount(1).rarity(Rarity.RARE).jukeboxPlayable(NyakoJukeboxSongs.SKIBIDI)));
    public static final Item MUSIC_DISC_MERRY2 = register("music_disc_merry2", new Item(new Item.Settings().maxCount(1).rarity(Rarity.RARE).jukeboxPlayable(NyakoJukeboxSongs.MERRY2)));
    public static final Item MUSIC_DISC_SKIBIDI_REAL = register("music_disc_skibidi_real", new Item(new Item.Settings().maxCount(1).rarity(Rarity.RARE).jukeboxPlayable(NyakoJukeboxSongs.SKIBIDI_REAL)));
    public static final Item MUSIC_DISC_ICEMAN = register("music_disc_iceman", new Item(new Item.Settings().maxCount(1).rarity(Rarity.RARE).jukeboxPlayable(NyakoJukeboxSongs.ICEMAN)));
    public static final Item MUSIC_DISC_DONT_TAP_THE_GLASS = register("music_disc_dont_tap_the_glass", new Item(new Item.Settings().maxCount(1).rarity(Rarity.RARE).jukeboxPlayable(NyakoJukeboxSongs.DONT_TAP_THE_GLASS)));
    public static final Item MUSIC_DISC_GAMERS_DELIGHT = register("music_disc_gamers_delight", new Item(new Item.Settings().maxCount(1).rarity(Rarity.RARE).jukeboxPlayable(NyakoJukeboxSongs.GAMERS_DELIGHT)));

    public static final Item ECHO_DIRT                  = register("echo_dirt",                 new BlockItem(NyakoBlocks.ECHO_DIRT, new Item.Settings()));
    public static final Item ECHO_STONE                 = register("echo_stone",                new BlockItem(NyakoBlocks.ECHO_STONE, new Item.Settings()));
    public static final Item ECHO_GROWTH                = register("echo_growth",               new BlockItem(NyakoBlocks.ECHO_GROWTH, new Item.Settings()));
    public static final Item ECHO_SLATE                 = register("echo_slate",                new BlockItem(NyakoBlocks.ECHO_SLATE, new Item.Settings()));

    public static final Item ECHO_SPINE                 = register("echo_spine",                new BlockItem(NyakoBlocks.ECHO_SPINE, new Item.Settings()));
    public static final Item STRIPPED_ECHO_SPINE        = register("stripped_echo_spine",       new BlockItem(NyakoBlocks.STRIPPED_ECHO_SPINE, new Item.Settings()));
    public static final Item ECHO_SPUR                  = register("echo_spur",                 new BlockItem(NyakoBlocks.ECHO_SPUR, new Item.Settings()));
    public static final Item STRIPPED_ECHO_SPUR         = register("stripped_echo_spur",        new BlockItem(NyakoBlocks.STRIPPED_ECHO_SPUR, new Item.Settings()));
    public static final Item ECHO_TRAPDOOR              = register("echo_trapdoor",             new BlockItem(NyakoBlocks.ECHO_TRAPDOOR, new Item.Settings()));
    public static final Item ECHO_PLANKS                = register("echo_planks",               new BlockItem(NyakoBlocks.ECHO_PLANKS, new Item.Settings()));
    public static final Item ECHO_DOOR                  = register("echo_door",                 new TallBlockItem(NyakoBlocks.ECHO_DOOR, new Item.Settings()));
    public static final Item ECHO_BUTTON                = register("echo_button",               new BlockItem(NyakoBlocks.ECHO_BUTTON, new Item.Settings()));
    public static final Item ECHO_FENCE                 = register("echo_fence",                new BlockItem(NyakoBlocks.ECHO_FENCE, new Item.Settings()));
    public static final Item ECHO_FENCE_GATE            = register("echo_fence_gate",           new BlockItem(NyakoBlocks.ECHO_FENCE_GATE, new Item.Settings()));
    public static final Item ECHO_PRESSURE_PLATE        = register("echo_pressure_plate",       new BlockItem(NyakoBlocks.ECHO_PRESSURE_PLATE, new Item.Settings()));
    public static final Item ECHO_SIGN                  = register("echo_sign",                 new SignItem(new Item.Settings().maxCount(16), NyakoBlocks.ECHO_SIGN, NyakoBlocks.ECHO_WALL_SIGN));
    public static final Item ECHO_HANGING_SIGN          = register("echo_hanging_sign",         new HangingSignItem(NyakoBlocks.ECHO_HANGING_SIGN, NyakoBlocks.ECHO_WALL_HANGING_SIGN, new Item.Settings().maxCount(16)));
    public static final Item ECHO_SLAB                  = register("echo_slab",                 new BlockItem(NyakoBlocks.ECHO_SLAB, new Item.Settings()));
    public static final Item ECHO_STAIRS                = register("echo_stairs",               new BlockItem(NyakoBlocks.ECHO_STAIRS, new Item.Settings()));
    public static final Item ECHO_BULB                  = register("echo_bulb",                 new BlockItem(NyakoBlocks.ECHO_BULB, new Item.Settings()));
    public static final Item ECHO_ROOTS                 = register("echo_roots",                new BlockItem(NyakoBlocks.ECHO_ROOTS, new Item.Settings()));
    public static final Item ECHO_LEAVES                = register("echo_leaves",               new BlockItem(NyakoBlocks.ECHO_LEAVES, new Item.Settings()));
    public static final Item ECHO_SPROUTBULB            = register("echo_sproutbulb",           new BlockItem(NyakoBlocks.ECHO_SPROUTBULB, new Item.Settings()));
    public static final Item ECHO_SPROUTHEART           = register("echo_sproutheart",          new BlockItem(NyakoBlocks.ECHO_SPROUTHEART, new Item.Settings()));
    public static final Item ECHO_SAPLING               = register("echo_sapling",              new BlockItem(NyakoBlocks.ECHO_SAPLING, new Item.Settings()));

    public static final Item BENTHIC_SPINE                 = register("benthic_spine",          new BlockItem(NyakoBlocks.BENTHIC_SPINE, new Item.Settings()));
    public static final Item STRIPPED_BENTHIC_SPINE        = register("stripped_benthic_spine", new BlockItem(NyakoBlocks.STRIPPED_BENTHIC_SPINE, new Item.Settings()));
    public static final Item BENTHIC_SPUR                  = register("benthic_spur",           new BlockItem(NyakoBlocks.BENTHIC_SPUR, new Item.Settings()));
    public static final Item STRIPPED_BENTHIC_SPUR         = register("stripped_benthic_spur",  new BlockItem(NyakoBlocks.STRIPPED_BENTHIC_SPUR, new Item.Settings()));
    public static final Item BENTHIC_TRAPDOOR              = register("benthic_trapdoor",       new BlockItem(NyakoBlocks.BENTHIC_TRAPDOOR, new Item.Settings()));
    public static final Item BENTHIC_PLANKS                = register("benthic_planks",         new BlockItem(NyakoBlocks.BENTHIC_PLANKS, new Item.Settings()));
    public static final Item BENTHIC_DOOR                  = register("benthic_door",           new TallBlockItem(NyakoBlocks.BENTHIC_DOOR, new Item.Settings()));
    public static final Item BENTHIC_BUTTON                = register("benthic_button",         new BlockItem(NyakoBlocks.BENTHIC_BUTTON, new Item.Settings()));
    public static final Item BENTHIC_FENCE                 = register("benthic_fence",          new BlockItem(NyakoBlocks.BENTHIC_FENCE, new Item.Settings()));
    public static final Item BENTHIC_FENCE_GATE            = register("benthic_fence_gate",     new BlockItem(NyakoBlocks.BENTHIC_FENCE_GATE, new Item.Settings()));
    public static final Item BENTHIC_PRESSURE_PLATE        = register("benthic_pressure_plate", new BlockItem(NyakoBlocks.BENTHIC_PRESSURE_PLATE, new Item.Settings()));
    public static final Item BENTHIC_SIGN                  = register("benthic_sign",           new SignItem(new Item.Settings().maxCount(16), NyakoBlocks.BENTHIC_SIGN, NyakoBlocks.BENTHIC_WALL_SIGN));
    public static final Item BENTHIC_HANGING_SIGN          = register("benthic_hanging_sign",   new HangingSignItem(NyakoBlocks.BENTHIC_HANGING_SIGN, NyakoBlocks.BENTHIC_WALL_HANGING_SIGN, new Item.Settings().maxCount(16)));
    public static final Item BENTHIC_SLAB                  = register("benthic_slab",           new BlockItem(NyakoBlocks.BENTHIC_SLAB, new Item.Settings()));
    public static final Item BENTHIC_STAIRS                = register("benthic_stairs",         new BlockItem(NyakoBlocks.BENTHIC_STAIRS, new Item.Settings()));
    public static final Item BENTHIC_LEAVES                = register("benthic_leaves",         new BlockItem(NyakoBlocks.BENTHIC_LEAVES, new Item.Settings()));
    public static final Item BENTHIC_SAPLING               = register("benthic_sapling",        new BlockItem(NyakoBlocks.BENTHIC_SAPLING, new Item.Settings()));

    public static final Item DECAYED_SPAWN_EGG          = register("decayed_spawn_egg",         new SpawnEggItem(NyakoEntities.DECAYED, 0x069D9C, 0x0B3539, new Item.Settings()));
    public static final Item HEART_BERRY                = register("heart_berry",               new HeartBerryItem(new Item.Settings().food(NyakoFoodComponents.HEART_BERRY).rarity(Rarity.RARE)));
    public static final Item HEART_CANISTER             = register("heart_canister",            new HeartCanisterItem(new Item.Settings().maxCount(10).rarity(Rarity.RARE)));
    public static final Item BURNING_SUPER_DEATH_SWORD  = register("burning_super_death_sword", new BurningSuperDeathSwordItem(new Item.Settings().maxCount(1).rarity(Rarity.EPIC).fireproof().attributeModifiers(SwordItem.createAttributeModifiers(ToolMaterials.NETHERITE, 3, -2.4F))));
    public static final Item ELYTRA_BLOCK               = register("elytra_block",              new BlockItem(NyakoBlocks.ELYTRA_BLOCK, new Item.Settings().rarity(Rarity.EPIC)));
    public static final Item STICKER_PACK               = register("sticker_pack",              new StickerPackItem(new Item.Settings().maxCount(1).rarity(Rarity.UNCOMMON)));
    public static final Item CONDENSED_MATTER_CONTAINER = register("condensed_matter_container",new CondensedMatterContainerItem(new Item.Settings().maxCount(1).rarity(Rarity.EPIC)));
    public static final Item OBSIDIAN_ARROW             = register("obsidian_arrow", new ObsidianArrowItem(new Item.Settings().maxCount(64)));
    public static final Item FIRE_ARROW                 = register("fire_arrow", new FireArrowItem(new Item.Settings().maxCount(64)));
    public static final Item CHARGED_IRON_BLOCK         = register("charged_iron_block", new BlockItem(NyakoBlocks.CHARGED_IRON_BLOCK, new Item.Settings().rarity(Rarity.EPIC)));
    public static final Item WOODEN_CRATE               = register("wooden_crate", new FishingCrateBlockItem(NyakoBlocks.WOODEN_CRATE, new Item.Settings().maxCount(16), NyakoLoot.WOODEN_CRATE_LOOT_TABLE));
    public static final Item IRON_CRATE                 = register("iron_crate", new FishingCrateBlockItem(NyakoBlocks.IRON_CRATE, new Item.Settings().maxCount(16), NyakoLoot.IRON_CRATE_LOOT_TABLE));
    public static final Item GOLDEN_CRATE               = register("golden_crate", new FishingCrateBlockItem(NyakoBlocks.GOLDEN_CRATE, new Item.Settings().maxCount(16), NyakoLoot.GOLDEN_CRATE_LOOT_TABLE));
    public static final Item DIAMOND_CRATE              = register("diamond_crate", new FishingCrateBlockItem(NyakoBlocks.DIAMOND_CRATE, new Item.Settings().maxCount(16), NyakoLoot.DIAMOND_CRATE_LOOT_TABLE));
    public static final Item NETHERITE_CRATE            = register("netherite_crate", new FishingCrateBlockItem(NyakoBlocks.NETHERITE_CRATE, new Item.Settings().maxCount(16), NyakoLoot.NETHERITE_CRATE_LOOT_TABLE));
    public static final Item FAN                        = register("fan", new BlockItem(NyakoBlocks.FAN, new Item.Settings()));

    public static final Item CONDENSED_MATTER_BLOCK     = register("condensed_matter_block", new BlockItem(NyakoBlocks.CONDENSED_MATTER_BLOCK, new Item.Settings().rarity(Rarity.EPIC)));
    public static final Item FULL_PISTON                = register("full_piston", new BlockItem(NyakoBlocks.FULL_PISTON, new Item.Settings()));

    public static final Item APPLE_INGOT                = register("apple_ingot", new Item(new Item.Settings()));
    public static final Item CARROT_NUGGET              = register("carrot_nugget", new Item(new Item.Settings()));

    public static final Item BOMB                       = register("bomb", new BombItem(new Item.Settings().maxCount(16)));
    public static final Item SAFETY_BOMB                = register("safety_bomb", new SafetyBombItem(new Item.Settings().maxCount(16)));
    public static final Item GRENADE                    = register("grenade", new GrenadeItem(new Item.Settings().maxCount(16)));
    public static final Item MOSS_BOMB                  = register("moss_bomb", new MossBombItem(new Item.Settings().maxCount(16)));
    public static final Item BOBM                       = register("bobm", new BobmItem(new Item.Settings().maxCount(16)));

    public static Item register(String id, Item item) {
        return Registry.register(Registries.ITEM, NyakoMod.id(id), item);
    }

    public static Item registerMC(String id, Item item) {
        return Registry.register(Registries.ITEM, Identifier.of("minecraft", id), item);
    }
}
