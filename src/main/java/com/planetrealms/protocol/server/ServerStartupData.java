package com.planetrealms.protocol.server;

import com.planetrealms.protocol.auction.ProtocolAuctionHistoryItem;
import com.planetrealms.protocol.auction.ProtocolAuctionItem;
import org.jetbrains.annotations.NotNullByDefault;

import java.util.List;

/**
 * Shared startup snapshot container. Additional server-wide data can be appended here
 * without introducing a separate startup request for each feature.
 */
@NotNullByDefault
public record ServerStartupData(
        boolean accepted,
        List<ProtocolAuctionItem> auctionItems,
        List<ProtocolAuctionHistoryItem> auctionHistory
) {
}
