package com.planetrealms.protocol.communication.player;

import com.planetrealms.protocol.communication.ProxyBoundEvent;
import java.util.UUID;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.jetbrains.annotations.NotNullByDefault;
import org.jetbrains.annotations.Nullable;

@Getter
@RequiredArgsConstructor
@NotNullByDefault
public final class PlayerPlanetIdChangedNotification extends ProxyBoundEvent {
    private final UUID playerId;
    private final @Nullable UUID newPlanetId;
}
