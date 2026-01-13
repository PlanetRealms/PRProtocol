package gg.mylittleplanet.protocol.event.server;

import gg.mylittleplanet.protocol.event.ProtocolEvent;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.jetbrains.annotations.NotNull;

import java.util.Set;
import java.util.UUID;

/**
 * This event is sent from the backends to the proxy when a server is shutting down.
 */
@RequiredArgsConstructor
@Getter
public class UpstreamServerShutdownEvent extends ProtocolEvent {
    private final @NotNull Set<@NotNull UUID> players;
}
