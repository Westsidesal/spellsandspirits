package net.westside.spellsandspirits.spell.effect;

import net.minecraft.entity.LivingEntity;
import net.minecraft.util.Identifier;
import net.westside.spellsandspirits.Spellsandspirits;
import net.westside.spellsandspirits.spell.*;

import java.util.List;

public class FireEffect implements SpellEffect {
    @Override
    public Identifier id() {
        return Identifier.of(Spellsandspirits.MOD_ID, "fire_effect");
    }

    @Override
    public ComponentType type() {
        return ComponentType.EFFECT;
    }

    @Override
    public void apply(SpellBuilder builder) {
        builder.addEffect(this);
    }

    @Override
    public void apply(LivingEntity target, List<SpellModifier> modifiers) {
        target.setOnFireFor(5);
    }
}
