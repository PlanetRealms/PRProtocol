package com.planetrealms.protocol.communication.planet;

import com.planetrealms.protocol.communication.ProxyBoundEvent;
import java.util.UUID;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.jetbrains.annotations.NotNullByDefault;

@Getter
@RequiredArgsConstructor
@NotNullByDefault
public final class PlanetShutdownNotification extends ProxyBoundEvent {
    private final UUID planetId;
}
