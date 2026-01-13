package gg.mylittleplanet.protocol.event.planet;

import gg.mylittleplanet.protocol.event.ProtocolPlanetEvent;
import gg.mylittleplanet.protocol.planet.ProtocolPlanetData;
import lombok.Getter;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;

/**
 * Event sent by subservers when a planet is updated.
 */
@Getter
public class UpstreamPlanetUpdateEvent extends ProtocolPlanetEvent {
    private final @NotNull ProtocolPlanetData planetData;

    public UpstreamPlanetUpdateEvent(@NotNull UUID planetId, @NotNull ProtocolPlanetData planetData) {
        super(planetId);
        this.planetData = planetData;
    }
}
