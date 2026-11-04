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

import static com.planetrealms.protocol.PRProtocol.INSTANCE;

/**
 * Typed messaging entry point on a backend. Never expose the underlying RabbitMessageBus
 * from application code: its generic publishing methods cannot enforce protocol directions.
 * <p>
 * The caller remains responsible for declaring/binding the RabbitMQ queues before listening.
 */
public final class BackendCommunicator {
    private final String instanceId;
    private final RabbitMessageBus<PRCommunication> backendBus;
    private final RabbitMessageBus<PRCommunication> proxyBus;
    private final EventRegistry<PRCommunication> backendRegistry = new SimpleEventRegistry<>(PRCommunication.class);
    private final EventRegistry<PRCommunication> proxyRegistry = new SimpleEventRegistry<>(PRCommunication.class);

    public BackendCommunicator(
        final String backendExchange,
        final String proxyExchange,
        final Gson gson,
        final Channel backendChannel,
        final Channel proxyChannel,
        final String instanceId,
        final EventBus.EventExceptionHandler exceptionHandler
    ) {
        if (INSTANCE.getServerType() == ProtocolServerType.PROXY)
            throw new IllegalStateException("BackendCommunicator can only be constructed on backends");
        if (!INSTANCE.getServerId().equals(instanceId))
            throw new IllegalArgumentException("Backend communicator instance ID does not match PRProtocol");

        this.instanceId = instanceId;
        this.backendBus = new RabbitMessageBus<>(
            PRCommunication.class,
            backendExchange,
            gson,
            backendChannel,
            instanceId,
            CommunicationSupport.receiving(RemoteEvent.class, new SimpleEventBus<>(backendRegistry, exceptionHandler))
        );
        this.proxyBus = new RabbitMessageBus<>(
            PRCommunication.class,
            proxyExchange,
            gson,
            proxyChannel,
            instanceId,
            CommunicationSupport.receiving(BackendBoundEvent.class, new SimpleEventBus<>(proxyRegistry, exceptionHandler))
        );
    }

    public void startListening(final String backendQueue, final String proxyQueue) throws IOException {
        this.backendBus.startListening(backendQueue);
        this.proxyBus.startListening(proxyQueue);
    }

    public void broadcast(final RemoteEvent event) {
        this.backendBus.broadcast(CommunicationSupport.checked(event));
    }

    public void send(final String backendId, final RemoteEvent event) {
        CommunicationSupport.ensureBackendTarget(backendId, this.instanceId);
        this.backendBus.send(CommunicationSupport.checked(event), backendId);
    }

    public void sendToGroup(final String groupName, final RemoteEvent event) {
        this.backendBus.sendToGroup(CommunicationSupport.checked(event), groupName);
    }

    public <R> CompletableFuture<R> forward(final String backendId, final ForwardRequest<R> request) {
        CommunicationSupport.ensureBackendTarget(backendId, this.instanceId);
        return this.backendBus.request(CommunicationSupport.checked(request), backendId);
    }

    public <R> CompletableFuture<R> forward(
        final String backendId, final ForwardRequest<R> request, final int timeoutMillis
    ) {
        CommunicationSupport.ensureBackendTarget(backendId, this.instanceId);
        return this.backendBus.request(CommunicationSupport.checked(request), backendId, timeoutMillis);
    }

    public void notifyProxy(final ProxyBoundEvent event) {
        this.proxyBus.send(CommunicationSupport.checked(event), PRProtocol.PROXY_SERVER_ID);
    }

    public <R> CompletableFuture<R> requestProxy(final ProxyBoundRequest<R> request) {
        return this.proxyBus.request(CommunicationSupport.checked(request), PRProtocol.PROXY_SERVER_ID);
    }

    public <R> CompletableFuture<R> requestProxy(final ProxyBoundRequest<R> request, final int timeoutMillis) {
        return this.proxyBus.request(CommunicationSupport.checked(request), PRProtocol.PROXY_SERVER_ID, timeoutMillis);
    }

    public <E extends RemoteEvent> EventSubscription<E, EventSubscriber<? super E, ?>> onRemote(
        final Class<E> eventType, final Consumer<E> handler
    ) {
        return backendRegistry.subscribe(eventType, event -> {
            event.validateOrigin();
            handler.accept(event);
            return null;
        });
    }

    public <E extends BackendBoundEvent> EventSubscription<E, EventSubscriber<? super E, ?>> onFromProxy(
        final Class<E> eventType, final Consumer<E> handler
    ) {
        return proxyRegistry.subscribe(eventType, event -> {
            event.validateOrigin();
            handler.accept(event);
            return null;
        });
    }

    public <R, Q extends ForwardRequest<R>> void handleForward(
        final Class<Q> requestType, final RPCRequestHandler<Q, R> handler
    ) {
        backendBus.registerRequestHandler(requestType, request -> {
            request.validateOrigin();
            return handler.handle(request);
        });
    }

    public <R, Q extends BackendBoundRequest<R>> void handleFromProxy(
        final Class<Q> requestType, final RPCRequestHandler<Q, R> handler
    ) {
        proxyBus.registerRequestHandler(requestType, request -> {
            request.validateOrigin();
            return handler.handle(request);
        });
    }
}
