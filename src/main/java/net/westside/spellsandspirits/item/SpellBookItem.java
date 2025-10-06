package net.westside.spellsandspirits.item;

import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.NbtComponent;
import net.minecraft.text.Text;
import net.westside.spellsandspirits.spell.Spell;
import net.westside.spellsandspirits.util.SpellSerializer;

import java.util.Optional;

public class SpellBookItem extends Item {
    public SpellBookItem(Settings settings) {
        super(settings);
    }

    public void setSpell(ItemStack stack, Spell spell) {
        stack.set(DataComponentTypes.CUSTOM_DATA, NbtComponent.of(SpellSerializer.toNbt(spell)));
    }

    public Optional<Spell> getSpell(ItemStack stack) {
        NbtComponent data = stack.get(DataComponentTypes.CUSTOM_DATA);
        return data != null ? SpellSerializer.fromNbt(data.copyNbt()) : Optional.empty();
    }

    @Override
    public Text getName(ItemStack stack) {
        Optional<Spell> spell = getSpell(stack);
        if (spell.isPresent()) {
            return Text.translatable("item.spellsandspirits.spellbook.named",
                    spell.get().getDisplayName());
        }
        return super.getName(stack);
    }

}
