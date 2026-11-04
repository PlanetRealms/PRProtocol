package com.planetrealms.protocol.communication.trade;

import com.planetrealms.protocol.communication.ProxyBoundRequest;
import java.lang.reflect.Type;
import java.util.UUID;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.jetbrains.annotations.NotNullByDefault;

@Getter
@RequiredArgsConstructor
@NotNullByDefault
public final class PlayerTradeCancelRequest extends ProxyBoundRequest<Boolean> {
    private final UUID tradeId;
    private final UUID playerId;

    @Override
    public Type getResponseType() {
        return Boolean.class;
    }
}
