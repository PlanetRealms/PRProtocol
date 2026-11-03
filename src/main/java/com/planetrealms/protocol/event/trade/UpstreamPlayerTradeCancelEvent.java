package com.planetrealms.protocol.event.trade;

import com.planetrealms.protocol.event.ProtocolRPCEvent;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.jetbrains.annotations.NotNull;

import java.lang.reflect.Type;
import java.util.UUID;

/**
 * Notifies the proxy that the trade was canceled by a player.
 */
@RequiredArgsConstructor
@Getter
public class UpstreamPlayerTradeCancelEvent extends ProtocolRPCEvent<Boolean> {
    private final @NotNull UUID tradeId;
    private final @NotNull UUID playerId;

    @Override
    public @NotNull Type getResponseType() {
        return Boolean.class;
    }
}
