package gg.mylittleplanet.protocol.event;

import gg.mylittleplanet.event.EventSubscriber;
import gg.mylittleplanet.protocol.DebugSourceImpl;
import org.jetbrains.annotations.NotNull;

import static gg.mylittleplanet.protocol.MLPProtocol.INSTANCE;

public interface ProtocolEventSubscriber<E extends ProtocolEvent> extends EventSubscriber<E, Void> {

    @Override
    default Void onEvent(@NotNull E e) {
        INSTANCE.getDebugLogger().debug(
                DebugSourceImpl.PROTOCOL_EVENTS,
                String.format("Received protocol event: %s", e)
        );
        this.handlePlanetEventDebug(e, "Received of planet event: %s".formatted(e));
        this.onEventInternal(e);
        return null;
    }

    void onEventInternal(@NotNull E event);

    private void handlePlanetEventDebug(@NotNull E event, @NotNull String msg) {
        if (event.getClass().getSimpleName().toLowerCase().contains("planet"))
            INSTANCE.getDebugLogger().debug(DebugSourceImpl.PLANET_EVENTS, msg);
    }
}
