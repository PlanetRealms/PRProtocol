package com.planetrealms.protocol.communication;

/**
 * A one-way communication. The sender cannot expect an RPC response.
 */
public abstract sealed class Notification extends PRCommunication
    permits RemoteEvent, ProxyBoundEvent, BackendBoundEvent {
}
