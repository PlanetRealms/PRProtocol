package com.planetrealms.protocol.communication.player.connection;

import com.planetrealms.protocol.communication.BackendBoundEvent;
import java.util.UUID;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.jetbrains.annotations.NotNullByDefault;

@Getter
@RequiredArgsConstructor
@NotNullByDefault
public final class PlayerSwitchServerNotification extends BackendBoundEvent {
    private final UUID playerId;
    private final String previousServer;
    private final String targetServer;
}
