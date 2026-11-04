package com.planetrealms.protocol.communication.auction;

import com.planetrealms.protocol.auction.ProtocolAuctionItem;
import com.planetrealms.protocol.communication.ProxyBoundRequest;
import java.lang.reflect.Type;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.jetbrains.annotations.NotNullByDefault;

@Getter
@RequiredArgsConstructor
@NotNullByDefault
public final class AuctionListingCreateRequest extends ProxyBoundRequest<Boolean> {
    private final ProtocolAuctionItem item;

    @Override
    public Type getResponseType() {
        return Boolean.class;
    }
}
