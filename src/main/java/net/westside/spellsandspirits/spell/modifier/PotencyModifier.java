package net.westside.spellsandspirits.spell.modifier;

import net.minecraft.util.Identifier;
import net.westside.spellsandspirits.Spellsandspirits;
import net.westside.spellsandspirits.spell.*;

public class PotencyModifier implements SpellModifier {
    private final int level;

    public PotencyModifier(int level) {
        this.level = level;
    }

    @Override
    public Identifier id() {
        return Identifier.of(Spellsandspirits.MOD_ID, "potency_modifier");
    }

    @Override
    public ComponentType type() {
        return ComponentType.MODIFIER;
    }

    @Override
    public void apply(SpellBuilder builder) {
        builder.addModifier(this);
    }

    public float scaleDamage(float base) {
        return base * (1.0F + (0.5F * level));
    }
}
