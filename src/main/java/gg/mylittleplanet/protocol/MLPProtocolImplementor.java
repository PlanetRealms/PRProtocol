package gg.mylittleplanet.protocol;

import gg.mylittleplanet.event.EventSubscriber;
import org.jetbrains.annotations.NotNull;

public interface MLPProtocolImplementor {

    <T> void registerPlatformListener(T listener);

    <E> void registerRemoteListener(@NotNull Class<?> eventType, @NotNull EventSubscriber<E> subscriber);
}
