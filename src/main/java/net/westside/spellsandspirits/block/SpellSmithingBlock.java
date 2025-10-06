package net.westside.spellsandspirits.block;

import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.screen.NamedScreenHandlerFactory;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.state.StateManager;
import net.minecraft.text.Text;
import net.minecraft.util.ActionResult;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.westside.spellsandspirits.screen.SpellSmithingScreenHandler;
import org.jetbrains.annotations.Nullable;

public class SpellSmithingBlock extends Block {

    public SpellSmithingBlock(Settings settings) {
        super(settings);
    }

    // ✅ Updated for 1.21.8 — no Hand parameter, now protected
    @Override
    protected ActionResult onUse(BlockState state, World world, BlockPos pos, PlayerEntity player, BlockHitResult hitResult) {
        if (!world.isClient) {
            NamedScreenHandlerFactory factory = new NamedScreenHandlerFactory() {
                @Override
                public @Nullable ScreenHandler createMenu(int syncId, net.minecraft.entity.player.PlayerInventory inv, PlayerEntity playerEntity) {
                    return new SpellSmithingScreenHandler(syncId, inv);
                }

                @Override
                public Text getDisplayName() {
                    return Text.literal("Spell Smithing");
                }
            };

            player.openHandledScreen(factory);
        }

        return ActionResult.SUCCESS;
    }

    @Override
    protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
        super.appendProperties(builder);
    }
}
