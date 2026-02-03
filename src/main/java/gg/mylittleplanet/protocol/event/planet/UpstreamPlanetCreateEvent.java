package gg.mylittleplanet.protocol.event.planet;

import gg.mylittleplanet.protocol.event.ProtocolPlanetEvent;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;

/**
 * Called from backend to proxy when a planet is created.
 * Used to keep planet IDs and mappings in sync.
 */
public class UpstreamPlanetCreateEvent extends ProtocolPlanetEvent {
    public UpstreamPlanetCreateEvent(@NotNull UUID planetId) {
        super(planetId);
    }
}
