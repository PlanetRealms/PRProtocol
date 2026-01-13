package gg.mylittleplanet.protocol.event.player.connection;

import com.mongodb.connection.ServerType;
import gg.mylittleplanet.protocol.event.ProtocolPlayerEvent;
import lombok.Getter;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;

@Getter
public class UpstreamPlayerRedirectRequestEvent extends ProtocolPlayerEvent {
    private final @NotNull ServerType serverRedirectType;
    private final boolean sendToServer;

    public UpstreamPlayerRedirectRequestEvent(@NotNull UUID playerId,
                                              @NotNull ServerType serverRedirectType,
                                              boolean sendToServer) {
        super(playerId);
        this.serverRedirectType = serverRedirectType;
        this.sendToServer = sendToServer;
    }
}
