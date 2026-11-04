package com.planetrealms.protocol.communication.auction;

import com.planetrealms.protocol.auction.AuctionClaimResult;
import com.planetrealms.protocol.communication.ProxyBoundRequest;
import java.lang.reflect.Type;
import java.util.List;
import java.util.UUID;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.jetbrains.annotations.NotNullByDefault;

@Getter
@RequiredArgsConstructor
@NotNullByDefault
public final class AuctionExpiredItemsClaimRequest extends ProxyBoundRequest<AuctionClaimResult> {
    private final UUID sellerId;
    private final List<UUID> auctionIds;

    @Override
    public Type getResponseType() {
        return AuctionClaimResult.class;
    }
}
