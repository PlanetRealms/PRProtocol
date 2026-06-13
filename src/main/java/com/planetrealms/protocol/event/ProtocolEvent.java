package com.planetrealms.protocol.event;

import com.planetrealms.event.impl.rabbitmq.RabbitEvent;
import com.planetrealms.protocol.server.ProtocolServerType;
import lombok.Getter;
import org.jetbrains.annotations.NotNull;

import static com.planetrealms.protocol.PRProtocol.INSTANCE;

/**
 * The base class for all protocol events.
 * <p>
 * upstream events go to proxy
 * downstream events go to backends
 */
@Getter
public abstract class ProtocolEvent implements RabbitEvent {
    private final @NotNull String originServerId = INSTANCE.getServerId();
    private final @NotNull ProtocolServerType originServerType = INSTANCE.getServerType();
}
