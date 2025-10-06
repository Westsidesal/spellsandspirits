package net.westside.spellsandspirits.item;

import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.text.Text;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.world.World;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.NbtComponent;
import net.minecraft.screen.SimpleNamedScreenHandlerFactory;
import net.westside.spellsandspirits.spell.Spell;
import net.westside.spellsandspirits.spell.SpellCore;
import net.westside.spellsandspirits.screen.GrimoireScreenHandler;
import net.westside.spellsandspirits.util.SpellSerializer;

import java.util.Optional;

public class GrimoireItem extends Item {
    public GrimoireItem(Settings settings) {
        super(settings);
    }

    public void setSpell(ItemStack stack, Spell spell) {
        stack.set(DataComponentTypes.CUSTOM_DATA, NbtComponent.of(SpellSerializer.toNbt(spell)));
    }

    public Optional<Spell> getSpell(ItemStack stack) {
        NbtComponent component = stack.get(DataComponentTypes.CUSTOM_DATA);
        if (component == null) return Optional.empty();
        return SpellSerializer.fromNbt(component.copyNbt());
    }

    @Override
    public ActionResult use(World world, PlayerEntity user, Hand hand) {
        ItemStack stack = user.getStackInHand(hand);

        // Sneak → Open GUI
        if (user.isSneaking()) {
            if (!world.isClient) {
                user.openHandledScreen(new SimpleNamedScreenHandlerFactory(
                        (syncId, inv, p) -> new GrimoireScreenHandler(syncId, inv),
                        Text.literal("Grimoire")
                ));
            }
            return ActionResult.SUCCESS;
        }

        // Regular right-click → cast spell
        if (!world.isClient) {
            Optional<Spell> spellOpt = getSpell(stack);
            if (spellOpt.isEmpty()) {
                user.sendMessage(Text.literal("No spell stored in this grimoire!"), true);
                return ActionResult.FAIL;
            }

            Spell spell = spellOpt.get();
            SpellCore core = spell.getCore();

            // ✅ Only cast if we are on a ServerWorld
            if (world instanceof net.minecraft.server.world.ServerWorld serverWorld) {
                core.cast(serverWorld, user, spell.getEffects(), spell.getModifiers());
                user.sendMessage(Text.literal("You cast ").append(spell.getDisplayName()), true);
            }
        }

        return ActionResult.SUCCESS;
    }
}
