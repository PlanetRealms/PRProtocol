package com.planetrealms.protocol.data;

import org.jetbrains.annotations.NotNullByDefault;

@NotNullByDefault
public interface ProtocolConvertible<P> {
    P toProtocol();
}
