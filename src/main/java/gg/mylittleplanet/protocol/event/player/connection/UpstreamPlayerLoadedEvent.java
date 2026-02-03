package gg.mylittleplanet.protocol.event.player.connection;

import gg.mylittleplanet.protocol.event.ProtocolPlayerEvent;
import lombok.Getter;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;

/**
 * Called from backend to proxy when the player is loaded.
 * Used as a response event.
 */
@Getter
public class UpstreamPlayerLoadedEvent extends ProtocolPlayerEvent {

    public UpstreamPlayerLoadedEvent(@NotNull UUID playerId) {
        super(playerId);
    }
}
