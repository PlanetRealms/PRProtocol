package com.planetrealms.protocol.server;

import com.planetrealms.protocol.auction.ProtocolAuctionHistoryItem;
import com.planetrealms.protocol.auction.ProtocolAuctionItem;
import org.jetbrains.annotations.NotNull;

import java.util.List;

/**
 * Shared startup snapshot container. Additional server-wide data can be appended here
 * without introducing a separate startup request for each feature.
 */
public record ServerStartupData(
        boolean accepted,
        @NotNull List<ProtocolAuctionItem> auctionItems,
        @NotNull List<ProtocolAuctionHistoryItem> auctionHistory
) {
}
