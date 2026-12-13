package com.autovw.advancednetherite.datagen.providers;

import com.autovw.advancednetherite.core.ModBlocks;
import com.autovw.advancednetherite.core.ModItems;
import com.autovw.advancednetherite.core.util.ModEquipmentAssets;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.ModelProvider;
import net.minecraft.client.data.models.model.*;
import net.minecraft.client.renderer.item.ClientItem;
import net.minecraft.client.renderer.item.CuboidItemModelWrapper;
import net.minecraft.client.resources.model.sprite.Material;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.equipment.EquipmentAsset;
import net.minecraft.world.item.equipment.trim.TrimMaterials;
import net.minecraft.world.level.block.Block;

import java.util.List;
import java.util.Map;
import java.util.Optional;

/**
 * @author Autovw
 */
public class ModModelProvider extends ModelProvider
{
    public ModModelProvider(PackOutput packOutput, String modId)
    {
        super(packOutput);
        packOutput.withModId(modId);
    }

    @Override
    protected void registerModels(BlockModelGenerators blockModels, ItemModelGenerators itemModels)
    {
        /* Blocks */
        blockModel(blockModels, ModBlocks.NETHERITE_IRON_BLOCK);
        blockModel(blockModels, ModBlocks.NETHERITE_GOLD_BLOCK);
        blockModel(blockModels, ModBlocks.NETHERITE_EMERALD_BLOCK);
        blockModel(blockModels, ModBlocks.NETHERITE_DIAMOND_BLOCK);

        /* Ingots */
        itemModel(itemModels, ModItems.NETHERITE_IRON_INGOT);
        itemModel(itemModels, ModItems.NETHERITE_GOLD_INGOT);
        itemModel(itemModels, ModItems.NETHERITE_EMERALD_INGOT);
        itemModel(itemModels, ModItems.NETHERITE_DIAMOND_INGOT);

        /* Armor sets */
        armorModel(itemModels, ModItems.NETHERITE_IRON_HELMET, Map.of(TrimMaterials.Palette.NETHERITE, TrimMaterials.Palette.NETHERITE));
        armorModel(itemModels, ModItems.NETHERITE_IRON_CHESTPLATE, Map.of(TrimMaterials.Palette.NETHERITE, TrimMaterials.Palette.NETHERITE));
        armorModel(itemModels, ModItems.NETHERITE_IRON_LEGGINGS, Map.of(TrimMaterials.Palette.NETHERITE, TrimMaterials.Palette.NETHERITE));
        armorModel(itemModels, ModItems.NETHERITE_IRON_BOOTS, Map.of(TrimMaterials.Palette.NETHERITE, TrimMaterials.Palette.NETHERITE));

        armorModel(itemModels, ModItems.NETHERITE_GOLD_HELMET, Map.of(TrimMaterials.Palette.NETHERITE, TrimMaterials.Palette.NETHERITE));
        armorModel(itemModels, ModItems.NETHERITE_GOLD_CHESTPLATE, Map.of(TrimMaterials.Palette.NETHERITE, TrimMaterials.Palette.NETHERITE));
        armorModel(itemModels, ModItems.NETHERITE_GOLD_LEGGINGS, Map.of(TrimMaterials.Palette.NETHERITE, TrimMaterials.Palette.NETHERITE));
        armorModel(itemModels, ModItems.NETHERITE_GOLD_BOOTS, Map.of(TrimMaterials.Palette.NETHERITE, TrimMaterials.Palette.NETHERITE));

        armorModel(itemModels, ModItems.NETHERITE_EMERALD_HELMET, Map.of(TrimMaterials.Palette.NETHERITE, TrimMaterials.Palette.NETHERITE));
        armorModel(itemModels, ModItems.NETHERITE_EMERALD_CHESTPLATE, Map.of(TrimMaterials.Palette.NETHERITE, TrimMaterials.Palette.NETHERITE));
        armorModel(itemModels, ModItems.NETHERITE_EMERALD_LEGGINGS, Map.of(TrimMaterials.Palette.NETHERITE, TrimMaterials.Palette.NETHERITE));
        armorModel(itemModels, ModItems.NETHERITE_EMERALD_BOOTS, Map.of(TrimMaterials.Palette.NETHERITE, TrimMaterials.Palette.NETHERITE));

        armorModel(itemModels, ModItems.NETHERITE_DIAMOND_HELMET, Map.of(TrimMaterials.Palette.NETHERITE, TrimMaterials.Palette.NETHERITE));
        armorModel(itemModels, ModItems.NETHERITE_DIAMOND_CHESTPLATE, Map.of(TrimMaterials.Palette.NETHERITE, TrimMaterials.Palette.NETHERITE));
        armorModel(itemModels, ModItems.NETHERITE_DIAMOND_LEGGINGS, Map.of(TrimMaterials.Palette.NETHERITE, TrimMaterials.Palette.NETHERITE));
        armorModel(itemModels, ModItems.NETHERITE_DIAMOND_BOOTS, Map.of(TrimMaterials.Palette.NETHERITE, TrimMaterials.Palette.NETHERITE));

        /* Axes */
        toolModel(itemModels, ModItems.NETHERITE_IRON_AXE);
        toolModel(itemModels, ModItems.NETHERITE_GOLD_AXE);
        toolModel(itemModels, ModItems.NETHERITE_EMERALD_AXE);
        toolModel(itemModels, ModItems.NETHERITE_DIAMOND_AXE);

        /* Hoes */
        toolModel(itemModels, ModItems.NETHERITE_IRON_HOE);
        toolModel(itemModels, ModItems.NETHERITE_GOLD_HOE);
        toolModel(itemModels, ModItems.NETHERITE_EMERALD_HOE);
        toolModel(itemModels, ModItems.NETHERITE_DIAMOND_HOE);

        /* Pickaxes */
        toolModel(itemModels, ModItems.NETHERITE_IRON_PICKAXE);
        toolModel(itemModels, ModItems.NETHERITE_GOLD_PICKAXE);
        toolModel(itemModels, ModItems.NETHERITE_EMERALD_PICKAXE);
        toolModel(itemModels, ModItems.NETHERITE_DIAMOND_PICKAXE);

        /* Shovels */
        toolModel(itemModels, ModItems.NETHERITE_IRON_SHOVEL);
        toolModel(itemModels, ModItems.NETHERITE_GOLD_SHOVEL);
        toolModel(itemModels, ModItems.NETHERITE_EMERALD_SHOVEL);
        toolModel(itemModels, ModItems.NETHERITE_DIAMOND_SHOVEL);

        /* Swords */
        toolModel(itemModels, ModItems.NETHERITE_IRON_SWORD);
        toolModel(itemModels, ModItems.NETHERITE_GOLD_SWORD);
        toolModel(itemModels, ModItems.NETHERITE_EMERALD_SWORD);
        toolModel(itemModels, ModItems.NETHERITE_DIAMOND_SWORD);

        /* Spears */
        spearModel(itemModels, ModItems.NETHERITE_IRON_SPEAR);
        spearModel(itemModels, ModItems.NETHERITE_GOLD_SPEAR);
        spearModel(itemModels, ModItems.NETHERITE_EMERALD_SPEAR);
        spearModel(itemModels, ModItems.NETHERITE_DIAMOND_SPEAR);
    }

