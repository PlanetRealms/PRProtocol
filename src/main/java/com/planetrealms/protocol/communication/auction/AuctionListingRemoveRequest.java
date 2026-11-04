package com.planetrealms.protocol.communication.auction;

import com.planetrealms.protocol.communication.ProxyBoundRequest;
import java.lang.reflect.Type;
import java.util.UUID;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.jetbrains.annotations.NotNullByDefault;

@Getter
@RequiredArgsConstructor
@NotNullByDefault
public final class AuctionListingRemoveRequest extends ProxyBoundRequest<Boolean> {
    private final UUID auctionId;
    private final UUID sellerId;

    @Override
    public Type getResponseType() {
        return Boolean.class;
    }
}
