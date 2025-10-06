package net.westside.spellsandspirits.spell.core;

import net.minecraft.entity.LivingEntity;
import net.minecraft.item.Item;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.Identifier;
import net.westside.spellsandspirits.Spellsandspirits;
import net.westside.spellsandspirits.entity.ModEntities;
import net.westside.spellsandspirits.entity.projectile.LightningProjectileEntity;
import net.westside.spellsandspirits.item.ModItems;
import net.westside.spellsandspirits.spell.SpellEffect;
import net.westside.spellsandspirits.spell.SpellModifier;


import java.util.List;

public class ThunderboltCore extends ProjectileCore {

    @Override
    public Identifier id() {
        return Identifier.of(Spellsandspirits.MOD_ID, "thunderbolt_core");
    }

    @Override
    public void cast(ServerWorld world, LivingEntity caster, List<SpellEffect> effects, List<SpellModifier> modifiers) {
        LightningProjectileEntity projectile = new LightningProjectileEntity(
                ModEntities.LIGHTNING_PROJECTILE, world, caster
        );

        projectile.setPos(caster.getX(), caster.getEyeY() - 0.1, caster.getZ());
        projectile.setVelocity(caster, caster.getPitch(), caster.getYaw(), 0.0F, 2.5F, 0.1F);
        world.spawnEntity(projectile);
    }


    @Override
    public Item getLinkedItem() {
        return ModItems.THUNDERBIRD_FEATHER;
    }
    @Override
    public String toString() {
        return "ThunderboltCore";
    }


}
