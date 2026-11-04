package com.planetrealms.protocol.communication.player.connection;

import com.planetrealms.protocol.communication.BackendBoundRequest;
import java.lang.reflect.Type;
import java.util.UUID;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.jetbrains.annotations.NotNullByDefault;

@Getter
@RequiredArgsConstructor
@NotNullByDefault
public final class PlayerUnloadRequest extends BackendBoundRequest<PlayerUnloadResult> {
    private final UUID playerId;
    private final boolean switchingServers;

    @Override
    public Type getResponseType() {
        return PlayerUnloadResult.class;
    }
}
