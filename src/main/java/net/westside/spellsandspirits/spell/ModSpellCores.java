package net.westside.spellsandspirits.spell;

import net.minecraft.item.Item;
import net.westside.spellsandspirits.item.ModItemGroups;
import net.westside.spellsandspirits.item.ModItems;
import net.westside.spellsandspirits.spell.core.ThunderboltCore;

public class ModSpellCores {
    public static final SpellCore THUNDERBOLT_CORE = register(
            new ThunderboltCore(),
            ModItems.THUNDERBIRD_FEATHER
    );

    private static <T extends SpellCore> T register(T core, Item linkedItem) {
        ModItemGroups.addToSpellCoreGroup(linkedItem);
        return core;
    }
}

