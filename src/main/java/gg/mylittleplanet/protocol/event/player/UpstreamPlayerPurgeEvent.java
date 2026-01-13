package gg.mylittleplanet.protocol.event.player;

import gg.mylittleplanet.protocol.event.ProtocolPlayerEvent;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;

public class UpstreamPlayerPurgeEvent extends ProtocolPlayerEvent {
    public UpstreamPlayerPurgeEvent(@NotNull UUID playerId) {
        super(playerId);
    }
}
