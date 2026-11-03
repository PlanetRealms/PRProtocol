package com.planetrealms.protocol.event.server;

import com.planetrealms.protocol.event.ProtocolRPCEvent;
import com.planetrealms.protocol.server.ProtocolServerData;
import com.planetrealms.protocol.server.ServerStartupData;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.jetbrains.annotations.NotNullByDefault;

import java.lang.reflect.Type;

/**
 * Registers a backend with the proxy and returns its authoritative initial state.
 */
@RequiredArgsConstructor
@Getter
@NotNullByDefault
public class UpstreamServerStartupEvent extends ProtocolRPCEvent<ServerStartupData> {
    private final ProtocolServerData serverData;

    @Override
    public Type getResponseType() {
        return ServerStartupData.class;
    }
}
