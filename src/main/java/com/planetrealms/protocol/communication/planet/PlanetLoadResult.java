package com.planetrealms.protocol.communication.planet;

import com.planetrealms.protocol.planet.ProtocolPlanetData;
import java.util.UUID;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.jetbrains.annotations.NotNullByDefault;

/** Result of a planet load RPC. This is data, not a routable notification. */
@Getter
@RequiredArgsConstructor
@NotNullByDefault
public final class PlanetLoadResult {
    private final UUID planetId;
    private final ProtocolPlanetData planetData;
}
