package com.planetrealms.protocol.event.auction;

import com.planetrealms.protocol.event.ProtocolRPCEvent;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

import java.lang.reflect.Type;
import com.planetrealms.protocol.auction.ProtocolAuctionItem;
import org.jetbrains.annotations.NotNullByDefault;

@Getter
@RequiredArgsConstructor
@NotNullByDefault
public class UpstreamAuctionListingCreateEvent extends ProtocolRPCEvent<Boolean> {
    private final ProtocolAuctionItem item;

    @Override
    public Type getResponseType() {
        return Boolean.class;
    }
}
