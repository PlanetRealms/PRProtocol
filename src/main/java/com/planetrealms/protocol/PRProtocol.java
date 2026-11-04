package com.planetrealms.protocol;

import com.planetrealms.commons.logger.DebugLogger;
import com.planetrealms.protocol.server.ProtocolServerType;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.jetbrains.annotations.NotNullByDefault;
import org.jetbrains.annotations.UnknownNullability;

@Getter
@RequiredArgsConstructor
@NotNullByDefault
public final class PRProtocol {
    @UnknownNullability
    public static PRProtocol INSTANCE;
    public static final String PROXY_SERVER_ID = "proxy";

    private final DebugLogger debugLogger;
    private final String serverId;
    private final ProtocolServerType serverType;

    public static PRProtocol init(PRProtocol instance) {
        if (INSTANCE != null)
            throw new IllegalStateException("PRProtocol is already initialized");
        INSTANCE = instance;
        return INSTANCE;
    }
}