    public void blockModel(BlockModelGenerators blockModels, Block block)
    {
        blockModels.createTrivialCube(block);
    }

    public void itemModel(ItemModelGenerators itemModels, Item item)
    {
        this.itemModel(itemModels, item, ModelTemplates.FLAT_ITEM);
    }

    public void toolModel(ItemModelGenerators itemModels, Item item)
    {
        this.itemModel(itemModels, item, ModelTemplates.FLAT_HANDHELD_ITEM);
    }

    public void itemModel(ItemModelGenerators itemModels, Item item, ModelTemplate template)
    {
        Identifier itemId = BuiltInRegistries.ITEM.getKey(item);
        Identifier textureLoc = Identifier.fromNamespaceAndPath(itemId.getNamespace(), "item/" + itemId.getPath());
        TextureMapping textureMapping = new TextureMapping().put(TextureSlot.LAYER0, new Material(textureLoc));
        itemModels.itemModelOutput.accept(item, new CuboidItemModelWrapper.Unbaked(template.create(item, textureMapping, itemModels.modelOutput), Optional.empty(), List.of()));
    }

    public void armorModel(ItemModelGenerators itemModels, Item item, Map<TrimMaterials.Palette, TrimMaterials.Palette> trimPaletteReplacements)
    {
        Identifier id = BuiltInRegistries.ITEM.getKey(item);
        Identifier armorType = null;
        if (id.getPath().contains("helmet"))
            armorType = ItemModelGenerators.TRIM_PREFIX_HELMET;
        else if (id.getPath().contains("chestplate"))
            armorType = ItemModelGenerators.TRIM_PREFIX_CHESTPLATE;
        else if (id.getPath().contains("leggings"))
            armorType = ItemModelGenerators.TRIM_PREFIX_LEGGINGS;
        else if (id.getPath().contains("boots"))
            armorType = ItemModelGenerators.TRIM_PREFIX_BOOTS;
        itemModels.generateTrimmableItem(item, armorType, false, trimPaletteReplacements);
    }

    public void spearModel(ItemModelGenerators itemModels, Item item)
    {
        Identifier itemId = BuiltInRegistries.ITEM.getKey(item);
        Identifier textureLoc = Identifier.fromNamespaceAndPath(itemId.getNamespace(), "item/" + itemId.getPath());
        TextureMapping textureMapping = new TextureMapping().put(TextureSlot.LAYER0, new Material(textureLoc));
        CuboidItemModelWrapper.Unbaked model = new CuboidItemModelWrapper.Unbaked(ModelTemplates.FLAT_ITEM.create(item, textureMapping, itemModels.modelOutput), Optional.empty(), List.of());

        TextureMapping textureMappingInHand = new TextureMapping().put(TextureSlot.LAYER0, new Material(Identifier.fromNamespaceAndPath(itemId.getNamespace(), "item/" + itemId.getPath() + "_in_hand")));
        CuboidItemModelWrapper.Unbaked modelInHand = new CuboidItemModelWrapper.Unbaked(ModelTemplates.SPEAR_IN_HAND.create(item, textureMappingInHand, itemModels.modelOutput), Optional.empty(), List.of());

        itemModels.itemModelOutput.accept(item, ItemModelGenerators.createFlatModelDispatch(model, modelInHand), new ClientItem.Properties(true, false, 1.95F));
    }
}
