package com.planetrealms.protocol.event;

import com.planetrealms.event.EventSubscriber;
import com.planetrealms.event.impl.rabbitmq.RabbitEvent;
import com.planetrealms.protocol.logging.DebugSourceImpl;
import lombok.RequiredArgsConstructor;
import org.jetbrains.annotations.NotNullByDefault;

import static com.planetrealms.protocol.PRProtocol.INSTANCE;

@NotNullByDefault
@RequiredArgsConstructor
public abstract class ProtocolEventSubscriber<E extends RabbitEvent> implements EventSubscriber<E, Void> {
    private final DebugSourceImpl debugSource;

    @Override
    public final Void onEvent(E event) {
        INSTANCE.getDebugLogger().debug(
            debugSource,
            String.format("Received event: %s", event)
        );
        this.onEventInternal(event);
        return null;
    }

    protected abstract void onEventInternal(E event);
}
