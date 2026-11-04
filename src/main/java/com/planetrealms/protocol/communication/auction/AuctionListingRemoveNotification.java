package com.planetrealms.protocol.communication.auction;

import com.planetrealms.protocol.communication.BackendBoundEvent;
import java.util.UUID;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.jetbrains.annotations.NotNullByDefault;

@Getter
@RequiredArgsConstructor
@NotNullByDefault
public final class AuctionListingRemoveNotification extends BackendBoundEvent {
    private final UUID auctionId;
}
