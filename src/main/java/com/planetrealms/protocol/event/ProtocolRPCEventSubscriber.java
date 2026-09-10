package com.planetrealms.protocol.event;

import com.planetrealms.event.impl.rabbitmq.rpc.RPCEventSubscriber;
import com.planetrealms.event.impl.rabbitmq.rpc.RPCResponse;
import com.planetrealms.protocol.logging.DebugSourceImpl;
import org.jetbrains.annotations.NotNull;

import java.util.concurrent.CompletableFuture;

import static com.planetrealms.protocol.PRProtocol.INSTANCE;

public interface ProtocolRPCEventSubscriber<E extends ProtocolRPCEvent<?>> extends RPCEventSubscriber<E> {

    @Override
    default @NotNull CompletableFuture<RPCResponse<?>> onEvent(@NotNull E e) {
        INSTANCE.getDebugLogger().debug(
                DebugSourceImpl.PROTOCOL_EVENTS,
                String.format("Received protocol request event: %s", e)
        );

        return this.onEventInternal(e)
                .thenApply(response -> {
                            INSTANCE.getDebugLogger().debug(
                                    DebugSourceImpl.PROTOCOL_EVENTS,
                                    String.format("Sending protocol event response: %s", response)
                            );

                            return response;
                        }
                );
    }

    @NotNull CompletableFuture<RPCResponse<?>> onEventInternal(@NotNull E event);
}
