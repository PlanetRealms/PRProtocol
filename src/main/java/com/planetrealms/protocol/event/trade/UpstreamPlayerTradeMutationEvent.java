package com.planetrealms.protocol.event.trade;

import com.planetrealms.protocol.event.ProtocolRPCEvent;
import com.planetrealms.protocol.trade.ProtocolTradeItem;
import com.planetrealms.protocol.trade.ProtocolTradeSnapshot;
import com.planetrealms.protocol.trade.TradeMutation;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.lang.reflect.Type;
import java.util.UUID;

@Getter
@RequiredArgsConstructor
public class UpstreamPlayerTradeMutationEvent extends ProtocolRPCEvent<ProtocolTradeSnapshot> {
    private final @NotNull UUID tradeId;
    private final @NotNull UUID playerId;
    private final @NotNull TradeMutation mutation;
    private final @Nullable ProtocolTradeItem item;
    private final @Nullable UUID itemId;
    private final long money;
    private final boolean accepted;
    private final long expectedRevision;

    @Override
    public @NotNull Type getResponseType() {
        return ProtocolTradeSnapshot.class;
    }
}
