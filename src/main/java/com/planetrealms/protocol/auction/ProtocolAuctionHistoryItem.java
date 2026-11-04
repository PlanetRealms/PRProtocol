package com.planetrealms.protocol.auction;

import org.jetbrains.annotations.NotNullByDefault;

import java.util.UUID;

@NotNullByDefault
public record ProtocolAuctionHistoryItem(
        UUID auctionId,
        UUID sellerId,
        UUID buyerId,
        long price,
        String itemNbt,
        long soldTimestamp
) {
}
