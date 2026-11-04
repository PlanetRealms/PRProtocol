package com.planetrealms.protocol.communication;

/**
 * Backend -> backend request, addressed to exactly one backend.
 */
public abstract non-sealed class ForwardRequest<R> extends Request<R> {
}
