package gg.mylittleplanet.protocol.event.trade;

import gg.mylittleplanet.protocol.event.ProtocolEvent;
import gg.mylittleplanet.protocol.event.ProtocolRPCEvent;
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

    @Override
    public @NotNull Type getResponseType() {
        return Boolean.class;
    }
}
