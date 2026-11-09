package net.lixir.pre.common.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.lixir.pre.common.init.PREItems;
import net.lixir.pre.common.init.PRELootTables;
import net.minecraft.item.Items;
import net.minecraft.registry.RegistryWrapper;
import org.jetbrains.annotations.NotNull;

import java.util.concurrent.CompletableFuture;

public class PRERecyclableItemProvider extends RecyclableItemProvider {
    public PRERecyclableItemProvider(@NotNull FabricDataOutput output, CompletableFuture<RegistryWrapper.WrapperLookup> registryLookup) {
        super(output, registryLookup);
    }

    @Override
    protected void addRecyclableItems() {

        // Common Recycle
        add(Items.ROTTEN_FLESH, PRELootTables.COMMON_RECYCLE);
        add(Items.LEATHER, PRELootTables.COMMON_RECYCLE);
        add(Items.SPIDER_EYE, PRELootTables.COMMON_RECYCLE);
        add(Items.FERMENTED_SPIDER_EYE, PRELootTables.COMMON_RECYCLE);
        add(Items.STRING, PRELootTables.COMMON_RECYCLE);
        add(Items.BONE, PRELootTables.COMMON_RECYCLE);
        add(Items.BONE_MEAL, PRELootTables.COMMON_RECYCLE);
        add(Items.SLIME_BALL, PRELootTables.COMMON_RECYCLE);
        add(Items.MAGMA_CREAM, PRELootTables.COMMON_RECYCLE);
        add(Items.ARMADILLO_SCUTE, PRELootTables.COMMON_RECYCLE);
        add(Items.ENDER_PEARL, PRELootTables.COMMON_RECYCLE);
        add(Items.BLAZE_ROD, PRELootTables.COMMON_RECYCLE);
        add(Items.BLAZE_POWDER, PRELootTables.COMMON_RECYCLE);
        add(Items.GUNPOWDER, PRELootTables.COMMON_RECYCLE);
        add(Items.FLINT, PRELootTables.COMMON_RECYCLE);
        add(Items.CLAY_BALL, PRELootTables.COMMON_RECYCLE);
        add(Items.POINTED_DRIPSTONE, PRELootTables.COMMON_RECYCLE);
        add(Items.DRIPSTONE_BLOCK, PRELootTables.COMMON_RECYCLE);
        add(Items.REDSTONE, PRELootTables.COMMON_RECYCLE);
        add(Items.CHAIN, PRELootTables.COMMON_RECYCLE);
        add(Items.RABBIT_HIDE, PRELootTables.COMMON_RECYCLE);
        add(Items.FEATHER, PRELootTables.COMMON_RECYCLE);
        add(Items.SUGAR, PRELootTables.COMMON_RECYCLE);
        add(Items.BOOK, PRELootTables.COMMON_RECYCLE);
        add(Items.PAPER, PRELootTables.COMMON_RECYCLE);
        add(Items.STICK, PRELootTables.COMMON_RECYCLE);
        add(Items.BOWL, PRELootTables.COMMON_RECYCLE);
        add(Items.POISONOUS_POTATO, PRELootTables.COMMON_RECYCLE);
        add(Items.OAK_SAPLING, PRELootTables.COMMON_RECYCLE);
        add(Items.SPRUCE_SAPLING, PRELootTables.COMMON_RECYCLE);
        add(Items.ACACIA_SAPLING, PRELootTables.COMMON_RECYCLE);
        add(Items.BIRCH_SAPLING, PRELootTables.COMMON_RECYCLE);
        add(Items.CHERRY_SAPLING, PRELootTables.COMMON_RECYCLE);
        add(Items.DARK_OAK_SAPLING, PRELootTables.COMMON_RECYCLE);
        add(Items.JUNGLE_SAPLING, PRELootTables.COMMON_RECYCLE);
        add(Items.PALE_OAK_SAPLING, PRELootTables.COMMON_RECYCLE);
        add(Items.GLISTERING_MELON_SLICE, PRELootTables.COMMON_RECYCLE);
        add(Items.HONEYCOMB, PRELootTables.COMMON_RECYCLE);
        add(Items.NETHER_WART, PRELootTables.COMMON_RECYCLE);
        add(Items.RESIN_CLUMP, PRELootTables.COMMON_RECYCLE);
        add(Items.RESIN_BRICK, PRELootTables.COMMON_RECYCLE);
        add(Items.NETHER_BRICK, PRELootTables.COMMON_RECYCLE);
        add(Items.BRICK, PRELootTables.COMMON_RECYCLE);
        add(Items.GLASS_BOTTLE, PRELootTables.COMMON_RECYCLE);
        add(Items.DISC_FRAGMENT_5, PRELootTables.COMMON_RECYCLE);
        add(Items.GLOW_INK_SAC, PRELootTables.COMMON_RECYCLE);
        add(Items.INK_SAC, PRELootTables.COMMON_RECYCLE);
        add(Items.BREEZE_ROD, PRELootTables.COMMON_RECYCLE);
        add(Items.WIND_CHARGE, PRELootTables.COMMON_RECYCLE);
        add(Items.NAME_TAG, PRELootTables.COMMON_RECYCLE);
        add(Items.SHULKER_SHELL, PRELootTables.COMMON_RECYCLE);
        add(Items.PRISMARINE_SHARD, PRELootTables.COMMON_RECYCLE);
        add(Items.PRISMARINE_CRYSTALS, PRELootTables.COMMON_RECYCLE);
        add(Items.GLOWSTONE_DUST, PRELootTables.COMMON_RECYCLE);

        // Rare Recycle
        add(Items.CREEPER_HEAD, PRELootTables.RARE_RECYCLE);
        add(Items.ZOMBIE_HEAD, PRELootTables.RARE_RECYCLE);
        add(Items.PIGLIN_HEAD, PRELootTables.RARE_RECYCLE);
        add(Items.SKELETON_SKULL, PRELootTables.RARE_RECYCLE);
        add(Items.WITHER_SKELETON_SKULL, PRELootTables.RARE_RECYCLE);
        add(Items.PLAYER_HEAD, PRELootTables.RARE_RECYCLE);
        add(Items.NAUTILUS_SHELL, PRELootTables.RARE_RECYCLE);
        add(Items.HEART_OF_THE_SEA, PRELootTables.RARE_RECYCLE);
        add(Items.TURTLE_SCUTE, PRELootTables.RARE_RECYCLE);
        add(Items.PIGLIN_BANNER_PATTERN, PRELootTables.RARE_RECYCLE);
        add(Items.CREEPER_BANNER_PATTERN, PRELootTables.RARE_RECYCLE);
        add(Items.FLOW_BANNER_PATTERN, PRELootTables.RARE_RECYCLE);
        add(Items.FLOWER_BANNER_PATTERN, PRELootTables.RARE_RECYCLE);
        add(Items.GLOBE_BANNER_PATTERN, PRELootTables.RARE_RECYCLE);
        add(Items.CREEPER_BANNER_PATTERN, PRELootTables.RARE_RECYCLE);
        add(Items.FIELD_MASONED_BANNER_PATTERN, PRELootTables.RARE_RECYCLE);
        add(Items.MOJANG_BANNER_PATTERN, PRELootTables.RARE_RECYCLE);
        add(Items.GUSTER_BANNER_PATTERN, PRELootTables.RARE_RECYCLE);
        add(Items.SKULL_BANNER_PATTERN, PRELootTables.RARE_RECYCLE);
        add(Items.BORDURE_INDENTED_BANNER_PATTERN, PRELootTables.RARE_RECYCLE);
        add(Items.GOAT_HORN, PRELootTables.RARE_RECYCLE);
        add(Items.MUSIC_DISC_13, PRELootTables.RARE_RECYCLE);
        add(Items.MUSIC_DISC_CAT, PRELootTables.RARE_RECYCLE);
        add(Items.MUSIC_DISC_BLOCKS, PRELootTables.RARE_RECYCLE);
        add(Items.MUSIC_DISC_CHIRP, PRELootTables.RARE_RECYCLE);
        add(Items.MUSIC_DISC_FAR, PRELootTables.RARE_RECYCLE);
        add(Items.MUSIC_DISC_MALL, PRELootTables.RARE_RECYCLE);
        add(Items.MUSIC_DISC_MELLOHI, PRELootTables.RARE_RECYCLE);
        add(Items.MUSIC_DISC_STAL, PRELootTables.RARE_RECYCLE);
        add(Items.MUSIC_DISC_STRAD, PRELootTables.RARE_RECYCLE);
        add(Items.MUSIC_DISC_WARD, PRELootTables.RARE_RECYCLE);
        add(Items.MUSIC_DISC_11, PRELootTables.RARE_RECYCLE);
        add(Items.MUSIC_DISC_WAIT, PRELootTables.RARE_RECYCLE);
        add(Items.MUSIC_DISC_CREATOR, PRELootTables.RARE_RECYCLE);
        add(Items.MUSIC_DISC_CREATOR_MUSIC_BOX, PRELootTables.RARE_RECYCLE);
        add(Items.MUSIC_DISC_OTHERSIDE, PRELootTables.RARE_RECYCLE);
        add(Items.MUSIC_DISC_PRECIPICE, PRELootTables.RARE_RECYCLE);
        add(Items.MUSIC_DISC_RELIC, PRELootTables.RARE_RECYCLE);
        add(Items.MUSIC_DISC_5, PRELootTables.RARE_RECYCLE);
        add(Items.BOLT_ARMOR_TRIM_SMITHING_TEMPLATE, PRELootTables.RARE_RECYCLE);
        add(Items.COAST_ARMOR_TRIM_SMITHING_TEMPLATE, PRELootTables.RARE_RECYCLE);
        add(Items.EYE_ARMOR_TRIM_SMITHING_TEMPLATE, PRELootTables.RARE_RECYCLE);
        add(Items.FLOW_ARMOR_TRIM_SMITHING_TEMPLATE, PRELootTables.RARE_RECYCLE);
        add(Items.DUNE_ARMOR_TRIM_SMITHING_TEMPLATE, PRELootTables.RARE_RECYCLE);
        add(Items.HOST_ARMOR_TRIM_SMITHING_TEMPLATE, PRELootTables.RARE_RECYCLE);
        add(Items.RAISER_ARMOR_TRIM_SMITHING_TEMPLATE, PRELootTables.RARE_RECYCLE);
        add(Items.RIB_ARMOR_TRIM_SMITHING_TEMPLATE, PRELootTables.RARE_RECYCLE);
        add(Items.SENTRY_ARMOR_TRIM_SMITHING_TEMPLATE, PRELootTables.RARE_RECYCLE);
        add(Items.SHAPER_ARMOR_TRIM_SMITHING_TEMPLATE, PRELootTables.RARE_RECYCLE);
        add(Items.SILENCE_ARMOR_TRIM_SMITHING_TEMPLATE, PRELootTables.RARE_RECYCLE);
        add(Items.SNOUT_ARMOR_TRIM_SMITHING_TEMPLATE, PRELootTables.RARE_RECYCLE);
        add(Items.SPIRE_ARMOR_TRIM_SMITHING_TEMPLATE, PRELootTables.RARE_RECYCLE);
        add(Items.WILD_ARMOR_TRIM_SMITHING_TEMPLATE, PRELootTables.RARE_RECYCLE);
        add(Items.WAYFINDER_ARMOR_TRIM_SMITHING_TEMPLATE, PRELootTables.RARE_RECYCLE);
        add(Items.VEX_ARMOR_TRIM_SMITHING_TEMPLATE, PRELootTables.RARE_RECYCLE);
        add(Items.TIDE_ARMOR_TRIM_SMITHING_TEMPLATE, PRELootTables.RARE_RECYCLE);
        add(PREItems.BASIC_UPGRADE_SMITHING_TEMPLATE, PRELootTables.RARE_RECYCLE);
        add(Items.BEACON,PRELootTables.RARE_RECYCLE);
        add(Items.NETHER_STAR,PRELootTables.RARE_RECYCLE);
        add(Items.HEAVY_CORE,PRELootTables.RARE_RECYCLE);
        add(Items.NETHERITE_UPGRADE_SMITHING_TEMPLATE, PRELootTables.RARE_RECYCLE);
        add(Items.PITCHER_POD, PRELootTables.RARE_RECYCLE);
        add(Items.TORCHFLOWER_SEEDS, PRELootTables.RARE_RECYCLE);
        add(Items.ENCHANTED_GOLDEN_APPLE, PRELootTables.RARE_RECYCLE);
        add(Items.DRAGON_BREATH, PRELootTables.RARE_RECYCLE);
        add(Items.GHAST_TEAR, PRELootTables.RARE_RECYCLE);
        add(Items.PHANTOM_MEMBRANE, PRELootTables.RARE_RECYCLE);
        add(Items.RABBIT_FOOT, PRELootTables.RARE_RECYCLE);
        add(Items.TRIAL_KEY, PRELootTables.RARE_RECYCLE);
        add(Items.OMINOUS_TRIAL_KEY, PRELootTables.RARE_RECYCLE);

        // Relic Recycle
        add(Items.RECOVERY_COMPASS, PRELootTables.RELIC_RECYCLE);
        add(Items.MACE, PRELootTables.RELIC_RECYCLE);
        add(Items.TRIDENT,PRELootTables.RELIC_RECYCLE);
        add(PREItems.TRANSENDER, PRELootTables.RELIC_RECYCLE);
        add(PREItems.ALUMNABRASS_BRUSH, PRELootTables.RELIC_RECYCLE);
        add(PREItems.OLD_CLOCK, PRELootTables.RELIC_RECYCLE);
        add(PREItems.NETHERITE_SPEAR, PRELootTables.RELIC_RECYCLE);
        add(PREItems.ELECTRUM_SPEAR, PRELootTables.RELIC_RECYCLE);
        add(PREItems.ALUMNABRASS_SPEAR, PRELootTables.RELIC_RECYCLE);
        add(PREItems.VOCALITE_SPEAR, PRELootTables.RELIC_RECYCLE);
    }
}
