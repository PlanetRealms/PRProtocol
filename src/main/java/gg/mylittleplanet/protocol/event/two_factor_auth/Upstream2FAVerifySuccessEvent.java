package gg.mylittleplanet.protocol.event.two_factor_auth;

import gg.mylittleplanet.protocol.event.ProtocolEvent;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;

/**
 * Event sent to the proxy when a player successfully verifies their 2FA setup.
 * This can be used to unblock certain actions on the proxy after the player has completed 2FA setup.
 */
@RequiredArgsConstructor
@Getter
public class Upstream2FAVerifySuccessEvent extends ProtocolEvent {
    private final @NotNull UUID playerId;
}
