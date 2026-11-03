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
public class UpstreamAuctionExpiredItemClaimEvent extends ProtocolRPCEvent<Boolean> {
    private final UUID auctionId;
    private final UUID sellerId;

    @Override
    public Type getResponseType() {
        return Boolean.class;
    }
}
