package gg.mylittleplanet.protocol.event;

import gg.mylittleplanet.event.impl.rabbitmq.rpc.RPCEventSubscriber;
import gg.mylittleplanet.event.impl.rabbitmq.rpc.RPCResponse;
import gg.mylittleplanet.protocol.DebugSourceImpl;
import org.jetbrains.annotations.NotNull;

import java.util.concurrent.CompletableFuture;

import static gg.mylittleplanet.protocol.MLPProtocol.INSTANCE;

public interface ProtocolRequestEventSubscriber<E extends ProtocolRPCEvent<?>> extends RPCEventSubscriber<E> {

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
