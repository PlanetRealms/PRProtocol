package gg.mylittleplanet.protocol.event.player;

import gg.mylittleplanet.protocol.event.ProtocolPlayerEvent;
import lombok.Getter;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.UUID;

@Getter
public class UpstreamPlayerPlanetIdChangeEvent extends ProtocolPlayerEvent {
    private final @Nullable UUID newPlanetId;

    public UpstreamPlayerPlanetIdChangeEvent(@NotNull UUID playerId,
                                             @Nullable UUID newPlanetId) {
        super(playerId);
        this.newPlanetId = newPlanetId;
    }
}
