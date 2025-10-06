package net.westside.spellsandspirits.spell;

import java.util.ArrayList;
import java.util.List;

public class SpellBuilder {
    private SpellCore core;
    private final List<SpellEffect> effects = new ArrayList<>();
    private final List<SpellModifier> modifiers = new ArrayList<>();

    public SpellBuilder setCore(SpellCore core) {
        this.core = core;
        return this;
    }

    public SpellBuilder addEffect(SpellEffect effect) {
        effects.add(effect);
        return this;
    }

    public SpellBuilder addModifier(SpellModifier modifier) {
        modifiers.add(modifier);
        return this;
    }

    public Spell build() {
        return new Spell(core, effects, modifiers);
    }
}
