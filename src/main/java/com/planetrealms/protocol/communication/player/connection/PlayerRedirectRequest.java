package com.planetrealms.protocol.communication.player.connection;

import com.planetrealms.protocol.communication.ProxyBoundRequest;
import com.planetrealms.protocol.server.ProtocolServerType;
import java.lang.reflect.Type;
import java.util.UUID;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.jetbrains.annotations.NotNullByDefault;

@Getter
@RequiredArgsConstructor
@NotNullByDefault
public final class PlayerRedirectRequest extends ProxyBoundRequest<String> {
    private final UUID playerId;
    private final ProtocolServerType serverRedirectType;
    private final boolean sendToServer;

    @Override
    public Type getResponseType() {
        return String.class;
    }
}
