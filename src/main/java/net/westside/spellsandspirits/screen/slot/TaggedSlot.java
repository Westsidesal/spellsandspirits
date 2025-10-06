package net.westside.spellsandspirits.screen.slot;

import net.minecraft.inventory.Inventory;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.item.Item;
import net.minecraft.screen.slot.Slot;

public class TaggedSlot extends Slot {
    private final TagKey<Item> allowedTag;

    public TaggedSlot(Inventory inventory, int index, int x, int y, TagKey<Item> allowedTag) {
        super(inventory, index, x, y);
        this.allowedTag = allowedTag;
    }

    @Override
    public boolean canInsert(ItemStack stack) {
        return stack.isIn(allowedTag);
    }
}
