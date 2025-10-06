package net.westside.spellsandspirits.spell;

import net.minecraft.text.MutableText;
import net.minecraft.text.Text;

import java.util.List;

public class Spell {
    private final SpellCore core;
    private final List<SpellEffect> effects;
    private final List<SpellModifier> modifiers;

    public Spell(SpellCore core, List<SpellEffect> effects, List<SpellModifier> modifiers) {
        this.core = core;
        this.effects = effects;
        this.modifiers = modifiers;
    }

    public SpellCore getCore() { return core; }
    public List<SpellEffect> getEffects() { return effects; }
    public List<SpellModifier> getModifiers() { return modifiers; }

    /**
     * Translation-ready display name.
     * Example: "Fireball with Explosion (Quick Cast)"
     */
    public Text getDisplayName() {
        Text coreName = core != null
                ? Text.translatable("spell.core." + core.id().getPath())
                : Text.literal("Unknown Core");

        if (effects.isEmpty() && modifiers.isEmpty()) {
            return coreName;
        }

        MutableText effectsText = Text.empty();
        for (int i = 0; i < effects.size(); i++) {
            effectsText.append(Text.translatable("spell.effect." + effects.get(i).id().getPath()));
            if (i < effects.size() - 1) {
                effectsText.append(Text.literal(", "));
            }
        }

        MutableText modifiersText = Text.empty();
        for (int i = 0; i < modifiers.size(); i++) {
            modifiersText.append(Text.translatable("spell.modifier." + modifiers.get(i).id().getPath()));
            if (i < modifiers.size() - 1) {
                modifiersText.append(Text.literal(", "));
            }
        }

        if (!effects.isEmpty() && !modifiers.isEmpty()) {
            return Text.translatable("spell.name.full", coreName, effectsText, modifiersText);
        } else if (!effects.isEmpty()) {
            return Text.translatable("spell.name.with_effects", coreName, effectsText);
        } else {
            return Text.translatable("spell.name.with_modifiers", coreName, modifiersText);
        }
    }

}
