package net.westside.spellsandspirits.item;

import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroup;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.minecraft.item.ItemStack;
import net.westside.spellsandspirits.Spellsandspirits;

public class ModItemGroups {

    // 🔮 Key for registry
    public static final RegistryKey<ItemGroup> SPELL_CORE_GROUP =
            RegistryKey.of(RegistryKeys.ITEM_GROUP, Identifier.of(Spellsandspirits.MOD_ID, "spell_cores"));

    // ✅ Register the actual group
    public static void registerAllGroups() {
        Registry.register(
                Registries.ITEM_GROUP,
                SPELL_CORE_GROUP,
                FabricItemGroup.builder()
                        .icon(() -> new ItemStack(ModItems.THUNDERBIRD_FEATHER)) // the icon shown in Creative tab
                        .displayName(Text.translatable("itemGroup.spellsandspirits.spell_cores"))
                        .build()
        );

        Spellsandspirits.LOGGER.info("✅ Registered item group: Spell Cores");
    }

    // ✅ Safe helper for adding items to the group
    public static void addToSpellCoreGroup(Item item) {
        ItemGroupEvents.modifyEntriesEvent(SPELL_CORE_GROUP).register(entries -> entries.add(item));
    }
}
