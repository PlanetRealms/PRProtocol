package gg.mylittleplanet.protocol.event.player.connection;

import gg.mylittleplanet.protocol.event.ProtocolPlayerEvent;
import lombok.Getter;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.UUID;

@Getter
public class UpstreamPlayerDisconnectHandledEvent extends ProtocolPlayerEvent {
    private final @Nullable UUID lastPlanetId;

    public UpstreamPlayerDisconnectHandledEvent(@NotNull UUID playerId,
                                                @Nullable UUID lastPlanetId) {
        super(playerId);
        this.lastPlanetId = lastPlanetId;
    }
}
