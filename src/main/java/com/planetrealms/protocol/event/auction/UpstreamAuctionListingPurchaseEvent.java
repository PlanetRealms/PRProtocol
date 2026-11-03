package com.planetrealms.protocol.event.auction;

import com.planetrealms.protocol.event.ProtocolRPCEvent;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.jetbrains.annotations.NotNullByDefault;

import java.lang.reflect.Type;
import java.util.UUID;

@Getter
@RequiredArgsConstructor
@NotNullByDefault
public class UpstreamAuctionListingPurchaseEvent extends ProtocolRPCEvent<Boolean> {
    private final UUID auctionId;
    private final UUID buyerId;

    @Override
    public Type getResponseType() {
        return Boolean.class;
    }
}
