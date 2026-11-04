package com.planetrealms.protocol.communication.player.connection;

import com.planetrealms.protocol.communication.ProxyBoundEvent;
import java.util.UUID;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.jetbrains.annotations.NotNullByDefault;

@Getter
@RequiredArgsConstructor
@NotNullByDefault
public final class PlayerDirectConnectNotification extends ProxyBoundEvent {
    private final UUID playerId;
    private final String serverName;
}
