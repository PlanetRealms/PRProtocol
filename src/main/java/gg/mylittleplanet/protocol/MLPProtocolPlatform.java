package gg.mylittleplanet.protocol;

import gg.mylittleplanet.event.EventSubscriber;
import gg.mylittleplanet.protocol.event.ProtocolEvent;
import org.jetbrains.annotations.NotNull;

public interface MLPProtocolPlatform {

    void registerListener(@NotNull Object listener);

    <E extends ProtocolEvent> void registerRemoteListener(@NotNull Class<?> eventType, @NotNull EventSubscriber<?> subscriber);
}
