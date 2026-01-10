package gg.mylittleplanet.protocol;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Getter
public enum ServerType {
    LOBBY(false, true),
    PLANETS(true, false),
    NETHER(false, true);

    private final boolean hostMode;
    private final boolean teleportToSpawn;
}
