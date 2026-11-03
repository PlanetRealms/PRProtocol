package com.planetrealms.protocol.auction;

import org.jetbrains.annotations.NotNull;

import java.util.UUID;

/**
 * Bukkit-free auction representation. itemNbt is an ItemStackUtils NBT string.
 * Expired listings remain claimable until their expireTimestamp (collection-bin deadline).
 */
public record ProtocolAuctionItem(
        @NotNull UUID auctionId,
        @NotNull UUID sellerId,
        long price,
        @NotNull String itemNbt,
        long expireTimestamp,
        boolean expired
) {
}
