package com.planetrealms.protocol.communication;

import java.util.concurrent.CompletionStage;

/** Receives a typed request and completes with its response directly. */
@FunctionalInterface
public interface RequestHandler<Q extends Request<R>, R> {
    CompletionStage<R> handle(Q request) throws Throwable;
}
