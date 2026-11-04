package com.planetrealms.protocol.communication.auction;

import com.planetrealms.protocol.auction.ProtocolAuctionHistoryItem;
import com.planetrealms.protocol.communication.BackendBoundEvent;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.jetbrains.annotations.NotNullByDefault;

@Getter
@RequiredArgsConstructor
@NotNullByDefault
public final class AuctionHistoryUpsertNotification extends BackendBoundEvent {
    private final ProtocolAuctionHistoryItem item;
}
