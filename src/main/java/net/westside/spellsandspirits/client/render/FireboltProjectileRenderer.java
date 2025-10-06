package net.westside.spellsandspirits.client.render;

import net.minecraft.client.render.entity.EntityRendererFactory;
import net.westside.spellsandspirits.client.model.FireboltProjectileModel;
import net.westside.spellsandspirits.client.render.state.FireboltProjectileRenderState;
import net.westside.spellsandspirits.entity.projectile.FireboltProjectileEntity;
import software.bernie.geckolib.renderer.GeoEntityRenderer;

public class FireboltProjectileRenderer
        extends GeoEntityRenderer<FireboltProjectileEntity, FireboltProjectileRenderState> {

    public FireboltProjectileRenderer(EntityRendererFactory.Context renderManager) {
        super(renderManager, new FireboltProjectileModel());
        this.shadowRadius = 0.2F; // Small shadow for projectile
    }

    // ✅ This creates your custom RenderState each frame
    @Override
    public FireboltProjectileRenderState createRenderState() {
        return new FireboltProjectileRenderState();
    }

    // ✅ Optional — only include if you need to pass animation/render data
    // ⚠ Do NOT annotate with @Override unless GeckoLib’s mappings define it that way.
    protected void addRenderData(FireboltProjectileEntity entity,
                                 FireboltProjectileRenderState state,
                                 float partialTick) {
        // Example: passing custom render data
        // state.addGeckolibData(MyCustomDataTicket, someValue);
    }
}
