package gg.mylittleplanet.protocol.event.trade;

import gg.mylittleplanet.protocol.event.ProtocolRPCEvent;
import gg.mylittleplanet.protocol.trade.ProtocolPlayerTradeInfo;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.jetbrains.annotations.NotNull;

import java.lang.reflect.Type;
import java.util.Set;
import java.util.UUID;

/**
 * Notifies proxy that a trade started, and returns a UUID which is the assigned trade ID.
 */
@Getter
@RequiredArgsConstructor
public class UpstreamPlayerTradeStartEvent extends ProtocolRPCEvent<UUID> {
    private final @NotNull Set<@NotNull ProtocolPlayerTradeInfo> playerTradeInfo;

    @Override
    public @NotNull Type getResponseType() {
        return UUID.class;
    }
}
