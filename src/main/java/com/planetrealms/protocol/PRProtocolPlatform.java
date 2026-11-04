package com.planetrealms.protocol;

import com.planetrealms.event.EventSubscriber;
import com.planetrealms.protocol.event.BackendBoundEvent;
import org.jetbrains.annotations.NotNull;

public interface PRProtocolPlatform {

    void registerListener(@NotNull Object listener);

    // we need the generic type E here to ensure type safety when registering the subscriber
    <E extends BackendBoundEvent, R> void registerRemoteListener(
        @NotNull Class<E> eventType,
        @NotNull EventSubscriber<E, R> subscriber
    );
}
