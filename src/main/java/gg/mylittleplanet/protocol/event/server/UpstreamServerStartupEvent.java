package gg.mylittleplanet.protocol.event.server;

import gg.mylittleplanet.protocol.event.ProtocolEvent;
import gg.mylittleplanet.protocol.server.ProtocolServerData;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.jetbrains.annotations.NotNull;

/**
 * This event is sent from the backends to the proxy when a server is starting.
 */
@RequiredArgsConstructor
@Getter
public class UpstreamServerStartupEvent extends ProtocolEvent {
    private final @NotNull ProtocolServerData serverData;
}
