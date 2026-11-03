package com.planetrealms.protocol.event.auction;

import com.planetrealms.protocol.event.ProtocolEvent;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.jetbrains.annotations.NotNull;
import com.planetrealms.protocol.auction.ProtocolAuctionItem;

@Getter
@RequiredArgsConstructor
public class DownstreamAuctionListingUpsertEvent extends ProtocolEvent {
    private final @NotNull ProtocolAuctionItem item;

}
