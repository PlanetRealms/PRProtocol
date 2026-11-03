package com.planetrealms.protocol.event.auction;

import com.planetrealms.protocol.event.ProtocolEvent;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.jetbrains.annotations.NotNull;
import java.util.UUID;

@Getter
@RequiredArgsConstructor
public class DownstreamAuctionListingRemoveEvent extends ProtocolEvent {
    private final @NotNull UUID auctionId;

}
