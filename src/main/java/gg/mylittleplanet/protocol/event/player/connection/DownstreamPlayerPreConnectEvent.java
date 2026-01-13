package gg.mylittleplanet.protocol.event.player.connection;

import lombok.Getter;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.UUID;

@Getter
public class DownstreamPlayerPreConnectEvent extends DownstreamPlayerConnectionEvent {
    private final @Nullable String previousServer;
    private final @NotNull String targetServer;

    public DownstreamPlayerPreConnectEvent(@NotNull UUID playerId,
                                           @NotNull String playerName,
                                           @Nullable String previousServer,
                                           @NotNull String targetServer) {
        super(playerId, playerName);
        this.previousServer = previousServer;
        this.targetServer = targetServer;
    }
}
