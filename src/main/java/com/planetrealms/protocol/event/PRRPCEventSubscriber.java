package com.planetrealms.protocol.event;

import com.planetrealms.event.impl.rabbitmq.rpc.RPCEvent;
import com.planetrealms.event.impl.rabbitmq.rpc.RPCEventSubscriber;
import com.planetrealms.event.impl.rabbitmq.rpc.RPCResponse;
import com.planetrealms.protocol.logging.DebugSourceImpl;
import lombok.RequiredArgsConstructor;
import org.jetbrains.annotations.NotNullByDefault;

import java.util.concurrent.CompletableFuture;

import static com.planetrealms.protocol.PRProtocol.INSTANCE;

@NotNullByDefault
@RequiredArgsConstructor
public abstract class PRRPCEventSubscriber<E extends RPCEvent<?>> implements RPCEventSubscriber<E> {
    private final DebugSourceImpl debugSource;

    @Override
    public final CompletableFuture<RPCResponse<?>> onEvent(E event) {
        INSTANCE.getDebugLogger().debug(
            debugSource,
            String.format("Received event: %s", event)
        );
        return this.onEventInternal(event)
            .thenApply(response -> {
                INSTANCE.getDebugLogger().debug(
                    debugSource,
                    String.format("Sending response: %s", response)
                );
                return response;
            });
    }

    protected abstract CompletableFuture<RPCResponse<?>> onEventInternal(E event);
}
