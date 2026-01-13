package gg.mylittleplanet.protocol.event.player.connection;

import gg.mylittleplanet.protocol.event.ProtocolPlayerEvent;
import lombok.Getter;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.UUID;

/**
 * This is the response event sent to backends, when the proxy
 * has determined which server to send a player to.
 * This is fired only when a UpstreamPlayerRedirectRequestEvent is called from a backend.
 */
@Getter
public class DownstreamPlayerRedirectResponseEvent extends ProtocolPlayerEvent {
    private final @Nullable String targetServer;

    public DownstreamPlayerRedirectResponseEvent(@NotNull UUID playerId, @Nullable String targetServer) {
        super(playerId);
        this.targetServer = targetServer;
    }
}
