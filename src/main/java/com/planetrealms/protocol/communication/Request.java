package com.planetrealms.protocol.communication;

import com.planetrealms.event.impl.rabbitmq.rpc.RPCRequest;

/** A point-to-point communication requiring a typed response. */
public abstract sealed class Request<R> extends PRCommunication implements RPCRequest<R>
        permits ForwardRequest, ProxyBoundRequest, BackendBoundRequest {
}
