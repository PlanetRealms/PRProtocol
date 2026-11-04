package com.planetrealms.protocol.communication;

import com.planetrealms.event.bus.EventBus;
import com.planetrealms.protocol.PRProtocol;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import org.jetbrains.annotations.NotNullByDefault;

/**
 * Package-private validation shared by the two public communicators.
 */
@NoArgsConstructor(access = AccessLevel.PRIVATE)
@NotNullByDefault
final class CommunicationSupport {

    static EventBus<PRCommunication> receiving(
        final Class<? extends Notification> allowedType,
        final EventBus<PRCommunication> delegate
    ) {
        return (communication, order) -> {
            communication.validateOrigin();
            if (!allowedType.isInstance(communication)) {
                throw new IllegalArgumentException(
                    "Unexpected notification type on this exchange: "
                        + communication.getClass().getName() + " (expected " + allowedType.getSimpleName() + ")"
                );
            }
            delegate.post(communication, order);
        };
    }

    static void ensureBackendTarget(final String backendId, final String currentInstanceId) {
        if (backendId.isBlank() || PRProtocol.PROXY_SERVER_ID.equals(backendId))
            throw new IllegalArgumentException("Expected a backend instance ID, received: " + backendId);
        if (backendId.equals(currentInstanceId))
            throw new IllegalArgumentException("Cannot send a targeted communication to this instance: " + backendId);
    }

    static <T extends PRCommunication> T checked(final T communication) {
        communication.validateOrigin();
        return communication;
    }
}
