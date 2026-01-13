package gg.mylittleplanet.protocol.server;

import org.jetbrains.annotations.NotNull;

public record ProtocolServerData(@NotNull String serverId,
                                 @NotNull ProtocolServerType serverType) {
}
