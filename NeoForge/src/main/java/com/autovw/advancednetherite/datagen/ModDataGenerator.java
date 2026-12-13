package com.autovw.advancednetherite.datagen;

import com.autovw.advancednetherite.AdvancedNetherite;
import com.autovw.advancednetherite.api.annotation.Internal;
import com.autovw.advancednetherite.datagen.providers.*;
import net.minecraft.core.registries.Registries;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import net.neoforged.neoforge.data.event.GatherDataRegistryEntriesEvent;

/**
 * @author Autovw
 */
@Internal
@EventBusSubscriber(modid = AdvancedNetherite.MOD_ID, value = Dist.CLIENT)
public class ModDataGenerator
{
    private ModDataGenerator()
    {
    }

    /**
     * A data generator which will generate json files such as item models, blockstates, recipes etc.
     *
     * @param event Event fired by Forge, which will start the data generator
     */
    @SuppressWarnings("unused")
    @SubscribeEvent
    public static void onGatherData(final GatherDataEvent.Client event)
    {
        // server
        event.addProvider((output, lookupProvider) -> new ModBlockTagsProvider(output, lookupProvider, AdvancedNetherite.MOD_ID));
        event.addProvider((output, lookupProvider) -> new ModItemTagsProvider(output, lookupProvider, AdvancedNetherite.MOD_ID));
        event.addProvider((output, lookupProvider) -> new ModEnchantmentTagsProvider(output, lookupProvider, AdvancedNetherite.MOD_ID));
        event.addProvider((output, lookupProvider) -> new ModLootModifierProvider(output, lookupProvider, AdvancedNetherite.MOD_ID));

        // client
        event.addProvider(ModEquipmentAssetProvider::new);
        event.addProvider((output) -> new ModModelProvider(output, AdvancedNetherite.MOD_ID));
    }

    @SubscribeEvent
    public static void onGatherDataRegistryEntries(final GatherDataRegistryEntriesEvent event)
    {
        event.gatherFor(AdvancedNetherite.MOD_ID)
                .add(Registries.LOOT_TABLE,  ModLootTableProvider.create())
                .add(ModRecipeProvider.create())
                .add(Registries.ADVANCEMENT, ModAdvancementProvider.create());
    }
}
