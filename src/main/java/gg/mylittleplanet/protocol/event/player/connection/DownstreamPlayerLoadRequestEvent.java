package gg.mylittleplanet.protocol.event.player.connection;

import gg.mylittleplanet.protocol.event.ProtocolEvent;
import lombok.Getter;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;

/**
 * Called from proxy to backend when a player needs to be loaded.
 * The response must be a {@link UpstreamPlayerLoadedEvent}.
 */
@Getter
public class DownstreamPlayerLoadRequestEvent extends ProtocolEvent {
    private final @NotNull UUID playerId;
    private final boolean initialJoin;

    public DownstreamPlayerLoadRequestEvent(@NotNull UUID playerId, boolean initialJoin) {
        this.playerId = playerId;
        this.initialJoin = initialJoin;
    }
}
