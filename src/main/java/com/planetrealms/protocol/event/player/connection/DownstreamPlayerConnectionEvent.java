package com.planetrealms.protocol.event.player.connection;

import com.planetrealms.protocol.event.ProtocolEvent;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;

@RequiredArgsConstructor
@Getter
public abstract class DownstreamPlayerConnectionEvent extends ProtocolEvent {
    private final @NotNull UUID playerId;
    private final @NotNull String playerName;
}
