package gg.mylittleplanet.protocol.event.planet;

import gg.mylittleplanet.protocol.event.ProtocolRPCEvent;
import lombok.Getter;
import org.jetbrains.annotations.NotNull;

import javax.annotation.Nullable;
import java.lang.reflect.Type;
import java.util.UUID;

/**
 * Called from proxy to backend when a planet needs to be loaded.
 * The response must be a {@link UpstreamPlanetLoadEvent}.
 */
@Getter
public class DownstreamPlanetRequestLoadEvent extends ProtocolRPCEvent<UpstreamPlanetLoadEvent> {
    private final @NotNull UUID planetId;
    private final @Nullable UUID loader;

    public DownstreamPlanetRequestLoadEvent(@NotNull UUID planetId, @Nullable UUID loader) {
        this.planetId = planetId;
        this.loader = loader;
    }

    @Override
    public @NotNull Type getResponseType() {
        return UpstreamPlanetLoadEvent.class;
    }
}
