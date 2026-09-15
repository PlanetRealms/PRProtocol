package com.planetrealms.protocol.server;

import org.jetbrains.annotations.NotNull;

import static com.planetrealms.protocol.PRProtocol.INSTANCE;

public record ProtocolServerData(@NotNull String serverId,
                                 @NotNull ProtocolServerType serverType) {
    
    public static @NotNull ProtocolServerData build() {
        return new ProtocolServerData(INSTANCE.getServerId(), INSTANCE.getServerType());
    }
}
