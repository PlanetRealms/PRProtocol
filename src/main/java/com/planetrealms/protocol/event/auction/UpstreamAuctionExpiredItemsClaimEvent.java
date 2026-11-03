package com.planetrealms.protocol.event.auction;

import com.planetrealms.protocol.auction.AuctionClaimResult;
import com.planetrealms.protocol.event.ProtocolRPCEvent;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.jetbrains.annotations.NotNullByDefault;

import java.lang.reflect.Type;
import java.util.List;
import java.util.UUID;

/** One request to claim multiple expired auctions owned by the same seller. */
@Getter
@RequiredArgsConstructor
@NotNullByDefault
public class UpstreamAuctionExpiredItemsClaimEvent extends ProtocolRPCEvent<AuctionClaimResult> {
    private final UUID sellerId;
    private final List<UUID> auctionIds;

    @Override
    public Type getResponseType() {
        return AuctionClaimResult.class;
    }
}
