package com.planetrealms.protocol.communication;

/**
 * Proxy -> backend request, addressed to exactly one backend.
 */
public abstract non-sealed class BackendBoundRequest<R> extends Request<R> {
}
