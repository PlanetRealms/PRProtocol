package gg.mylittleplanet.protocol.event.player.connection;

import gg.mylittleplanet.protocol.event.ProtocolPlayerEvent;
import lombok.Getter;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;

@Getter
public class DownstreamPlayerSwitchServerEvent extends ProtocolPlayerEvent {
    private final @NotNull String previousServer;
    private final @NotNull String targetServer;

    public DownstreamPlayerSwitchServerEvent(@NotNull UUID playerId,
                                             @NotNull String previousServer,
                                             @NotNull String targetServer) {
        super(playerId);
        this.previousServer = previousServer;
        this.targetServer = targetServer;
    }
}
