package net.westside.spellsandspirits.client.model;

import net.minecraft.util.Identifier;
import net.westside.spellsandspirits.Spellsandspirits;
import net.westside.spellsandspirits.entity.projectile.FireboltProjectileEntity;
import software.bernie.geckolib.model.DefaultedEntityGeoModel;

public class FireboltProjectileModel extends DefaultedEntityGeoModel<FireboltProjectileEntity> {

    public FireboltProjectileModel() {
        super(Identifier.of(Spellsandspirits.MOD_ID, "firebolt_projectile"));
    }
}
