package gg.mylittleplanet.protocol.server;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Getter
public enum ProtocolServerType {
    PROXY(false, false),
    LOBBY(false, true),
    PLANETS(true, false),
    NETHER(false, true);

    private final boolean hostMode;
    private final boolean teleportToSpawn;
}
