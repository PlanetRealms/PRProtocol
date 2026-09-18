package com.planetrealms.protocol.event;

import com.google.gson.Gson;
import com.rabbitmq.client.Channel;
import com.planetrealms.commons.logger.DebugLogger;
import com.planetrealms.event.bus.EventBus;
import com.planetrealms.event.impl.rabbitmq.RabbitEvent;
import com.planetrealms.event.impl.rabbitmq.RabbitEventBus;
import com.planetrealms.event.impl.rabbitmq.rpc.RPCEvent;
import com.planetrealms.event.registry.EventRegistry;
import com.planetrealms.protocol.logging.DebugSourceImpl;
import com.planetrealms.protocol.PRProtocol;
import org.jetbrains.annotations.NotNull;

import java.util.concurrent.CompletableFuture;

import static com.planetrealms.protocol.PRProtocol.INSTANCE;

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
        this.postToServer(event, PRProtocol.PROXY_SERVER_ID);
    }

    public <R, G extends RabbitEvent & RPCEvent<R>> CompletableFuture<R> postToUpstreamAndWaitForResponse(@NotNull G event) {
        return this.postToServerAndWaitForResponse(event, PRProtocol.PROXY_SERVER_ID);
    }

    private void handlePlanetEventDebug(@NotNull ProtocolEvent event, @NotNull String msg) {
        if (event.getClass().getSimpleName().toLowerCase().contains("planet"))
            debugLogger.debug(DebugSourceImpl.PLANET_EVENTS, msg);
    }
}