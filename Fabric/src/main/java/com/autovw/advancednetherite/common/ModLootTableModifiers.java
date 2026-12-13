package com.autovw.advancednetherite.common;

import com.autovw.advancednetherite.config.ConfigHelper;
import com.autovw.advancednetherite.core.util.ModTags;
import net.fabricmc.fabric.api.loot.v3.LootTableEvents;
import net.minecraft.advancements.predicates.*;
import net.minecraft.advancements.predicates.entity.EntityEquipmentPredicate;
import net.minecraft.advancements.predicates.entity.EntityPredicate;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.component.predicates.DataComponentPredicates;
import net.minecraft.core.component.predicates.EnchantmentsPredicate;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.CropBlock;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.Property;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.functions.SetItemCountFunction;
import net.minecraft.world.level.storage.loot.predicates.*;
import net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProviders;

import java.util.List;
import java.util.Optional;

/**
 * @author Autovw
 */
public final class ModLootTableModifiers
{
    private static final Identifier WHEAT = Identifier.withDefaultNamespace("blocks/wheat");
    private static final Identifier CARROTS = Identifier.withDefaultNamespace("blocks/carrots");
    private static final Identifier POTATOES = Identifier.withDefaultNamespace("blocks/potatoes");
    private static final Identifier BEETROOTS = Identifier.withDefaultNamespace("blocks/beetroots");
    private static final Identifier PHANTOM = Identifier.withDefaultNamespace("entities/phantom");
    private static final Identifier ZOMBIFIED_PIGLIN = Identifier.withDefaultNamespace("entities/zombified_piglin");
    private static final Identifier PIGLIN = Identifier.withDefaultNamespace("entities/piglin");
    private static final Identifier ENDERMAN = Identifier.withDefaultNamespace("entities/enderman");
    private static final Identifier IRON_ORE = Identifier.withDefaultNamespace("blocks/iron_ore");
    private static final Identifier DEEPSLATE_IRON_ORE = Identifier.withDefaultNamespace("blocks/deepslate_iron_ore");
    private static final Identifier GOLD_ORE = Identifier.withDefaultNamespace("blocks/gold_ore");
    private static final Identifier DEEPSLATE_GOLD_ORE = Identifier.withDefaultNamespace("blocks/deepslate_gold_ore");
    private static final Identifier EMERALD_ORE = Identifier.withDefaultNamespace("blocks/emerald_ore");
    private static final Identifier DEEPSLATE_EMERALD_ORE = Identifier.withDefaultNamespace("blocks/deepslate_emerald_ore");
    private static final Identifier DIAMOND_ORE = Identifier.withDefaultNamespace("blocks/diamond_ore");
    private static final Identifier DEEPSLATE_DIAMOND_ORE = Identifier.withDefaultNamespace("blocks/deepslate_diamond_ore");
    private static final Identifier NETHER_GOLD_ORE = Identifier.withDefaultNamespace("blocks/netherite_gold_ore");

