package net.westside.spellsandspirits.client.model;

import net.minecraft.util.Identifier;
import net.westside.spellsandspirits.Spellsandspirits;
import software.bernie.geckolib.model.GeoModel;
import net.westside.spellsandspirits.entity.projectile.LightningProjectileEntity;
import software.bernie.geckolib.renderer.base.GeoRenderState;

public class LightningProjectileModel extends GeoModel<LightningProjectileEntity> {
    private static final Identifier MODEL = Identifier.of(Spellsandspirits.MOD_ID, "geo/lightning_projectile.geo.json");
    private static final Identifier TEXTURE = Identifier.of(Spellsandspirits.MOD_ID, "textures/entity/lightning_projectile.png");
    private static final Identifier ANIMATION = Identifier.of(Spellsandspirits.MOD_ID, "animations/lightning_projectile.animation.json");

    @Override
    public Identifier getModelResource(software.bernie.geckolib.renderer.base.GeoRenderState renderState) {
        return MODEL;
    }

    @Override
    public Identifier getTextureResource(GeoRenderState renderState) {
        return TEXTURE;
    }

    @Override
    public Identifier getAnimationResource(LightningProjectileEntity animatable) {
        return ANIMATION;
    }
}
