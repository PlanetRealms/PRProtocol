package com.planetrealms.protocol.communication.player;

import com.planetrealms.protocol.communication.ProxyBoundEvent;
import java.util.UUID;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.jetbrains.annotations.NotNullByDefault;

@Getter
@RequiredArgsConstructor
@NotNullByDefault
public final class PlayerPurgeNotification extends ProxyBoundEvent {
    private final UUID playerId;
}
