package gg.mylittleplanet.protocol.event.player.connection;

import gg.mylittleplanet.protocol.event.ProtocolRPCEvent;
import gg.mylittleplanet.protocol.server.ProtocolServerType;
import lombok.Getter;
import org.jetbrains.annotations.NotNull;

import java.lang.reflect.Type;
import java.util.UUID;

@Getter
public class UpstreamPlayerRedirectRequestEvent extends ProtocolRPCEvent<String> {
    private final @NotNull UUID playerId;
    private final @NotNull ProtocolServerType serverRedirectType;
    private final boolean sendToServer;

    public UpstreamPlayerRedirectRequestEvent(@NotNull UUID playerId,
                                              @NotNull ProtocolServerType serverRedirectType,
                                              boolean sendToServer) {
        this.playerId = playerId;
        this.serverRedirectType = serverRedirectType;
        this.sendToServer = sendToServer;
    }

    @Override
    public @NotNull Type getResponseType() {
        return String.class;
    }
}