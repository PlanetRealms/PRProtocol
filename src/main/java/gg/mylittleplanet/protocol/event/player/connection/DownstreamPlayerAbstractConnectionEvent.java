package gg.mylittleplanet.protocol.event.player.connection;

import gg.mylittleplanet.protocol.event.ProtocolEvent;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;

@RequiredArgsConstructor
@Getter
public abstract class DownstreamPlayerAbstractConnectionEvent extends ProtocolEvent {
    private final @NotNull UUID playerId;
    private final @NotNull String playerName;
}