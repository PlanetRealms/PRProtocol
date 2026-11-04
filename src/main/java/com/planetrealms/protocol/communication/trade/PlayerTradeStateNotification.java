package com.planetrealms.protocol.communication.trade;

import com.planetrealms.protocol.communication.BackendBoundEvent;
import com.planetrealms.protocol.trade.ProtocolTradeSnapshot;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.jetbrains.annotations.NotNullByDefault;

@Getter
@RequiredArgsConstructor
@NotNullByDefault
public final class PlayerTradeStateNotification extends BackendBoundEvent {
    private final ProtocolTradeSnapshot snapshot;
}
