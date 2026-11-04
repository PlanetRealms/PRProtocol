package com.planetrealms.protocol.communication;

/** One-way delivery. A notification handler does not return an RPC result. */
@FunctionalInterface
public interface NotificationHandler<E extends Notification> {
    void handle(E notification);
}