    public static void modifyTables()
    {
        LootTableEvents.MODIFY.register(((key, tableBuilder, source, provider) ->
        {
            Identifier id = key.identifier();
            HolderLookup.RegistryLookup<Item> itemRegistries = provider.lookupOrThrow(Registries.ITEM);
            HolderLookup.RegistryLookup<Block> blockRegistries = provider.lookupOrThrow(Registries.BLOCK);
            // ADDITIONAL CROP DROPS START //
            if (source.isBuiltin() && id.equals(WHEAT))
            {
                LootPool.Builder pool = cropDropPool(itemRegistries, blockRegistries, Blocks.WHEAT, BlockStateProperties.AGE_7, (float) ConfigHelper.get().getServer().getAdditionalDropProperties().getAdditionalWheatDropChance(), Items.WHEAT, 0, 2);
                tableBuilder.withPool(pool);
            }

            if (source.isBuiltin() && id.equals(CARROTS))
            {
                LootPool.Builder pool = cropDropPool(itemRegistries, blockRegistries, Blocks.CARROTS, BlockStateProperties.AGE_7, (float) ConfigHelper.get().getServer().getAdditionalDropProperties().getAdditionalCarrotsDropChance(), Items.CARROT, 0, 2);
                tableBuilder.withPool(pool);
            }

            if (source.isBuiltin() && id.equals(POTATOES))
            {
                LootPool.Builder pool = cropDropPool(itemRegistries, blockRegistries, Blocks.POTATOES, BlockStateProperties.AGE_7, (float) ConfigHelper.get().getServer().getAdditionalDropProperties().getAdditionalPotatoesDropChance(), Items.POTATO, 0, 1);
                tableBuilder.withPool(pool);
            }

            if (source.isBuiltin() && id.equals(BEETROOTS))
            {
                LootPool.Builder pool = cropDropPool(itemRegistries, blockRegistries, Blocks.BEETROOTS, BlockStateProperties.AGE_3, (float) ConfigHelper.get().getServer().getAdditionalDropProperties().getAdditionalBeetrootsDropChance(), Items.BEETROOT, 1, 2);
                tableBuilder.withPool(pool);
            }
            // ADDITIONAL CROP DROPS END //

            // ADDITIONAL MOB DROPS START //
            if (source.isBuiltin() && id.equals(PHANTOM))
            {
                LootPool.Builder pool = mobDropPool(itemRegistries, (float) ConfigHelper.get().getServer().getAdditionalDropProperties().getAdditionalPhantomDropChance(), Items.PHANTOM_MEMBRANE, 0, 2, ModTags.DROPS_ADDITIONAL_PHANTOM_LOOT);
                tableBuilder.withPool(pool);
            }

            if (source.isBuiltin() && id.equals(ZOMBIFIED_PIGLIN))
            {
                LootPool.Builder pool = mobDropPool(itemRegistries, (float) ConfigHelper.get().getServer().getAdditionalDropProperties().getAdditionalZombifiedPiglinDropChance(), Items.GOLD_NUGGET, 0, 3, ModTags.DROPS_ADDITIONAL_ZOMBIFIED_PIGLIN_LOOT);
                tableBuilder.withPool(pool);
            }

            if (source.isBuiltin() && id.equals(PIGLIN))
            {
                LootPool.Builder pool = mobDropPool(itemRegistries, (float) ConfigHelper.get().getServer().getAdditionalDropProperties().getAdditionalPiglinDropChance(), Items.GOLD_INGOT, 1, 1, ModTags.DROPS_ADDITIONAL_PIGLIN_LOOT);
                tableBuilder.withPool(pool);
            }

            if (source.isBuiltin() && id.equals(ENDERMAN))
            {
                LootPool.Builder pool = mobDropPool(itemRegistries, (float) ConfigHelper.get().getServer().getAdditionalDropProperties().getAdditionalEndermanDropChance(), Items.ENDER_PEARL, 0, 1, ModTags.DROPS_ADDITIONAL_ENDERMAN_LOOT);
                tableBuilder.withPool(pool);
            }
            // ADDITIONAL MOB DROPS END //

            // ADDITIONAL ORE DROPS START //
            if (source.isBuiltin() && (id.equals(IRON_ORE) || id.equals(DEEPSLATE_IRON_ORE)))
            {
                LootPool.Builder pool = oreDropPool(provider, (float) ConfigHelper.get().getServer().getAdditionalDropProperties().getAdditionalRawIronDropChance(), Items.RAW_IRON, 1, 2, ModTags.DROPS_ADDITIONAL_IRON);
                tableBuilder.withPool(pool);
            }

            if (source.isBuiltin() && (id.equals(GOLD_ORE) || id.equals(DEEPSLATE_GOLD_ORE)))
            {
                LootPool.Builder pool = oreDropPool(provider, (float) ConfigHelper.get().getServer().getAdditionalDropProperties().getAdditionalRawGoldDropChance(), Items.RAW_GOLD, 1, 1, ModTags.DROPS_ADDITIONAL_GOLD);
                tableBuilder.withPool(pool);
            }

            if (source.isBuiltin() && (id.equals(EMERALD_ORE) || id.equals(DEEPSLATE_EMERALD_ORE)))
            {
                LootPool.Builder pool = oreDropPool(provider, (float) ConfigHelper.get().getServer().getAdditionalDropProperties().getAdditionalEmeraldDropChance(), Items.EMERALD, 1, 1, ModTags.DROPS_ADDITIONAL_EMERALD);
                tableBuilder.withPool(pool);
            }

            if (source.isBuiltin() && (id.equals(DIAMOND_ORE) || id.equals(DEEPSLATE_DIAMOND_ORE)))
            {
                LootPool.Builder pool = oreDropPool(provider, (float) ConfigHelper.get().getServer().getAdditionalDropProperties().getAdditionalDiamondDropChance(), Items.DIAMOND, 1, 1, ModTags.DROPS_ADDITIONAL_DIAMOND);
                tableBuilder.withPool(pool);
            }

            if (source.isBuiltin() && id.equals(NETHER_GOLD_ORE))
            {
                LootPool.Builder pool = oreDropPool(provider, (float) ConfigHelper.get().getServer().getAdditionalDropProperties().getAdditionalGoldNuggetDropChance(), Items.GOLD_NUGGET, 1, 3, ModTags.DROPS_ADDITIONAL_GOLD);
                tableBuilder.withPool(pool);
            }
            // ADDITIONAL ORE DROPS END //
        }));
    }

