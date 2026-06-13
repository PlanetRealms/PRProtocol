package com.planetrealms.protocol.event.player;

import com.planetrealms.protocol.event.ProtocolPlayerEvent;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;

public class UpstreamPlayerPurgeEvent extends ProtocolPlayerEvent {
    public UpstreamPlayerPurgeEvent(@NotNull UUID playerId) {
        super(playerId);
    }
}
