package net.westside.spellsandspirits.command;

import com.mojang.brigadier.Command;
import com.mojang.brigadier.context.CommandContext;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.minecraft.server.command.CommandManager;
import net.minecraft.server.command.ServerCommandSource;
import net.minecraft.text.Text;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.screen.SimpleNamedScreenHandlerFactory;
import net.westside.spellsandspirits.screen.SpellSmithingScreenHandler;

public class OpenSmithingCommand {
    public static void register() {
        CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) -> {
            dispatcher.register(CommandManager.literal("opensmithing")
                    .executes(OpenSmithingCommand::run));
        });
    }

    private static int run(CommandContext<ServerCommandSource> context) {
        ServerPlayerEntity player = context.getSource().getPlayer();
        if (player == null) return 0;

        player.openHandledScreen(new SimpleNamedScreenHandlerFactory(
                (syncId, inv, p) -> new SpellSmithingScreenHandler(syncId, inv),
                Text.literal("Spell Smithing (Command)")
        ));

        player.sendMessage(Text.literal("🔮 Opened Spell Smithing GUI!"), false);
        return Command.SINGLE_SUCCESS;
    }
}
