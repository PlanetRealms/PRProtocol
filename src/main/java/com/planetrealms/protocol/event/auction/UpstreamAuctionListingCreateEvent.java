package com.planetrealms.protocol.event.auction;

import com.planetrealms.protocol.event.ProtocolRPCEvent;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.jetbrains.annotations.NotNull;

import java.lang.reflect.Type;
import com.planetrealms.protocol.auction.ProtocolAuctionItem;

@Getter
@RequiredArgsConstructor
public class UpstreamAuctionListingCreateEvent extends ProtocolRPCEvent<Boolean> {
    private final @NotNull ProtocolAuctionItem item;

    @Override
    public @NotNull Type getResponseType() {
        return Boolean.class;
    }
}
