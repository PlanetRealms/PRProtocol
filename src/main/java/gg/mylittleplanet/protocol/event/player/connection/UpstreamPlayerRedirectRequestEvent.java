package gg.mylittleplanet.protocol.event.player.connection;

import gg.mylittleplanet.protocol.event.ProtocolPlayerEvent;
import gg.mylittleplanet.protocol.server.ProtocolServerType;
import lombok.Getter;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;

@Getter
public class UpstreamPlayerRedirectRequestEvent extends ProtocolPlayerEvent {
    private final @NotNull ProtocolServerType serverRedirectType;
    private final boolean sendToServer;

    public UpstreamPlayerRedirectRequestEvent(@NotNull UUID playerId,
                                              @NotNull ProtocolServerType serverRedirectType,
                                              boolean sendToServer) {
        super(playerId);
        this.serverRedirectType = serverRedirectType;
        this.sendToServer = sendToServer;
    }
}
