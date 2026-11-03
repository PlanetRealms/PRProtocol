package com.planetrealms.protocol.event.trade;

import com.planetrealms.protocol.event.ProtocolEvent;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.jetbrains.annotations.NotNull;
import java.util.UUID;

@Getter
@RequiredArgsConstructor
public class DownstreamPlayerTradeCancelledEvent extends ProtocolEvent {
    private final @NotNull UUID tradeId;
    private final @NotNull UUID cancelledBy;
}
