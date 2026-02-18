package gg.mylittleplanet.protocol.event.trade;

import gg.mylittleplanet.protocol.event.ProtocolEvent;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;

/**
 * Change the status of acceptance from a player, fired from backend
 * so proxy can know the status.
 */
@RequiredArgsConstructor
@Getter
public class UpstreamPlayerTradeSetAcceptEvent extends ProtocolEvent {
    private final @NotNull UUID tradeId;
    private final @NotNull UUID playerId;
    private final boolean accepted;
}