    private static LootPool.Builder cropDropPool(HolderLookup.RegistryLookup<Item> itemRegistries, HolderLookup.RegistryLookup<Block> blockRegistries, Block cropBlock, Property<?> ageProperty, float dropChance, ItemLike dropItem, int minDrop, int maxDrop)
    {
        String maxAge = String.valueOf(((CropBlock) cropBlock).getMaxAge());
        return LootPool.lootPool()
            .when(MatchBlock.blockMatches(BlockPredicate.Builder.block().of(blockRegistries, cropBlock).setProperties(StatePropertiesPredicate.Builder.properties().hasProperty(ageProperty, maxAge))))
            .when(MatchTool.toolMatches(ItemPredicate.Builder.item().of(itemRegistries, ModTags.DROPS_ADDITIONAL_CROPS)))
            .when(LootItemRandomChanceCondition.randomChance(dropChance))
            .add(LootItem.lootTableItem(dropItem))
            .apply(SetItemCountFunction.setCount(ContextIntProviders.between(minDrop, maxDrop)).build());
    }

    private static LootPool.Builder mobDropPool(HolderLookup.RegistryLookup<Item> registryLookup, float dropChance, Item dropItem, int minDrop, int maxDrop, TagKey<Item> toolTag)
    {
        ItemPredicate mainHandItemPredicate = ItemPredicate.Builder.item().of(registryLookup, toolTag).build();
        EntityEquipmentPredicate equipmentPredicate = new EntityEquipmentPredicate(Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty(), Optional.of(mainHandItemPredicate), Optional.empty());
        return LootPool.lootPool()
                .when(LootItemEntityPropertyCondition.hasProperties(LootContext.EntityTarget.ATTACKER, EntityPredicate.Builder.entity().equipment(equipmentPredicate)))
                .when(LootItemRandomChanceCondition.randomChance(dropChance))
                .add(LootItem.lootTableItem(dropItem))
                .apply(SetItemCountFunction.setCount(ContextIntProviders.between(minDrop, maxDrop)).build());
    }

    private static LootPool.Builder oreDropPool(HolderLookup.Provider registryProvider, float dropChance, Item dropItem, int minDrop, int maxDrop, TagKey<Item> toolTag)
    {
        HolderLookup.RegistryLookup<Item> registryLookup = registryProvider.lookupOrThrow(Registries.ITEM);
        HolderLookup.RegistryLookup<Enchantment> enchantmentLookup = registryProvider.lookupOrThrow(Registries.ENCHANTMENT);
        return LootPool.lootPool()
                .when(MatchTool.toolMatches(ItemPredicate.Builder.item().of(registryLookup, toolTag)))
                .when(InvertedLootItemCondition.invert(
                        MatchTool.toolMatches(
                                ItemPredicate.Builder.item()
                                        .withComponents(DataComponentMatchers.Builder.components()
                                                .partial(DataComponentPredicates.ENCHANTMENTS, EnchantmentsPredicate.enchantments(
                                                        List.of(new EnchantmentPredicate(enchantmentLookup.getOrThrow(Enchantments.SILK_TOUCH), MinMaxBounds.Ints.atLeast(1)))
                                                )).build())
                )))
                .when(LootItemRandomChanceCondition.randomChance(dropChance))
                .add(LootItem.lootTableItem(dropItem))
                .apply(SetItemCountFunction.setCount(ContextIntProviders.between(minDrop, maxDrop)).build());
    }
}
