package com.planetrealms.protocol.event.trade;

import com.planetrealms.protocol.event.BackendBoundEvent;
import com.planetrealms.protocol.trade.ProtocolTradeSnapshot;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;

/**
 * Notify the backend servers that the trade
 * was a success. The success logic itself
 * is handled by the proxy, so there's only
 * one source of truth.
 */
@RequiredArgsConstructor
@Getter
public class DownstreamPlayerTradeSuccessEvent extends BackendBoundEvent {
    private final @NotNull UUID tradeId;
    private final @NotNull UUID playerId;
    private final @NotNull ProtocolTradeSnapshot snapshot;
}
