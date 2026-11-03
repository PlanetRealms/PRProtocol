package com.planetrealms.protocol.event.trade;

import com.planetrealms.protocol.event.ProtocolEvent;
import com.planetrealms.protocol.trade.ProtocolTradeSnapshot;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.jetbrains.annotations.NotNull;

@Getter
@RequiredArgsConstructor
public class DownstreamPlayerTradeStateEvent extends ProtocolEvent {
    private final @NotNull ProtocolTradeSnapshot snapshot;
}
