package gg.mylittleplanet.protocol.event;

import gg.mylittleplanet.event.impl.rabbitmq.RabbitEvent;
import gg.mylittleplanet.protocol.server.ProtocolServerType;
import org.jetbrains.annotations.NotNull;

import static gg.mylittleplanet.protocol.MLPProtocol.INSTANCE;

/**
 * The base class for all protocol events.
 * <p>
 * upstream events go to proxy
 * downstream events go to backends
 */
public abstract class ProtocolEvent implements RabbitEvent {

    @Override
    public @NotNull String getOriginServerId() {
        return INSTANCE.getServerId();
    }

    public @NotNull ProtocolServerType getServerType() {
        return INSTANCE.getServerType();
    }
}
