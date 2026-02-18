package gg.mylittleplanet.protocol.trade;

import org.jetbrains.annotations.NotNull;

import java.util.UUID;


public record ProtocolPlayerTradeInfo(@NotNull UUID playerId,
                                      @NotNull String playerName,
                                      @NotNull String playerServer) {
}