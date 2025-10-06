package net.westside.spellsandspirits.spell;

import net.minecraft.entity.LivingEntity;
import java.util.List;

public interface SpellEffect extends SpellComponent {
    void apply(LivingEntity target, List<SpellModifier> modifiers);
}
