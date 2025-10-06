package net.westside.spellsandspirits;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;
import net.minecraft.registry.Registry;
import net.minecraft.registry.Registries;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.resource.featuretoggle.FeatureFlags;
import net.minecraft.screen.ScreenHandlerType;
import net.minecraft.util.Identifier;

import net.westside.spellsandspirits.block.ModBlocks;
import net.westside.spellsandspirits.command.CheckTagCommand;
import net.westside.spellsandspirits.command.OpenSmithingCommand;
import net.westside.spellsandspirits.item.ModItemGroups;
import net.westside.spellsandspirits.item.ModItems;
import net.westside.spellsandspirits.screen.GrimoireScreenHandler;
import net.westside.spellsandspirits.screen.ModScreenHandlers;
import net.westside.spellsandspirits.screen.SpellSmithingScreenHandler;
import net.westside.spellsandspirits.spell.SpellComponentRegistry;
import net.westside.spellsandspirits.spell.core.ProjectileCore;
import net.westside.spellsandspirits.spell.effect.FireEffect;
import net.westside.spellsandspirits.spell.modifier.PotencyModifier;

import net.westside.spellsandspirits.util.ModTags;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Spellsandspirits implements ModInitializer {
    public static final String MOD_ID = "spellsandspirits";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    public static ScreenHandlerType<SpellSmithingScreenHandler> SPELL_SMITHING_HANDLER;
    public static ScreenHandlerType<GrimoireScreenHandler> GRIMOIRE_HANDLER;

    @Override
    public void onInitialize() {
        ModBlocks.registerAllBlocks();
        ModItemGroups.registerAllGroups();
        ModItems.registerAllItems(); // This triggers the static initializers
        ModScreenHandlers.registerAllScreenHandlers(); // registers both
        OpenSmithingCommand.register();
        CheckTagCommand.register();

        SpellComponentRegistry.registerCore(new ProjectileCore());
        SpellComponentRegistry.registerEffect(new FireEffect());
        SpellComponentRegistry.registerModifier(new PotencyModifier(1));

        ServerLifecycleEvents.SERVER_STARTED.register(server -> {
            var registry = server.getRegistryManager().getOrThrow(RegistryKeys.ITEM);
            registry.getOptional(ModTags.Items.SPELL_CORES).ifPresentOrElse(entries -> {
                LOGGER.info("✅ Loaded {} items in tag spellsandspirits:spell_cores", entries.size());
            }, () -> {
                LOGGER.warn("⚠️ Tag not found: spellsandspirits:spell_cores");
            });
        });



        LOGGER.info("Spells & Spirits initialized!");
    }


    public static Identifier id(String path) {
        return Identifier.of(MOD_ID, path);
    }
}
