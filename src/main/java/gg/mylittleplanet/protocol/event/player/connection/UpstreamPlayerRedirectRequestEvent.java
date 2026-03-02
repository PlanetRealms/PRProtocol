package gg.mylittleplanet.protocol.event.player.connection;

import gg.mylittleplanet.protocol.event.ProtocolPlayerRPCEvent;
import gg.mylittleplanet.protocol.server.ProtocolServerType;
import lombok.Getter;
import org.jetbrains.annotations.NotNull;

import java.lang.reflect.Type;
import java.util.UUID;

@Getter
public class UpstreamPlayerRedirectRequestEvent extends ProtocolPlayerRPCEvent<String> {
    private final @NotNull ProtocolServerType serverRedirectType;
    private final boolean sendToServer;

    public UpstreamPlayerRedirectRequestEvent(@NotNull UUID playerId,
                                              @NotNull ProtocolServerType serverRedirectType,
                                              boolean sendToServer) {
        super(playerId);
        this.serverRedirectType = serverRedirectType;
        this.sendToServer = sendToServer;
    }

    @Override
    public @NotNull Type getResponseType() {
        return String.class;
    }
}