package net.westside.spellsandspirits.screen;

import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.inventory.SimpleInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.screen.slot.Slot;
import net.westside.spellsandspirits.item.GrimoireItem;
import net.westside.spellsandspirits.item.SpellBookItem;
import net.westside.spellsandspirits.util.SpellSerializer;

public class GrimoireScreenHandler extends ScreenHandler {

    private final SimpleInventory inventory;

    public GrimoireScreenHandler(int syncId, PlayerInventory playerInventory) {
        super(ModScreenHandlers.GRIMOIRE_HANDLER, syncId); // Use centralized type
        this.inventory = new SimpleInventory(1);

        // SpellBook slot
        this.addSlot(new Slot(inventory, 0, 80, 35) {
            @Override
            public boolean canInsert(ItemStack stack) {
                return stack.getItem() instanceof SpellBookItem;
            }
        });

        // Player inventory
        for (int row = 0; row < 3; ++row) {
            for (int col = 0; col < 9; ++col) {
                this.addSlot(new Slot(playerInventory, col + row * 9 + 9,
                        8 + col * 18, 84 + row * 18));
            }
        }

        // Hotbar
        for (int i = 0; i < 9; ++i) {
            this.addSlot(new Slot(playerInventory, i, 8 + i * 18, 142));
        }
    }

    @Override
    public boolean canUse(PlayerEntity player) {
        return true;
    }

    public ItemStack getSpellBook() {
        return inventory.getStack(0);
    }

    @Override
    public ItemStack quickMove(PlayerEntity player, int index) {
        ItemStack newStack = ItemStack.EMPTY;
        Slot slot = this.slots.get(index);

        if (slot != null && slot.hasStack()) {
            ItemStack originalStack = slot.getStack();
            newStack = originalStack.copy();

            if (index == 0) { // From inventory to player
                if (!this.insertItem(originalStack, 1, this.slots.size(), true)) return ItemStack.EMPTY;
            } else { // From player to inventory
                if (originalStack.getItem() instanceof SpellBookItem) {
                    if (!this.insertItem(originalStack, 0, 1, false)) return ItemStack.EMPTY;
                } else return ItemStack.EMPTY;
            }

            if (originalStack.isEmpty()) slot.setStack(ItemStack.EMPTY);
            else slot.markDirty();
        }

        return newStack;
    }

    @Override
    public void onClosed(PlayerEntity player) {
        super.onClosed(player);

        ItemStack grimoireStack = player.getMainHandStack();
        if (!(grimoireStack.getItem() instanceof GrimoireItem)) return;

        ItemStack bookStack = getSpellBook();
        if (bookStack.isEmpty()) return;

        SpellSerializer.fromBook(bookStack).ifPresent(spell -> {
            ((GrimoireItem) grimoireStack.getItem()).setSpell(grimoireStack, spell);
        });
    }
}
