package gg.mylittleplanet.protocol.event;

import gg.mylittleplanet.event.impl.rabbitmq.RabbitEvent;
import gg.mylittleplanet.protocol.ServerType;
import org.jetbrains.annotations.NotNull;

import static gg.mylittleplanet.protocol.MLPProtocol.INSTANCE;

public abstract class ProtocolEvent implements RabbitEvent {

    @Override
    public @NotNull String getOriginServerId() {
        return INSTANCE.getServerId();
    }

    public @NotNull ServerType getServerType() {
        return INSTANCE.getServerType();
    }

    @Override
    public abstract @NotNull String getEventId();
}
