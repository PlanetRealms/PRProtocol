package com.planetrealms.protocol.communication.trade;

import com.planetrealms.protocol.communication.ProxyBoundRequest;
import com.planetrealms.protocol.trade.ProtocolPlayerTradeInfo;
import java.lang.reflect.Type;
import java.util.Set;
import java.util.UUID;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.jetbrains.annotations.NotNullByDefault;

@Getter
@RequiredArgsConstructor
@NotNullByDefault
public final class PlayerTradeStartRequest extends ProxyBoundRequest<UUID> {
    private final Set<ProtocolPlayerTradeInfo> playerTradeInfo;

    @Override
    public Type getResponseType() {
        return UUID.class;
    }
}
