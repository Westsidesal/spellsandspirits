package net.westside.spellsandspirits.spell.core;

import net.minecraft.entity.LivingEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.Identifier;
import net.westside.spellsandspirits.Spellsandspirits;
import net.westside.spellsandspirits.spell.*;

import java.util.List;

public class ProjectileCore implements SpellCore {
    @Override
    public Identifier id() {
        return Identifier.of(Spellsandspirits.MOD_ID, "projectile_core");
    }

    @Override
    public ComponentType type() {
        return ComponentType.CORE;
    }

    @Override
    public void apply(SpellBuilder builder) {
        builder.setCore(this);
    }

    @Override
    public void cast(ServerWorld world, LivingEntity caster,
                     List<SpellEffect> effects, List<SpellModifier> modifiers) {
        // TODO: create custom SpellProjectileEntity
        for (SpellEffect effect : effects) {
            effect.apply(caster, modifiers); // placeholder: self-hit for now
        }
    }
}
