package gg.mylittleplanet.protocol.event.trade;

import gg.mylittleplanet.protocol.event.ProtocolEvent;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;

/**
 * Notifies the proxy that the trade was canceled by a player.
 */
@RequiredArgsConstructor
@Getter
public class UpstreamPlayerTradeCancelEvent extends ProtocolEvent {
    private final @NotNull UUID tradeId;
}
