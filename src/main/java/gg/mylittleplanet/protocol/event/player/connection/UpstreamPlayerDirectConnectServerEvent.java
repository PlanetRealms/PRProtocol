package gg.mylittleplanet.protocol.event.player.connection;

import gg.mylittleplanet.protocol.event.ProtocolPlayerEvent;
import gg.mylittleplanet.protocol.server.ProtocolServerType;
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