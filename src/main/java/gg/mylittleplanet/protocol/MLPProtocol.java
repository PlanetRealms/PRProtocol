package gg.mylittleplanet.protocol;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.jetbrains.annotations.NotNull;

import java.util.logging.Logger;

@Getter
@RequiredArgsConstructor
public final class MLPProtocol {
    public static MLPProtocol INSTANCE;

    private final Logger logger = Logger.getLogger("MLPProtocol");
    private final @NotNull String serverId;
    private final @NotNull ServerType serverType;

    public static MLPProtocol init(@NotNull MLPProtocol instance) {
        if (INSTANCE != null)
            throw new IllegalStateException("MLPProtocol is already initialized");
        INSTANCE = instance;
        return INSTANCE;
    }
}