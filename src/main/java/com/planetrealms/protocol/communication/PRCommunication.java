package com.planetrealms.protocol.communication;

import com.planetrealms.event.impl.rabbitmq.RabbitMessage;
import com.planetrealms.protocol.PRProtocol;
import com.planetrealms.protocol.server.ProtocolServerType;
import lombok.Getter;
import org.jetbrains.annotations.NotNullByDefault;

import java.util.Objects;

/**
 * A serialized inter-server communication. Not a Bukkit event or a player-facing chat message.
 * <p>
 * The root and its behavior variants are sealed: all concrete communications must choose
 * an allowed direction and explicitly be either notifications or requests.
 */
@NotNullByDefault
@Getter
public abstract sealed class PRCommunication implements RabbitMessage permits Notification, Request {
    private final String originInstanceId;
    private final ProtocolServerType originServerType;

    protected PRCommunication() {
        final PRProtocol context = Objects.requireNonNull(PRProtocol.INSTANCE, "PRProtocol is not initialized");
        this.originInstanceId = context.getServerId();
        this.originServerType = context.getServerType();
        // Do not validate the origin here. Gson may call this constructor while
        // deserializing a message from a different server, before populating the
        // received origin fields. Validate on the transport send/receive boundary.
    }

    /**
     * Call on both sending and receiving boundaries, after origin fields have
     * been populated. Gson may invoke this constructor before hydrating an
     * incoming message, so validating inside the constructor rejects legitimate
     * messages from the opposite side of the proxy/backend connection.
     */
    public final void validateOrigin() {
        final boolean shouldBeProxy = this instanceof BackendBoundEvent || this instanceof BackendBoundRequest<?>;
        if (this.originInstanceId.isBlank())
            throw new IllegalArgumentException("Communication has no valid origin metadata: " + getClass().getName());

        final boolean isProxy = this.originServerType == ProtocolServerType.PROXY;
        final boolean isProxyInstance = PRProtocol.PROXY_SERVER_ID.equals(this.originInstanceId);
        if (isProxy != isProxyInstance || shouldBeProxy != isProxy) {
            throw new IllegalArgumentException(
                "Invalid communication origin for " + getClass().getSimpleName()
                    + ": " + this.originServerType + " / " + this.originInstanceId
            );
        }
    }
}
