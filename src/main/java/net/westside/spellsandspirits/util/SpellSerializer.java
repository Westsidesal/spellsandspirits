package net.westside.spellsandspirits.util;

import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.NbtComponent;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NbtCompound;
import net.westside.spellsandspirits.item.SpellBookItem;
import net.westside.spellsandspirits.spell.Spell;

import java.util.Optional;

public class SpellSerializer {
    public static NbtCompound toNbt(Spell spell) {
        NbtCompound tag = new NbtCompound();
        // TODO: serialize core, effects, modifiers
        return tag;
    }

    public static Optional<Spell> fromNbt(NbtCompound tag) {
        if (tag == null) return Optional.empty();
        // TODO: deserialize into Spell
        return Optional.empty();
    }

    public static ItemStack toBook(Spell spell, Item bookItem) {
        ItemStack stack = new ItemStack(bookItem);

        // Wrap the NbtCompound in NbtComponent
        NbtComponent component = NbtComponent.of(toNbt(spell));
        stack.set(DataComponentTypes.CUSTOM_DATA, component);

        return stack;
    }

    public static Optional<Spell> fromBook(ItemStack stack) {
        if (!(stack.getItem() instanceof SpellBookItem)) return Optional.empty();

        NbtComponent nbtComponent = stack.get(DataComponentTypes.CUSTOM_DATA);
        if (nbtComponent == null) return Optional.empty();

        // Extract the raw NbtCompound back
        return fromNbt(nbtComponent.copyNbt());
    }
}
