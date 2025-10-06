package net.westside.spellsandspirits.screen;

import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.resource.featuretoggle.FeatureFlags;
import net.minecraft.screen.ScreenHandlerType;
import net.minecraft.util.Identifier;
import net.westside.spellsandspirits.Spellsandspirits;

public class ModScreenHandlers {

    // === ScreenHandlerType declarations ===
    public static ScreenHandlerType<SpellSmithingScreenHandler> SPELL_SMITHING_HANDLER;
    public static ScreenHandlerType<GrimoireScreenHandler> GRIMOIRE_HANDLER;

    // === Registration ===
    public static void registerAllScreenHandlers() {
        Spellsandspirits.LOGGER.info("Registering screen handlers for " + Spellsandspirits.MOD_ID);

        SPELL_SMITHING_HANDLER = Registry.register(
                Registries.SCREEN_HANDLER,
                Identifier.of(Spellsandspirits.MOD_ID, "spell_smithing"),
                new ScreenHandlerType<>(SpellSmithingScreenHandler::new, FeatureFlags.VANILLA_FEATURES)
        );

        GRIMOIRE_HANDLER = Registry.register(
                Registries.SCREEN_HANDLER,
                Identifier.of(Spellsandspirits.MOD_ID, "grimoire"),
                new ScreenHandlerType<>(GrimoireScreenHandler::new, FeatureFlags.VANILLA_FEATURES)
        );
    }
}
