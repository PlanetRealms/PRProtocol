package gg.mylittleplanet.protocol.event.player.connection;

import gg.mylittleplanet.protocol.event.ProtocolPlayerRPCEvent;
import lombok.Getter;
import org.jetbrains.annotations.NotNull;

import java.lang.reflect.Type;
import java.util.UUID;

/**
 * Called from proxy to backend when a player needs to be loaded.
 * The response must be a boolean.
 */
@Getter
public class DownstreamPlayerLoadRequestEvent extends ProtocolPlayerRPCEvent<Boolean> {
    private final boolean initialJoin;

    public DownstreamPlayerLoadRequestEvent(@NotNull UUID playerId, boolean initialJoin) {
        super(playerId);
        this.initialJoin = initialJoin;
    }

    @Override
    public @NotNull Type getResponseType() {
        return Boolean.class;
    }
}
