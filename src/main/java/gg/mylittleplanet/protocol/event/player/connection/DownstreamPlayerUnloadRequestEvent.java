package gg.mylittleplanet.protocol.event.player.connection;

import gg.mylittleplanet.protocol.event.ProtocolPlayerRPCEvent;
import lombok.Getter;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;

/**
 * Called from proxy to backend to request a player unload.
 * If the player is disconnecting, {@link DownstreamPlayerDisconnectEvent} fires after this.
 */
@Getter
public class DownstreamPlayerUnloadRequestEvent extends ProtocolPlayerRPCEvent<UpstreamPlayerUnloadedEvent> {
    private final boolean switchingServers;

    public DownstreamPlayerUnloadRequestEvent(@NotNull UUID playerId, boolean switchingServers) {
        super(playerId);
        this.switchingServers = switchingServers;
    }

    @Override
    public @NotNull Class<UpstreamPlayerUnloadedEvent> getResponseType() {
        return UpstreamPlayerUnloadedEvent.class;
    }
}
