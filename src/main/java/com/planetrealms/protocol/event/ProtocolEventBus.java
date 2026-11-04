package com.planetrealms.protocol.event;

import com.google.gson.Gson;
import com.planetrealms.commons.logger.DebugLogger;
import com.planetrealms.event.bus.EventBus;
import com.planetrealms.event.impl.rabbitmq.RabbitEvent;
import com.planetrealms.event.impl.rabbitmq.RabbitEventBus;
import com.planetrealms.event.impl.rabbitmq.rpc.RPCEvent;
import com.planetrealms.event.registry.EventRegistry;
import com.planetrealms.protocol.PRProtocol;
import com.planetrealms.protocol.logging.DebugSourceImpl;
import com.rabbitmq.client.Channel;
import org.jetbrains.annotations.NotNullByDefault;

import java.util.concurrent.CompletableFuture;

import static com.planetrealms.protocol.PRProtocol.INSTANCE;

@NotNullByDefault
public abstract class ProtocolEventBus extends RabbitEventBus<PREvent> {
    private final DebugLogger debugLogger = INSTANCE.getDebugLogger();

    public ProtocolEventBus(
        String exchangeName,
        Gson gson,
        Channel channel,
        String instanceId,
        EventBus<? super PREvent> eventBus,
        EventRegistry<? super PREvent> eventRegistry
    ) {
        super(exchangeName, gson, channel, instanceId, eventBus, eventRegistry);
    }

    public abstract DebugSourceImpl getDebugSource(PREvent event);

    @Override
    public void post(PREvent event) {
        final String eventId = getEventId(event);
        debugLogger.debug(
            this.getDebugSource(event),
            "Posting event: %s".formatted(eventId)
        );
        super.post(event);
    }

    @Override
    public void postToServer(PREvent event, String targetInstance) {
        final String eventId = getEventId(event);
        debugLogger.debug(
            this.getDebugSource(event),
            "Posting event to server: %s -> %s".formatted(eventId, targetInstance)
        );
        super.postToServer(event, targetInstance);
    }

    @Override
    public <R, G extends RabbitEvent & RPCEvent<R>> CompletableFuture<R> postToServerAndWaitForResponse(
        G event,
        String targetInstance
    ) {
        final String eventId = getEventId(event);
        debugLogger.debug(
            this.getDebugSource(event),
            "Posting request event to server: %s -> %s".formatted(eventId, targetInstance)
        );
        final long startTime = System.nanoTime();
        return super.postToServerAndWaitForResponse(event, targetInstance)
            .thenApply(response -> {
                debugLogger.debug(
                    this.getDebugSource(event),
                    "Received response in %sms for request event from server: %s <- %s".formatted(
                        (System.nanoTime() - startTime) / 1_000_000.0,
                        eventId,
                        targetInstance
                    )
                );
                return response;
            });
    }

    @Override
    public <R, G extends RabbitEvent & RPCEvent<R>> CompletableFuture<R> postToServerAndWaitForResponse(G event, String targetInstance, int timeoutMillis) {
        final String eventId = getEventId(event);
        debugLogger.debug(
            this.getDebugSource(event),
            "Posting request event to server: %s -> %s (timeout: %d ms)".formatted(eventId, targetInstance, timeoutMillis)
        );

        final long startTime = System.nanoTime();
        return super.postToServerAndWaitForResponse(event, targetInstance, timeoutMillis)
            .thenApply(response -> {
                debugLogger.debug(
                    this.getDebugSource(event),
                    "Received response in %sms for request event from server: %s <- %s".formatted(
                        (System.nanoTime() - startTime) / 1_000_000.0,
                        eventId,
                        targetInstance
                    )
                );
                return response;
            });
    }

    @Override
    public void postToGroup(PREvent event, String groupName) {
        final String eventId = getEventId(event);
        debugLogger.debug(
            this.getDebugSource(event),
            "Posting event to group: %s -> %s".formatted(eventId, groupName)
        );
        super.postToGroup(event, groupName);
    }

    public void postToUpstream(PREvent event) {
        final String eventId = getEventId(event);
        debugLogger.debug(
            this.getDebugSource(event),
            "Posting event to upstream: %s -> %s".formatted(eventId, PRProtocol.PROXY_SERVER_ID)
        );

        super.postToServer(event, PRProtocol.PROXY_SERVER_ID);
    }

    public <R, G extends PREvent & RPCEvent<R>> CompletableFuture<R> postToUpstreamAndWaitForResponse(
        G event
    ) {
        final String eventId = getEventId(event);
        debugLogger.debug(
            this.getDebugSource(event),
            "Posting request event to upstream: %s -> %s".formatted(eventId, PRProtocol.PROXY_SERVER_ID)
        );

        final long startTime = System.nanoTime();
        return super.postToServerAndWaitForResponse(event, PRProtocol.PROXY_SERVER_ID)
            .thenApply(response -> {
                debugLogger.debug(
                    this.getDebugSource(event),
                    "Received response in %sms for request event from upstream: %s <- %s".formatted(
                        (System.nanoTime() - startTime) / 1_000_000.0,
                        eventId,
                        PRProtocol.PROXY_SERVER_ID
                    )
                );
                return response;
            });
    }

    private static String getEventId(PREvent event) {
        return event.getClass().getSimpleName() + "@" + Integer.toHexString(System.identityHashCode(event));
    }
}
