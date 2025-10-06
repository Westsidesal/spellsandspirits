package net.westside.spellsandspirits.block;

import net.minecraft.block.AbstractBlock;
import net.minecraft.block.Block;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;
import net.westside.spellsandspirits.Spellsandspirits;

public class ModBlocks {
    public static Block SPELL_SMITHING_BLOCK;
    public static Block ANOTHER_BLOCK;

    private static RegistryKey<Block> keyOf(Identifier id) {
        return RegistryKey.of(RegistryKeys.BLOCK, id);
    }

    private static Block register(RegistryKey<Block> key, AbstractBlock.Settings settings) {
        Block block = new SpellSmithingBlock(settings.registryKey(key));
        return Registry.register(Registries.BLOCK, key, block);
    }

    public static void registerAllBlocks() {
        Identifier spellSmithingId = Identifier.of(Spellsandspirits.MOD_ID, "spell_smithing_block");
        SPELL_SMITHING_BLOCK = register(
                keyOf(spellSmithingId),
                AbstractBlock.Settings.create()
                        .strength(4.0f)
                        .requiresTool()
        );

        Identifier anotherBlockId = Identifier.of(Spellsandspirits.MOD_ID, "another_block");
        ANOTHER_BLOCK = register(
                keyOf(anotherBlockId),
                AbstractBlock.Settings.create()
                        .strength(2.0f)
                        .requiresTool()
        );

        Spellsandspirits.LOGGER.info("✅ All ModBlocks registered!");
    }
}
