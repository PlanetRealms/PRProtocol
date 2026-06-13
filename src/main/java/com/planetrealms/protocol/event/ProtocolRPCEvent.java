package com.planetrealms.protocol.event;

import com.planetrealms.event.impl.rabbitmq.rpc.RPCEvent;
import lombok.Getter;

/**
 * The base class for all protocol events.
 * <p>
 * upstream events go to proxy
 * downstream events go to backends
 */
@Getter
public abstract class ProtocolRPCEvent<R> extends ProtocolEvent implements RPCEvent<R> {

}
