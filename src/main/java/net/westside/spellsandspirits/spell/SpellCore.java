package net.westside.spellsandspirits.spell;

import net.minecraft.server.world.ServerWorld;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.Item;
import java.util.List;

public interface SpellCore extends SpellComponent {
    void cast(ServerWorld world, LivingEntity caster,
              List<SpellEffect> effects, List<SpellModifier> modifiers);

    default Item getLinkedItem() {
        return null; // Optional by default
    }
}
