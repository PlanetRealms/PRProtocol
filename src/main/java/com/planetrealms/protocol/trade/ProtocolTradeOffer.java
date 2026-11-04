package com.planetrealms.protocol.trade;

import org.jetbrains.annotations.NotNullByDefault;
import java.util.List;
import java.util.UUID;

@NotNullByDefault
public record ProtocolTradeOffer(UUID playerId, List<ProtocolTradeItem> items, long money, boolean accepted) {
}
