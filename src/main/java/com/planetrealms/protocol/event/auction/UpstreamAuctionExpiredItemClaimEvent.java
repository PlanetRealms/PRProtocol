package com.planetrealms.protocol.event.auction;

import com.planetrealms.protocol.event.ProtocolRPCEvent;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.jetbrains.annotations.NotNull;

import java.lang.reflect.Type;
import java.util.UUID;

@Getter
@RequiredArgsConstructor
public class UpstreamAuctionExpiredItemClaimEvent extends ProtocolRPCEvent<Boolean> {
    private final @NotNull UUID auctionId;
    private final @NotNull UUID sellerId;

    @Override
    public @NotNull Type getResponseType() {
        return Boolean.class;
    }
}
