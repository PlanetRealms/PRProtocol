package com.planetrealms.protocol.event.auction;

import com.planetrealms.protocol.event.BackendBoundEvent;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.jetbrains.annotations.NotNull;
import java.util.UUID;

@Getter
@RequiredArgsConstructor
public class DownstreamAuctionListingRemoveEvent extends BackendBoundEvent {
    private final @NotNull UUID auctionId;

}
