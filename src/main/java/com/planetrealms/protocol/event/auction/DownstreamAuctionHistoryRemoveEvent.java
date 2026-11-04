package com.planetrealms.protocol.event.auction;

import com.planetrealms.protocol.event.BackendBoundEvent;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.jetbrains.annotations.NotNull;
import java.util.UUID;

@Getter
@RequiredArgsConstructor
public class DownstreamAuctionHistoryRemoveEvent extends BackendBoundEvent {
    private final @NotNull UUID auctionId;

}
