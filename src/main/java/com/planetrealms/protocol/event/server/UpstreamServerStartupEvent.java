package com.planetrealms.protocol.event.server;

import com.planetrealms.protocol.event.ProtocolRPCEvent;
import com.planetrealms.protocol.server.ProtocolServerData;
import com.planetrealms.protocol.server.ServerStartupData;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.jetbrains.annotations.NotNull;

import java.lang.reflect.Type;

/**
 * Registers a backend with the proxy and returns its authoritative initial state.
 */
@RequiredArgsConstructor
@Getter
public class UpstreamServerStartupEvent extends ProtocolRPCEvent<ServerStartupData> {
    private final @NotNull ProtocolServerData serverData;

    @Override
    public @NotNull Type getResponseType() {
        return ServerStartupData.class;
    }
}
