package com.planetrealms.protocol.event.auction;

import com.planetrealms.protocol.event.BackendBoundEvent;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.jetbrains.annotations.NotNull;
import com.planetrealms.protocol.auction.ProtocolAuctionItem;

@Getter
@RequiredArgsConstructor
public class DownstreamAuctionListingUpsertEvent extends BackendBoundEvent {
    private final @NotNull ProtocolAuctionItem item;

}
