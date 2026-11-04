package com.planetrealms.protocol;

import org.jetbrains.annotations.NotNull;

/** Bridge for local Bukkit/Velocity listeners only. Cross-server communication is registered
 * explicitly through BackendCommunicator or ProxyCommunicator. */
public interface PRProtocolPlatform {

    void registerListener(@NotNull Object listener);
}
