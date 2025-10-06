package net.westside.spellsandspirits.screen;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.ingame.HandledScreens;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

public class GrimoireScreen extends HandledScreen<GrimoireScreenHandler> {
    private static final Identifier TEXTURE =
            Identifier.of("spellsandspirits", "textures/gui/grimoire.png");

    public GrimoireScreen(GrimoireScreenHandler handler, PlayerInventory inventory, Text title) {
        super(handler, inventory, title);
        this.backgroundWidth = 176;
        this.backgroundHeight = 166;
    }

        @Override
        protected void drawBackground(DrawContext context, float delta, int mouseX, int mouseY) {
            // pass the RenderPipeline as first arg (new in 1.21.x)
            context.drawTexture(
                    RenderPipelines.GUI_TEXTURED_PREMULTIPLIED_ALPHA, // <-- pipeline
                    TEXTURE,                                         // sprite identifier
                    this.x, this.y,                                  // screen position
                    0f, 0f,                                          // u, v (as floats)
                    this.backgroundWidth, this.backgroundHeight,    // draw size
                    256, 256                                        // texture sheet size
            );
        }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        this.renderBackground(context, mouseX, mouseY, delta);
        super.render(context, mouseX, mouseY, delta);
        this.drawMouseoverTooltip(context, mouseX, mouseY);
    }

    public static void registerClient() {
        HandledScreens.register(ModScreenHandlers.GRIMOIRE_HANDLER, GrimoireScreen::new);
    }
}
