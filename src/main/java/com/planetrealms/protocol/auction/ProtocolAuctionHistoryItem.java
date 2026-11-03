package com.planetrealms.protocol.auction;

import org.jetbrains.annotations.NotNull;

import java.util.UUID;

public record ProtocolAuctionHistoryItem(
        @NotNull UUID auctionId,
        @NotNull UUID sellerId,
        @NotNull UUID buyerId,
        long price,
        @NotNull String itemNbt,
        long soldTimestamp
) {
}
