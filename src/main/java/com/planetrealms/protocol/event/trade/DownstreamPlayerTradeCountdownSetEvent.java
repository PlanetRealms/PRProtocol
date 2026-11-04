package com.planetrealms.protocol.event.trade;

import com.planetrealms.protocol.event.BackendBoundEvent;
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
public class DownstreamPlayerTradeCountdownSetEvent extends BackendBoundEvent {
    private final @NotNull UUID tradeId;
    private final int countdown;
}
