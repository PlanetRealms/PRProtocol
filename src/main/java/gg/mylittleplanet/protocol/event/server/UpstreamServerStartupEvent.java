package gg.mylittleplanet.protocol.event.server;

import gg.mylittleplanet.protocol.event.ProtocolRPCEvent;
import gg.mylittleplanet.protocol.server.ProtocolServerData;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.jetbrains.annotations.NotNull;

import java.lang.reflect.Type;

/**
 * This event is sent from the backends to the proxy when a server is starting.
 * Returns a boolean from the proxy to indicate successful reception.
 */
@RequiredArgsConstructor
@Getter
public class UpstreamServerStartupEvent extends ProtocolRPCEvent<Boolean> {
    private final @NotNull ProtocolServerData serverData;

    @Override
    public @NotNull Type getResponseType() {
        return Boolean.class;
    }
}
