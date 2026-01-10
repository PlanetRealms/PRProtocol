package gg.mylittleplanet.protocol.event;

import com.google.gson.Gson;
import com.rabbitmq.client.Channel;
import gg.mylittleplanet.event.impl.rabbitmq.RabbitEventBus;
import org.jetbrains.annotations.NotNull;

public class ProtocolEventBus extends RabbitEventBus<ProtocolEvent> {

    public ProtocolEventBus(@NotNull String exchangeName, @NotNull Gson gson, @NotNull Channel channel, @NotNull String instanceId) {
        super(exchangeName, gson, channel, instanceId, ProtocolEvent.class);
    }
}