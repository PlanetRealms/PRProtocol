package com.planetrealms.protocol.event.player.connection;

import com.planetrealms.protocol.event.ProtocolPlayerEvent;
import lombok.Getter;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;

@Getter
public class UpstreamPlayerDirectConnectServerEvent extends ProtocolPlayerEvent {
    private final @NotNull String serverName;

    public UpstreamPlayerDirectConnectServerEvent(@NotNull UUID playerId,
                                                  @NotNull String serverName) {
        super(playerId);
        this.serverName = serverName;
    }
}