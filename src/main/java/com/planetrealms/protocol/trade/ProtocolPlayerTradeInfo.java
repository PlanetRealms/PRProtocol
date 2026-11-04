package com.planetrealms.protocol.trade;

import org.jetbrains.annotations.NotNullByDefault;

import java.util.UUID;

@NotNullByDefault
public record ProtocolPlayerTradeInfo(
    UUID playerId,
    String playerName,
    String playerServer
) {
}
