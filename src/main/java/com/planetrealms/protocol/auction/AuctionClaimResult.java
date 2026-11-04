package com.planetrealms.protocol.auction;

import org.jetbrains.annotations.NotNull;

import java.util.List;
import java.util.UUID;

/** IDs that were successfully and atomically claimed by the proxy. */
public record AuctionClaimResult(@NotNull List<UUID> claimedIds) {
}
