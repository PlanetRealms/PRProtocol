package gg.mylittleplanet.protocol;

import gg.mylittleplanet.commons.logger.DebugLogger;
import gg.mylittleplanet.protocol.server.ProtocolServerType;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.jetbrains.annotations.NotNull;

@Getter
@RequiredArgsConstructor
public final class MLPProtocol {
    public static MLPProtocol INSTANCE;
    public static final String PROXY_SEVER_ID = "proxy";

    private final DebugLogger debugLogger;
    private final @NotNull String serverId;
    private final @NotNull ProtocolServerType serverType;

    public static MLPProtocol init(@NotNull MLPProtocol instance) {
        if (INSTANCE != null)
            throw new IllegalStateException("MLPProtocol is already initialized");
        INSTANCE = instance;
        return INSTANCE;
    }
}