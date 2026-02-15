package gg.mylittleplanet.protocol.event.player.connection;

import gg.mylittleplanet.protocol.event.ProtocolRPCEvent;
import lombok.Getter;
import org.jetbrains.annotations.NotNull;

import java.lang.reflect.Type;
import java.util.UUID;

/**
 * Called from proxy to backend when a player needs to be loaded.
 * The response must be a boolean.
 */
@Getter
public class DownstreamPlayerLoadRequestEvent extends ProtocolRPCEvent<Boolean> {
    private final @NotNull UUID playerId;
    private final boolean initialJoin;

    public DownstreamPlayerLoadRequestEvent(@NotNull UUID playerId, boolean initialJoin) {
        this.playerId = playerId;
        this.initialJoin = initialJoin;
    }

    @Override
    public @NotNull Type getResponseType() {
        return Boolean.class;
    }
}
