package net.westside.spellsandspirits.item;

import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;
import net.westside.spellsandspirits.Spellsandspirits;
import net.westside.spellsandspirits.block.ModBlocks;
import net.westside.spellsandspirits.spell.core.ThunderboltCore;

import static net.westside.spellsandspirits.item.ModItemGroups.SPELL_CORE_GROUP;

public class ModItems {

    public static final Item THUNDERBIRD_FEATHER;
    public static final Item GRIMOIRE;
    public static final Item SPELL_SMITHING_BLOCK_ITEM;

    private static RegistryKey<Item> keyOf(Identifier id) {
        return RegistryKey.of(RegistryKeys.ITEM, id);
    }

    static {
        // Thunderbird feather (acts as ThunderboltCore)
        Identifier featherId = Identifier.of(Spellsandspirits.MOD_ID, "thunderbird_feather");
        RegistryKey<Item> featherKey = keyOf(featherId);
        Item.Settings featherSettings = new Item.Settings().registryKey(featherKey);

        THUNDERBIRD_FEATHER = Registry.register(
                Registries.ITEM,
                featherId,
                new CoreLinkedItem(featherSettings, new ThunderboltCore())
        );

        // Grimoire
        Identifier grimoireId = Identifier.of(Spellsandspirits.MOD_ID, "grimoire");
        RegistryKey<Item> grimoireKey = keyOf(grimoireId);
        Item.Settings grimoireSettings = new Item.Settings().registryKey(grimoireKey);
        GRIMOIRE = Registry.register(
                Registries.ITEM,
                grimoireId,
                new GrimoireItem(grimoireSettings)
        );

        // BlockItem: ensure ModBlocks.registerAllBlocks() is called first
        Identifier blockItemId = Identifier.of(Spellsandspirits.MOD_ID, "spell_smithing_block");
        RegistryKey<Item> blockItemKey = keyOf(blockItemId);
        Item.Settings blockItemSettings = new Item.Settings().registryKey(blockItemKey);
        SPELL_SMITHING_BLOCK_ITEM = Registry.register(
                Registries.ITEM,
                blockItemId,
                new BlockItem(ModBlocks.SPELL_SMITHING_BLOCK, blockItemSettings)
        );

        // ✅ Add to custom Spell Core creative tab
        addToSpellCoreGroup(THUNDERBIRD_FEATHER);
        addToSpellCoreGroup(GRIMOIRE);
        addToSpellCoreGroup(SPELL_SMITHING_BLOCK_ITEM);

        Spellsandspirits.LOGGER.info("✅ Registered all Mod Items for " + Spellsandspirits.MOD_ID);
    }

    // ✅ Fixed version — properly adds items to the group
    public static void addToSpellCoreGroup(Item item) {
        ItemGroupEvents.modifyEntriesEvent(SPELL_CORE_GROUP).register(entries -> entries.add(item));
    }

    public static void registerAllItems() {
        // trigger static initializer
    }
}
