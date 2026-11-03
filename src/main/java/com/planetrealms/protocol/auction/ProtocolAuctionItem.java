package com.planetrealms.protocol.auction;

import org.jetbrains.annotations.NotNullByDefault;

import java.util.UUID;

/**
 * Bukkit-free auction representation. itemNbt is an ItemStackUtils NBT string.
 * Expired listings remain claimable until their expireTimestamp (collection-bin deadline).
 */
@NotNullByDefault
public record ProtocolAuctionItem(
        UUID auctionId,
        UUID sellerId,
        long price,
        String itemNbt,
        long expireTimestamp,
        boolean expired
) {
}
