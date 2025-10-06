package net.westside.spellsandspirits.spell;

import net.minecraft.item.Item;
import net.minecraft.util.Identifier;
import net.westside.spellsandspirits.Spellsandspirits;

import java.util.Collection;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Central registry for spell components (cores / effects / modifiers).
 * Also supports mapping Items -> SpellComponent for spell-crafting UI or
 * item-based registration.
 */
public final class SpellComponentRegistry {
    private static final Map<Identifier, SpellCore> CORES = new ConcurrentHashMap<>();
    private static final Map<Identifier, SpellEffect> EFFECTS = new ConcurrentHashMap<>();
    private static final Map<Identifier, SpellModifier> MODIFIERS = new ConcurrentHashMap<>();
    private static final Map<Item, SpellComponent> ITEM_COMPONENTS = new ConcurrentHashMap<>();

    private SpellComponentRegistry() {}

    /* -------------------------
       Registration (by instance)
       ------------------------- */

    public static void registerCore(SpellCore core) {
        Identifier id = core.id();
        if (CORES.put(id, core) != null) {
            Spellsandspirits.LOGGER.warn("Overriding core component: {}", id);
        } else {
            Spellsandspirits.LOGGER.info("Registered core component: {}", id);
        }
    }

    public static void registerEffect(SpellEffect effect) {
        Identifier id = effect.id();
        if (EFFECTS.put(id, effect) != null) {
            Spellsandspirits.LOGGER.warn("Overriding effect component: {}", id);
        } else {
            Spellsandspirits.LOGGER.info("Registered effect component: {}", id);
        }
    }

    public static void registerModifier(SpellModifier modifier) {
        Identifier id = modifier.id();
        if (MODIFIERS.put(id, modifier) != null) {
            Spellsandspirits.LOGGER.warn("Overriding modifier component: {}", id);
        } else {
            Spellsandspirits.LOGGER.info("Registered modifier component: {}", id);
        }
    }

    /* -------------------------
       Lookups (by Identifier)
       ------------------------- */

    public static Optional<SpellCore> getCore(Identifier id) {
        return Optional.ofNullable(CORES.get(id));
    }

    public static Optional<SpellEffect> getEffect(Identifier id) {
        return Optional.ofNullable(EFFECTS.get(id));
    }

    public static Optional<SpellModifier> getModifier(Identifier id) {
        return Optional.ofNullable(MODIFIERS.get(id));
    }

    /* Convenience overloads for a path under your mod namespace */
    public static Optional<SpellCore> getCore(String path) {
        return getCore(Identifier.of(Spellsandspirits.MOD_ID, path));
    }

    public static Optional<SpellEffect> getEffect(String path) {
        return getEffect(Identifier.of(Spellsandspirits.MOD_ID, path));
    }

    public static Optional<SpellModifier> getModifier(String path) {
        return getModifier(Identifier.of(Spellsandspirits.MOD_ID, path));
    }

    /* -------------------------
       Item -> Component mapping
       ------------------------- */

    /**
     * Map an Item to a SpellComponent. Useful for spell-crafting UIs where
     * placing an item in a slot means "this component".
     */
    public static void registerItemComponent(Item item, SpellComponent component) {
        ITEM_COMPONENTS.put(item, component);
        Spellsandspirits.LOGGER.info("Mapped item {} -> component {}", item, component.id());
    }

    public static Optional<SpellComponent> getComponentForItem(Item item) {
        return Optional.ofNullable(ITEM_COMPONENTS.get(item));
    }

    /* -------------------------
       Bulk accessors
       ------------------------- */

    public static Collection<SpellCore> getAllCores() {
        return CORES.values();
    }

    public static Collection<SpellEffect> getAllEffects() {
        return EFFECTS.values();
    }

    public static Collection<SpellModifier> getAllModifiers() {
        return MODIFIERS.values();
    }

    public static Collection<SpellComponent> getAllItemMappedComponents() {
        return ITEM_COMPONENTS.values();
    }

    /* -------------------------
       Utility
       ------------------------- */

    public static void clearAll() {
        CORES.clear();
        EFFECTS.clear();
        MODIFIERS.clear();
        ITEM_COMPONENTS.clear();
        Spellsandspirits.LOGGER.info("Cleared SpellComponentRegistry.");
    }
}
