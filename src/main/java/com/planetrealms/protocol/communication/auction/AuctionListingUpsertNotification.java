package com.planetrealms.protocol.communication.auction;

import com.planetrealms.protocol.auction.ProtocolAuctionItem;
import com.planetrealms.protocol.communication.BackendBoundEvent;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.jetbrains.annotations.NotNullByDefault;

@Getter
@RequiredArgsConstructor
@NotNullByDefault
public final class AuctionListingUpsertNotification extends BackendBoundEvent {
    private final ProtocolAuctionItem item;
}
