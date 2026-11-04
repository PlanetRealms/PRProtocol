package com.planetrealms.protocol.event.player.connection;

import org.jetbrains.annotations.NotNull;

import java.util.UUID;

public class DownstreamPlayerDisconnectEvent extends BackendBoundPlayerConnectionEvent {
    public DownstreamPlayerDisconnectEvent(@NotNull UUID playerId, @NotNull String playerName) {
        super(playerId, playerName);
    }
}
