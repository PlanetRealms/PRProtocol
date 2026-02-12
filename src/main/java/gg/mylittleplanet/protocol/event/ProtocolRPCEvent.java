package gg.mylittleplanet.protocol.event;

import gg.mylittleplanet.event.impl.rabbitmq.rpc.RPCEvent;
import gg.mylittleplanet.protocol.server.ProtocolServerType;
import lombok.Getter;
import org.jetbrains.annotations.NotNull;

import static gg.mylittleplanet.protocol.MLPProtocol.INSTANCE;

/**
 * The base class for all protocol events.
 * <p>
 * upstream events go to proxy
 * downstream events go to backends
 */
@Getter
public abstract class ProtocolRPCEvent<R> implements RPCEvent<R> {
    private final @NotNull String originServerId = INSTANCE.getServerId();
    private final @NotNull ProtocolServerType originServerType = INSTANCE.getServerType();
}
