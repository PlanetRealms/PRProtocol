package gg.mylittleplanet.protocol.event;

import com.google.gson.Gson;
import com.rabbitmq.client.Channel;
import gg.mylittleplanet.commons.logger.DebugLogger;
import gg.mylittleplanet.event.bus.EventBus;
import gg.mylittleplanet.event.impl.rabbitmq.RabbitEvent;
import gg.mylittleplanet.event.impl.rabbitmq.RabbitEventBus;
import gg.mylittleplanet.event.impl.rabbitmq.rpc.RPCEvent;
import gg.mylittleplanet.event.registry.EventRegistry;
import gg.mylittleplanet.protocol.DebugSourceImpl;
import gg.mylittleplanet.protocol.MLPProtocol;
import org.jetbrains.annotations.NotNull;

import java.util.concurrent.CompletableFuture;

import static gg.mylittleplanet.protocol.MLPProtocol.INSTANCE;

public class ProtocolEventBus extends RabbitEventBus<ProtocolEvent> {
    private final DebugLogger debugLogger = INSTANCE.getDebugLogger();

    public ProtocolEventBus(@NotNull String exchangeName,
                            @NotNull Gson gson,
                            @NotNull Channel channel,
                            @NotNull String instanceId,
                            @NotNull EventBus<? super ProtocolEvent> eventBus,
                            @NotNull EventRegistry<? super ProtocolEvent> eventRegistry) {
        super(exchangeName, gson, channel, instanceId, eventBus, eventRegistry);
    }

    @Override
    public void post(@NotNull ProtocolEvent event) {
        final String className = event.getClass().getSimpleName();
        debugLogger.debug(
                DebugSourceImpl.PROTOCOL_EVENTS,
                "Posting event: %s".formatted(className)
        );
        this.handlePlanetEventDebug(event, "Posting of planet event: %s".formatted(event));
        super.post(event);
    }

    @Override
    public void postToServer(@NotNull ProtocolEvent event, @NotNull String targetInstance) {
        final String className = event.getClass().getSimpleName();
        debugLogger.debug(
                DebugSourceImpl.PROTOCOL_EVENTS,
                "Posting event to server: %s -> %s".formatted(className, targetInstance)
        );
        this.handlePlanetEventDebug(event, "Posting of planet event to server: %s -> %s".formatted(event, targetInstance));
        super.postToServer(event, targetInstance);
    }

    @Override
    public <R, G extends RabbitEvent & RPCEvent<R>> CompletableFuture<R> postToServerAndWaitForResponse(@NotNull G event, @NotNull String targetInstance) {
        final String className = event.getClass().getSimpleName();
        debugLogger.debug(
                DebugSourceImpl.PROTOCOL_EVENTS,
                "Posting request event to server: %s -> %s".formatted(className, targetInstance)
        );
        return super.postToServerAndWaitForResponse(event, targetInstance);
    }

    public void postToUpstream(@NotNull ProtocolEvent event) {
        this.postToServer(event, MLPProtocol.PROXY_SEVER_ID);
    }

    public <R, G extends RabbitEvent & RPCEvent<R>> CompletableFuture<R> postToUpstreamAndWaitForResponse(@NotNull G event) {
        return this.postToServerAndWaitForResponse(event, MLPProtocol.PROXY_SEVER_ID);
    }

    private void handlePlanetEventDebug(@NotNull ProtocolEvent event, @NotNull String msg) {
        if (event.getClass().getSimpleName().toLowerCase().contains("planet"))
            debugLogger.debug(DebugSourceImpl.PLANET_EVENTS, msg);
    }
}