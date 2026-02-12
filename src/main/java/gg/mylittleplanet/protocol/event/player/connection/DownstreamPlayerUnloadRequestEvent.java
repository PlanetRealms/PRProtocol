package gg.mylittleplanet.protocol.event.player.connection;

import gg.mylittleplanet.protocol.event.ProtocolRPCEvent;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;

/**
 * Called from proxy to backend to request a player unload.
 * This is used to unlock the player data.
 * If the player is disconnecting, {@link DownstreamPlayerDisconnectEvent} fires after this.
 */
@Getter
@RequiredArgsConstructor
public class DownstreamPlayerUnloadRequestEvent extends ProtocolRPCEvent<UpstreamPlayerUnloadedEvent> {
    private final @NotNull UUID playerId;
    private final boolean switchingServers;

    @Override
    public @NotNull Class<UpstreamPlayerUnloadedEvent> getResponseType() {
        return UpstreamPlayerUnloadedEvent.class;
    }
}
