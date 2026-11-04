package com.planetrealms.protocol.event;

import com.planetrealms.event.impl.rabbitmq.RabbitEvent;
import com.planetrealms.protocol.server.ProtocolServerType;
import lombok.Getter;
import org.jetbrains.annotations.NotNullByDefault;

import static com.planetrealms.protocol.PRProtocol.INSTANCE;

/**
 * The base class for all protocol events.
 * <p>
 * upstream events go to proxy
 * downstream events go to backends
 */
@Getter
@NotNullByDefault
public abstract class PREvent implements RabbitEvent {
    private final String originServerId = INSTANCE.getServerId();
    private final ProtocolServerType originServerType = INSTANCE.getServerType();

    public PREvent() {
        if (!this.getClass().getSimpleName().endsWith("Event"))
            throw new IllegalStateException("PREvent class name must end with 'Event'");
    }
}
