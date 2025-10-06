package net.westside.spellsandspirits.spell;

import net.minecraft.util.Identifier;

public interface SpellComponent {
    Identifier id();
    ComponentType type();
    void apply(SpellBuilder builder);
}
