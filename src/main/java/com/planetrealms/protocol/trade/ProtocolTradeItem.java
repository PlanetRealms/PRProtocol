package com.planetrealms.protocol.trade;

import org.jetbrains.annotations.NotNullByDefault;
import java.util.UUID;

/** Bukkit-free escrow item advertised to the authoritative trade session. */
@NotNullByDefault
public record ProtocolTradeItem(UUID itemId, String itemNbt) {
}
