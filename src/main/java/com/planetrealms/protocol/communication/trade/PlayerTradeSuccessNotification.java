package com.planetrealms.protocol.communication.trade;

import com.planetrealms.protocol.communication.BackendBoundEvent;
import com.planetrealms.protocol.trade.ProtocolTradeSnapshot;
import java.util.UUID;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.jetbrains.annotations.NotNullByDefault;

@Getter
@RequiredArgsConstructor
@NotNullByDefault
public final class PlayerTradeSuccessNotification extends BackendBoundEvent {
    private final UUID tradeId;
    private final UUID playerId;
    private final ProtocolTradeSnapshot snapshot;
}
