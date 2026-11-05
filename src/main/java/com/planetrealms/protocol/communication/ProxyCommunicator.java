package com.planetrealms.protocol.communication;

import com.google.gson.Gson;
import com.planetrealms.event.EventSubscriber;
import com.planetrealms.event.EventSubscription;
import com.planetrealms.event.bus.EventBus;
import com.planetrealms.event.bus.SimpleEventBus;
import com.planetrealms.event.impl.rabbitmq.RabbitMessageBus;
import com.planetrealms.event.impl.rabbitmq.rpc.RPCRequestHandler;
import com.planetrealms.event.registry.EventRegistry;
import com.planetrealms.event.registry.SimpleEventRegistry;
import com.planetrealms.protocol.PRProtocol;
import com.planetrealms.protocol.server.ProtocolServerType;
import com.rabbitmq.client.Channel;

import java.io.IOException;
import java.util.concurrent.CompletableFuture;
import java.util.function.Consumer;

/**
 * Typed messaging entry point on the proxy.
 */
public final class ProxyCommunicator {

    private final RabbitMessageBus<PRCommunication> bus;
    private final EventRegistry<PRCommunication> registry = new SimpleEventRegistry<>(PRCommunication.class);

    public ProxyCommunicator(
        final String exchange,
        final Gson gson,
        final Channel channel,
        final String instanceId,
        final EventBus.EventExceptionHandler exceptionHandler
    ) {
        if (PRProtocol.INSTANCE.getServerType() != ProtocolServerType.PROXY)
            throw new IllegalStateException("ProxyCommunicator can only be constructed on a proxy");
        if (!PRProtocol.PROXY_SERVER_ID.equals(instanceId))
            throw new IllegalArgumentException("Proxy communicator must use the proxy instance ID");
        this.bus = new RabbitMessageBus<>(
            PRCommunication.class,
            exchange,
            gson,
            channel,
            instanceId,
            CommunicationSupport.receiving(
                ProxyBoundEvent.class,
                new SimpleEventBus<>(registry, exceptionHandler)
            )
        );
    }

    public void startListening(final String proxyQueue) throws IOException {
        bus.startListening(proxyQueue);
    }

    public void notifyBackend(final String backendId, final BackendBoundEvent event) {
        CommunicationSupport.ensureBackendTarget(backendId, PRProtocol.PROXY_SERVER_ID);
        bus.send(CommunicationSupport.checked(event), backendId);
    }

    public void broadcast(final BackendBoundEvent event) {
        bus.broadcast(CommunicationSupport.checked(event));
    }

    public void notifyGroup(final String backendGroup, final BackendBoundEvent event) {
        bus.sendToGroup(CommunicationSupport.checked(event), backendGroup);
    }

    public <R> CompletableFuture<R> requestBackend(
        final String backendId, final BackendBoundRequest<R> request
    ) {
        CommunicationSupport.ensureBackendTarget(backendId, PRProtocol.PROXY_SERVER_ID);
        return bus.request(CommunicationSupport.checked(request), backendId);
    }

    public <R> CompletableFuture<R> requestBackend(
        final String backendId, final BackendBoundRequest<R> request, final int timeoutMillis
    ) {
        CommunicationSupport.ensureBackendTarget(backendId, PRProtocol.PROXY_SERVER_ID);
        return bus.request(CommunicationSupport.checked(request), backendId, timeoutMillis);
    }

    public <E extends ProxyBoundEvent> EventSubscription<E, EventSubscriber<? super E, ?>> onFromBackend(
        final Class<E> eventType, final Consumer<E> handler
    ) {
        return registry.subscribe(eventType, event -> {
            event.validateOrigin();
            handler.accept(event);
            return null;
        });
    }

    public <R, Q extends ProxyBoundRequest<R>> void handleFromBackend(
        final Class<Q> requestType, final RPCRequestHandler<Q, R> handler
    ) {
        bus.registerRequestHandler(requestType, request -> {
            request.validateOrigin();
            return handler.handle(request);
        });
    }
}
