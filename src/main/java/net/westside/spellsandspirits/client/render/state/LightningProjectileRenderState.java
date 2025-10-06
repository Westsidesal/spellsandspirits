package net.westside.spellsandspirits.client.render.state;

import net.minecraft.client.render.entity.state.EntityRenderState;
import software.bernie.geckolib.constant.dataticket.DataTicket;
import software.bernie.geckolib.renderer.base.GeoRenderState;


import java.util.HashMap;
import java.util.Map;

/**
 * Custom RenderState for LightningProjectileEntity.
 * Holds immutable data for GeckoLib's rendering pipeline.
 */
public class LightningProjectileRenderState extends EntityRenderState implements GeoRenderState {
    private final Map<DataTicket<?>, Object> geckoData = new HashMap<>();

    @Override
    public <D> void addGeckolibData(DataTicket<D> ticket, D data) {
        geckoData.put(ticket, data);
    }

    @Override
    @SuppressWarnings("unchecked")
    public <D> D getGeckolibData(DataTicket<D> ticket) {
        return (D) geckoData.get(ticket);
    }

    // ✅ The key fix: use wildcard instead of generic type
    @Override
    public boolean hasGeckolibData(DataTicket<?> ticket) {
        return geckoData.containsKey(ticket);
    }

    @Override
    @SuppressWarnings("unchecked")
    public <D> D getOrDefaultGeckolibData(DataTicket<D> ticket, D fallback) {
        return (D) geckoData.getOrDefault(ticket, fallback);
    }
    @Override
    public Map<DataTicket<?>, Object> getDataMap() {
        return geckoData;
    }
}
