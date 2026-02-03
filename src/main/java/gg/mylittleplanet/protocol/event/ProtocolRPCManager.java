package gg.mylittleplanet.protocol.event;

import com.google.gson.Gson;
import gg.mylittleplanet.commons.logger.DebugLogger;
import gg.mylittleplanet.event.bus.EventBus;
import gg.mylittleplanet.event.impl.rabbitmq.RabbitEvent;
import gg.mylittleplanet.event.impl.rabbitmq.RabbitManager;
import gg.mylittleplanet.event.impl.rabbitmq.RabbitRPCManager;
import gg.mylittleplanet.protocol.DebugSourceImpl;
import org.jetbrains.annotations.NotNull;

import java.util.concurrent.CompletableFuture;

import static gg.mylittleplanet.protocol.MLPProtocol.INSTANCE;

public class ProtocolRPCManager extends RabbitRPCManager<ProtocolEvent> {
    private final DebugLogger debugLogger = INSTANCE.getDebugLogger();

    public ProtocolRPCManager(@NotNull RabbitManager rabbitManager,
                              @NotNull String exchangeName,
                              @NotNull Gson gson,
                              @NotNull EventBus<ProtocolEvent> eventBus,
                              @NotNull String instanceId) {
        super(rabbitManager, exchangeName, gson, eventBus, instanceId);
    }

    @Override
    public <T extends RabbitEvent> CompletableFuture<T> call(@NotNull ProtocolEvent event,
                                                             @NotNull String targetInstance,
                                                             @NotNull Class<T> responseType) {
        final String className = event.getClass().getSimpleName();
        debugLogger.debug(
                DebugSourceImpl.PROTOCOL_EVENTS,
                "Posting request event to server: %s -> %s".formatted(className, targetInstance)
        );
        return super.call(event, targetInstance, responseType);
    }
}
