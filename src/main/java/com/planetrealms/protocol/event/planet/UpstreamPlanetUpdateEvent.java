package com.planetrealms.protocol.event.planet;

import com.planetrealms.protocol.event.ProtocolPlanetEvent;
import com.planetrealms.protocol.planet.ProtocolPlanetData;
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
