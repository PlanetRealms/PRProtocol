package com.planetrealms.protocol.event.planet;

import com.planetrealms.protocol.event.ProtocolPlanetEvent;
import com.planetrealms.protocol.planet.ProtocolPlanetData;
import lombok.Getter;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;

/**
 * Event sent by subservers when a planet is loaded.
 */
@Getter
public class UpstreamPlanetLoadEvent extends ProtocolPlanetEvent {
    private final @NotNull ProtocolPlanetData planetData;

    public UpstreamPlanetLoadEvent(@NotNull UUID planetId, @NotNull ProtocolPlanetData planetData) {
        super(planetId);
        this.planetData = planetData;
    }
}
