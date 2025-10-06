package net.westside.spellsandspirits;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.minecraft.client.gui.screen.ingame.HandledScreens;
import net.westside.spellsandspirits.client.render.FireboltProjectileRenderer;
import net.westside.spellsandspirits.client.render.LightningProjectileRenderer;
import net.westside.spellsandspirits.entity.ModEntities;
import net.westside.spellsandspirits.screen.*;

public class SpellsAndSpiritsClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        // ✅ Register entity renderers
        EntityRendererRegistry.register(ModEntities.LIGHTNING_PROJECTILE, LightningProjectileRenderer::new);
        EntityRendererRegistry.register(ModEntities.FIREBOLT_PROJECTILE, FireboltProjectileRenderer::new);

        // ✅ Register handled screens
        HandledScreens.register(ModScreenHandlers.SPELL_SMITHING_HANDLER, SpellSmithingScreen::new);
        HandledScreens.register(ModScreenHandlers.GRIMOIRE_HANDLER, GrimoireScreen::new);
    }
}
