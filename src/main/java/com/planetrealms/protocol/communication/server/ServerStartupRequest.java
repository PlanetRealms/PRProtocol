package com.planetrealms.protocol.communication.server;

import com.planetrealms.protocol.communication.ProxyBoundRequest;
import com.planetrealms.protocol.server.ProtocolServerData;
import com.planetrealms.protocol.server.ServerStartupData;
import java.lang.reflect.Type;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.jetbrains.annotations.NotNullByDefault;

@Getter
@RequiredArgsConstructor
@NotNullByDefault
public final class ServerStartupRequest extends ProxyBoundRequest<ServerStartupData> {
    private final ProtocolServerData serverData;

    @Override
    public Type getResponseType() {
        return ServerStartupData.class;
    }
}
