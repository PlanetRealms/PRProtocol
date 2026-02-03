package gg.mylittleplanet.protocol.event;

import gg.mylittleplanet.event.impl.rabbitmq.RabbitEvent;
import gg.mylittleplanet.event.impl.rabbitmq.RabbitRequest;
import lombok.Getter;
import lombok.Setter;
import org.jetbrains.annotations.Nullable;

@Getter
@Setter
public abstract class ProtocolRequestEvent<E extends RabbitEvent> extends ProtocolEvent implements RabbitRequest<E> {
    private @Nullable E response;
}
