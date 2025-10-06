package net.westside.spellsandspirits.item;

import net.minecraft.item.Item;
import net.westside.spellsandspirits.spell.SpellCore;

public class CoreLinkedItem extends Item {
    private final SpellCore core;

    public CoreLinkedItem(Settings settings, SpellCore core) {
        super(settings);
        this.core = core;
    }

    public SpellCore getCore() {
        return core;
    }
}
