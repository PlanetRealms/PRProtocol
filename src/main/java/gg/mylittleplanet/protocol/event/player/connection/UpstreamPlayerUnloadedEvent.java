package gg.mylittleplanet.protocol.event.player.connection;

import gg.mylittleplanet.protocol.event.ProtocolPlayerEvent;
import lombok.Getter;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.UUID;

/**
 * Called from backend to proxy when the player is unloaded.
 * Used as a response event.
 */
@Getter
public class UpstreamPlayerUnloadedEvent extends ProtocolPlayerEvent {
    private final @Nullable UUID lastPlanetId;

    public UpstreamPlayerUnloadedEvent(@NotNull UUID playerId,
                                       @Nullable UUID lastPlanetId) {
        super(playerId);
        this.lastPlanetId = lastPlanetId;
    }
}
