package com.planetrealms.protocol.communication.server;

import com.planetrealms.protocol.communication.ProxyBoundEvent;
import java.util.Set;
import java.util.UUID;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.jetbrains.annotations.NotNullByDefault;

@Getter
@RequiredArgsConstructor
@NotNullByDefault
public final class ServerShutdownNotification extends ProxyBoundEvent {
    private final Set<UUID> players;
}
