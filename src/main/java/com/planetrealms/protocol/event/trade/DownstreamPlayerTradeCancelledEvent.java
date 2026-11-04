package com.planetrealms.protocol.event.trade;

import com.planetrealms.protocol.event.BackendBoundEvent;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.jetbrains.annotations.NotNull;
import java.util.UUID;

@Getter
@RequiredArgsConstructor
public class DownstreamPlayerTradeCancelledEvent extends BackendBoundEvent {
    private final @NotNull UUID tradeId;
    private final @NotNull UUID cancelledBy;
}
