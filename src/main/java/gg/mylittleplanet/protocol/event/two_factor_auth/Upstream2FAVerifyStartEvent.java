package gg.mylittleplanet.protocol.event.two_factor_auth;

import gg.mylittleplanet.protocol.event.ProtocolEvent;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;

/**
 * Event sent to the proxy when a player starts the 2FA setup process.
 * This can be used to block certain actions on the proxy while the player is setting up 2FA.
 */
@RequiredArgsConstructor
@Getter
public class Upstream2FAVerifyStartEvent extends ProtocolEvent {
    private final @NotNull UUID playerId;
}
