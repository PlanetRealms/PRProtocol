package gg.mylittleplanet.protocol.server;

import org.jetbrains.annotations.NotNull;

import static gg.mylittleplanet.protocol.MLPProtocol.INSTANCE;

public record ProtocolServerData(@NotNull String serverId,
                                 @NotNull ProtocolServerType serverType) {

    public static @NotNull ProtocolServerData build() {
        return new ProtocolServerData(INSTANCE.getServerId(), INSTANCE.getServerType());
    }
}
