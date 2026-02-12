package gg.mylittleplanet.protocol;

import gg.mylittleplanet.event.EventSubscriber;
import gg.mylittleplanet.protocol.event.ProtocolEvent;
import org.jetbrains.annotations.NotNull;

public interface MLPProtocolPlatform {

    void registerListener(@NotNull Object listener);

    // we need the generic type E here to ensure type safety when registering the subscriber
    <E extends ProtocolEvent, R extends ProtocolEvent> void registerRemoteListener(@NotNull Class<E> eventType, @NotNull EventSubscriber<E, R> subscriber);
}
