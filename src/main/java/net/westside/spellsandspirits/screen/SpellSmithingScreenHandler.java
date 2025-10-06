package net.westside.spellsandspirits.screen;

import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.inventory.SimpleInventory;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.screen.slot.Slot;
import net.minecraft.util.Identifier;
import net.westside.spellsandspirits.screen.slot.TaggedSlot;

public class SpellSmithingScreenHandler extends ScreenHandler {

    private final SimpleInventory inventory;

    // ✅ Correct TagKey creation for Fabric 1.21+
    private static final TagKey<Item> SPELL_CORES =
            TagKey.of(RegistryKeys.ITEM, Identifier.of("spellsandspirits", "spell_cores"));
    private static final TagKey<Item> SPELL_EFFECTS =
            TagKey.of(RegistryKeys.ITEM, Identifier.of("spellsandspirits", "spell_effects"));

    public SpellSmithingScreenHandler(int syncId, PlayerInventory playerInventory) {
        super(ModScreenHandlers.SPELL_SMITHING_HANDLER, syncId);
        this.inventory = new SimpleInventory(6); // 6 custom slots

        // ---- Custom Slots ----
        this.addSlot(new Slot(inventory, 0, 29, 14));                             // Top-left (generic input)
        this.addSlot(new TaggedSlot(inventory, 1, 29, 35, SPELL_CORES));          // Middle-left — Spell Cores
        this.addSlot(new TaggedSlot(inventory, 2, 29, 56, SPELL_EFFECTS));        // Bottom-left — Spell Effects
        this.addSlot(new Slot(inventory, 3, 80, 35));                             // Center slot 1
        this.addSlot(new Slot(inventory, 4, 129, 35));                            // Center slot 2
        this.addSlot(new Slot(inventory, 5, 129, 56));                            // Output slot (optional)

        // ---- Player Inventory ----
        // Main inventory (3 rows of 9)
        for (int row = 0; row < 3; ++row) {
            for (int col = 0; col < 9; ++col) {
                this.addSlot(new Slot(playerInventory, col + row * 9 + 9,
                        8 + col * 18, 84 + row * 18));
            }
        }

        // Hotbar (bottom row)
        for (int i = 0; i < 9; ++i) {
            this.addSlot(new Slot(playerInventory, i, 8 + i * 18, 142));
        }
    }

    @Override
    public boolean canUse(PlayerEntity player) {
        return true;
    }

    @Override
    public ItemStack quickMove(PlayerEntity player, int index) {
        ItemStack newStack = ItemStack.EMPTY;
        Slot slot = this.slots.get(index);

        if (slot != null && slot.hasStack()) {
            ItemStack originalStack = slot.getStack();
            newStack = originalStack.copy();

            // Move between container and player inventory
            if (index < 6) {
                // From container → player inventory
                if (!this.insertItem(originalStack, 6, this.slots.size(), true))
                    return ItemStack.EMPTY;
            } else {
                // From player → container
                if (!this.insertItem(originalStack, 0, 6, false))
                    return ItemStack.EMPTY;
            }

            if (originalStack.isEmpty()) {
                slot.setStack(ItemStack.EMPTY);
            } else {
                slot.markDirty();
            }
        }

        return newStack;
    }
}
