package net.westside.spellsandspirits.entity;

import net.fabricmc.fabric.api.object.builder.v1.entity.FabricEntityTypeBuilder;
import net.minecraft.entity.EntityDimensions;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnGroup;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;
import net.westside.spellsandspirits.Spellsandspirits;
import net.westside.spellsandspirits.entity.projectile.LightningProjectileEntity;
import net.westside.spellsandspirits.entity.projectile.FireboltProjectileEntity;

@SuppressWarnings("unchecked")
public class ModEntities {

    // ⚡ Lightning projectile key + type
    public static final RegistryKey<EntityType<LightningProjectileEntity>> LIGHTNING_PROJECTILE_KEY =
            (RegistryKey<EntityType<LightningProjectileEntity>>) (RegistryKey<?>) RegistryKey.of(
                    RegistryKeys.ENTITY_TYPE,
                    Identifier.of(Spellsandspirits.MOD_ID, "lightning_projectile")
            );

    public static final EntityType<LightningProjectileEntity> LIGHTNING_PROJECTILE =
            Registry.register(
                    Registries.ENTITY_TYPE,
                    LIGHTNING_PROJECTILE_KEY.getValue(),
                    FabricEntityTypeBuilder
                            .<LightningProjectileEntity>create(SpawnGroup.MISC, LightningProjectileEntity::new)
                            .dimensions(EntityDimensions.fixed(0.5f, 0.5f))
                            .trackRangeBlocks(64)
                            .trackedUpdateRate(10)
                            .build((RegistryKey<EntityType<?>>) (RegistryKey<?>) LIGHTNING_PROJECTILE_KEY)
            );


    // 🔥 Firebolt projectile key + type
    public static final RegistryKey<EntityType<FireboltProjectileEntity>> FIREBOLT_PROJECTILE_KEY =
            (RegistryKey<EntityType<FireboltProjectileEntity>>) (RegistryKey<?>) RegistryKey.of(
                    RegistryKeys.ENTITY_TYPE,
                    Identifier.of(Spellsandspirits.MOD_ID, "firebolt_projectile")
            );

    public static final EntityType<FireboltProjectileEntity> FIREBOLT_PROJECTILE =
            Registry.register(
                    Registries.ENTITY_TYPE,
                    FIREBOLT_PROJECTILE_KEY.getValue(),
                    FabricEntityTypeBuilder
                            .<FireboltProjectileEntity>create(SpawnGroup.MISC, FireboltProjectileEntity::new)
                            .dimensions(EntityDimensions.fixed(0.5f, 0.5f))
                            .trackRangeBlocks(64)
                            .trackedUpdateRate(10)
                            .build((RegistryKey<EntityType<?>>) (RegistryKey<?>) FIREBOLT_PROJECTILE_KEY)
            );

    // Logging registration
    public static void registerModEntities() {
        Spellsandspirits.LOGGER.info("Registering entities for " + Spellsandspirits.MOD_ID);
    }
}
