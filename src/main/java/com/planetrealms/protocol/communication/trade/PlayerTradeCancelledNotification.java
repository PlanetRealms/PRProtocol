package com.planetrealms.protocol.communication.trade;

import com.planetrealms.protocol.communication.BackendBoundEvent;
import java.util.UUID;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.jetbrains.annotations.NotNullByDefault;

@Getter
@RequiredArgsConstructor
@NotNullByDefault
public final class PlayerTradeCancelledNotification extends BackendBoundEvent {
    private final UUID tradeId;
    private final UUID cancelledBy;
}
