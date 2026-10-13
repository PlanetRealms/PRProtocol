package com.planetrealms.protocol;

import com.planetrealms.commons.logger.DebugLogger;
import com.planetrealms.protocol.server.ProtocolServerType;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.jetbrains.annotations.NotNull;

@Getter
@RequiredArgsConstructor
public final class PRProtocol {
    public static PRProtocol INSTANCE;
    public static final String PROXY_SERVER_ID = "proxy";

    private final DebugLogger debugLogger;
    private final @NotNull String serverId;
    private final @NotNull ProtocolServerType serverType;

    public static PRProtocol init(@NotNull PRProtocol instance) {
        if (INSTANCE != null)
            throw new IllegalStateException("PRProtocol is already initialized");
        INSTANCE = instance;
        return INSTANCE;
    }
}
