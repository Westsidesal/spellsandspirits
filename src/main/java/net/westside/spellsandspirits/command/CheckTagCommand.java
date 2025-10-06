package net.westside.spellsandspirits.command;

import com.mojang.brigadier.arguments.ArgumentType;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.minecraft.command.argument.IdentifierArgumentType;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.server.command.CommandManager;
import net.minecraft.server.command.ServerCommandSource;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

public class CheckTagCommand {
    public static void register() {
        CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) -> {
            dispatcher.register(CommandManager.literal("checktag")
                    .requires(source -> source.hasPermissionLevel(0))
                    .then(CommandManager.argument("tag", IdentifierArgumentType.identifier())
                            .executes(ctx -> {
                                ServerCommandSource source = ctx.getSource();
                                Identifier tagId = IdentifierArgumentType.getIdentifier(ctx, "tag");

                                TagKey<Item> tagKey = TagKey.of(RegistryKeys.ITEM, tagId);
                                var player = source.getPlayer();

                                if (player == null) {
                                    source.sendError(Text.literal("❌ Player-only command."));
                                    return 0;
                                }

                                var stack = player.getMainHandStack();
                                if (stack.isEmpty()) {
                                    source.sendMessage(Text.literal("⚠️ You are not holding an item."));
                                    return 0;
                                }

                                Item item = stack.getItem();
                                boolean inTag = Registries.ITEM.getEntry(item).isIn(tagKey);

                                String result = item.toString() + " is in " + tagId + " = " + inTag;
                                source.sendMessage(Text.literal("✅ " + result));
                                return 1;
                            })
                    )
            );
        });
    }
}
