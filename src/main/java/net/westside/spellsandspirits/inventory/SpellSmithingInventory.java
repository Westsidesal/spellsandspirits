package net.westside.spellsandspirits.inventory;

import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.inventory.Inventory;
import net.minecraft.item.ItemStack;

public class SpellSmithingInventory implements Inventory {
    private final ItemStack[] items = new ItemStack[3];

    public SpellSmithingInventory() {
        for (int i = 0; i < items.length; i++) {
            items[i] = ItemStack.EMPTY;
        }
    }

    @Override
    public int size() {
        return items.length;
    }

    @Override
    public boolean isEmpty() {
        for (ItemStack stack : items) {
            if (!stack.isEmpty()) return false;
        }
        return true;
    }

    @Override
    public ItemStack getStack(int slot) {
        return items[slot];
    }

    @Override
    public ItemStack removeStack(int slot) {
        ItemStack stack = items[slot];
        items[slot] = ItemStack.EMPTY;
        return stack;
    }

    @Override
    public ItemStack removeStack(int slot, int amount) {
        ItemStack stack = items[slot];
        if (stack.isEmpty()) return ItemStack.EMPTY;

        if (stack.getCount() <= amount) {
            items[slot] = ItemStack.EMPTY;
            return stack;
        } else {
            ItemStack splitStack = stack.split(amount);
            if (stack.getCount() == 0) items[slot] = ItemStack.EMPTY;
            return splitStack;
        }
    }

    @Override
    public void setStack(int slot, ItemStack stack) {
        items[slot] = stack;
    }

    @Override
    public void markDirty() {}

    @Override
    public boolean canPlayerUse(PlayerEntity player) {
        return true;
    }

    @Override
    public void clear() {
        for (int i = 0; i < items.length; i++) {
            items[i] = ItemStack.EMPTY;
        }
    }
}
