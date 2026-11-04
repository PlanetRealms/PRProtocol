package com.planetrealms.protocol.communication.trade;

import com.planetrealms.protocol.communication.BackendBoundRequest;
import com.planetrealms.protocol.trade.ProtocolTradeSnapshot;
import java.lang.reflect.Type;
import java.util.UUID;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.jetbrains.annotations.NotNullByDefault;

@Getter
@RequiredArgsConstructor
@NotNullByDefault
public final class PlayerTradePrepareRequest extends BackendBoundRequest<Boolean> {
    private final UUID tradeId;
    private final UUID playerId;
    private final ProtocolTradeSnapshot snapshot;

    @Override
    public Type getResponseType() {
        return Boolean.class;
    }
}
