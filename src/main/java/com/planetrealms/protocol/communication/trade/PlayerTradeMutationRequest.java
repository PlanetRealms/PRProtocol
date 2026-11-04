package com.planetrealms.protocol.communication.trade;

import com.planetrealms.protocol.communication.ProxyBoundRequest;
import com.planetrealms.protocol.trade.ProtocolTradeItem;
import com.planetrealms.protocol.trade.ProtocolTradeSnapshot;
import com.planetrealms.protocol.trade.TradeMutation;
import java.lang.reflect.Type;
import java.util.UUID;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.jetbrains.annotations.NotNullByDefault;
import org.jetbrains.annotations.Nullable;

@Getter
@RequiredArgsConstructor
@NotNullByDefault
public final class PlayerTradeMutationRequest extends ProxyBoundRequest<ProtocolTradeSnapshot> {
    private final UUID tradeId;
    private final UUID playerId;
    private final TradeMutation mutation;
    private final @Nullable ProtocolTradeItem item;
    private final @Nullable UUID itemId;
    private final long money;
    private final boolean accepted;
    private final long expectedRevision;

    @Override
    public Type getResponseType() {
        return ProtocolTradeSnapshot.class;
    }
}
