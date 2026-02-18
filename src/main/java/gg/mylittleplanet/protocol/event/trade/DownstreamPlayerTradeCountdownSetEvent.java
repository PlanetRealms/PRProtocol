package gg.mylittleplanet.protocol.event.trade;

import gg.mylittleplanet.protocol.event.ProtocolEvent;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;

/**
 * Fired from proxy to backends to control
 * the visual countdown. The countdown logic itself is
 * handled by the proxy.
 */
@RequiredArgsConstructor
@Getter
public class DownstreamPlayerTradeCountdownSetEvent extends ProtocolEvent {
    private final @NotNull UUID tradeId;
    private final int countdown;
}
