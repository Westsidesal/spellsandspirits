package net.westside.spellsandspirits.client.render;

import net.minecraft.client.render.entity.EntityRendererFactory;
import net.westside.spellsandspirits.client.model.LightningProjectileModel;
import net.westside.spellsandspirits.client.render.state.LightningProjectileRenderState;
import net.westside.spellsandspirits.entity.projectile.LightningProjectileEntity;
import software.bernie.geckolib.renderer.GeoEntityRenderer;

public class LightningProjectileRenderer
        extends GeoEntityRenderer<LightningProjectileEntity, LightningProjectileRenderState> {

    public LightningProjectileRenderer(EntityRendererFactory.Context renderManager) {
        super(renderManager, new LightningProjectileModel());
        this.shadowRadius = 0.2F; // Small shadow for projectile
    }

    // ✅ This creates your custom RenderState each frame
    @Override
    public LightningProjectileRenderState createRenderState() {
        return new LightningProjectileRenderState();
    }

    // ✅ Optional — only include if you need to pass animation/render data
    // ⚠ Do NOT annotate with @Override unless GeckoLib’s mappings define it that way.
    protected void addRenderData(LightningProjectileEntity entity,
                                 LightningProjectileRenderState state,
                                 float partialTick) {
        // Example: passing custom render data
        // state.addGeckolibData(MyCustomDataTicket, someValue);
    }
}
