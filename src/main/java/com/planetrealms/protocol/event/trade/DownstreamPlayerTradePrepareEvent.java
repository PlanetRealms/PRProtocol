package com.planetrealms.protocol.event.trade;

import com.planetrealms.protocol.event.ProtocolRPCEvent;
import com.planetrealms.protocol.trade.ProtocolTradeSnapshot;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.jetbrains.annotations.NotNullByDefault;

import java.lang.reflect.Type;
import java.util.UUID;

/** Verify that a backend still holds the items and money reserved for its player. */
@Getter
@RequiredArgsConstructor
@NotNullByDefault
public class DownstreamPlayerTradePrepareEvent extends ProtocolRPCEvent<Boolean> {
    private final UUID tradeId;
    private final UUID playerId;
    private final ProtocolTradeSnapshot snapshot;

    @Override
    public Type getResponseType() {
        return Boolean.class;
    }
}
