package gg.mylittleplanet.protocol.event.planet;

import gg.mylittleplanet.protocol.event.ProtocolRequestEvent;
import lombok.Getter;
import org.jetbrains.annotations.NotNull;

import javax.annotation.Nullable;
import java.util.UUID;

/**
 * Called from proxy to backend when a planet needs to be loaded.
 * The response must be a {@link UpstreamPlanetLoadEvent}.
 */
@Getter
public class DownstreamPlanetRequestLoadEvent extends ProtocolRequestEvent<UpstreamPlanetLoadEvent> {
    private final @NotNull UUID planetId;
    private final @Nullable UUID loader;

    public DownstreamPlanetRequestLoadEvent(@NotNull UUID planetId, @Nullable UUID loader) {
        this.planetId = planetId;
        this.loader = loader;
    }
}
