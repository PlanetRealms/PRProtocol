package com.planetrealms.protocol.event.planet;

import com.planetrealms.protocol.event.ProtocolPlanetEvent;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;

/**
 * Event sent by subservers when a planet is unloaded.
 */
public class UpstreamPlanetShutdownEvent extends ProtocolPlanetEvent {

    public UpstreamPlanetShutdownEvent(@NotNull UUID planetId) {
        super(planetId);
    }
}
