package com.planetrealms.protocol.communication;

import com.google.gson.Gson;
import com.planetrealms.protocol.PRProtocol;
import com.planetrealms.protocol.communication.server.ServerPingNotification;
import com.planetrealms.protocol.communication.server.ServerPingResponseNotification;
import com.planetrealms.protocol.server.ProtocolServerType;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

class PRCommunicationSerializationTest {
    private final Gson gson = new Gson();
    private PRProtocol previousContext;

    @BeforeEach
    void rememberContext() {
        this.previousContext = PRProtocol.INSTANCE;
    }

    @AfterEach
    void restoreContext() {
        PRProtocol.INSTANCE = this.previousContext;
    }

    @Test
    void backendCanDeserializeProxyPingBeforeOriginIsValidated() {
        PRProtocol.INSTANCE = new PRProtocol(null, "lobby-1", ProtocolServerType.LOBBY);

        final ServerPingNotification notification = gson.fromJson(
                """
                {
                  "originInstanceId": "proxy",
                  "originServerType": "PROXY"
                }
                """,
                ServerPingNotification.class
        );

        assertNotNull(notification);
        assertEquals("proxy", notification.getOriginInstanceId());
        assertEquals(ProtocolServerType.PROXY, notification.getOriginServerType());
        assertDoesNotThrow(notification::validateOrigin);
    }

    @Test
    void proxyCanDeserializeBackendPingResponseBeforeOriginIsValidated() {
        PRProtocol.INSTANCE = new PRProtocol(null, "proxy", ProtocolServerType.PROXY);

        final ServerPingResponseNotification response = gson.fromJson(
                """
                {
                  "originInstanceId": "lobby-1",
                  "originServerType": "LOBBY"
                }
                """,
                ServerPingResponseNotification.class
        );

        assertNotNull(response);
        assertEquals("lobby-1", response.getOriginInstanceId());
        assertEquals(ProtocolServerType.LOBBY, response.getOriginServerType());
        assertDoesNotThrow(response::validateOrigin);
    }

    @Test
    void invalidOriginIsStillRejectedAfterDeserialization() {
        PRProtocol.INSTANCE = new PRProtocol(null, "lobby-1", ProtocolServerType.LOBBY);

        final ServerPingNotification spoofed = gson.fromJson(
                """
                {
                  "originInstanceId": "lobby-1",
                  "originServerType": "LOBBY"
                }
                """,
                ServerPingNotification.class
        );

        assertThrows(IllegalArgumentException.class, spoofed::validateOrigin);
    }

    @Test
    void outgoingCommunicationStillRequiresCorrectDirection() {
        PRProtocol.INSTANCE = new PRProtocol(null, "lobby-1", ProtocolServerType.LOBBY);

        assertDoesNotThrow(() -> new ServerPingResponseNotification().validateOrigin());
        assertThrows(
                IllegalArgumentException.class,
                () -> new ServerPingNotification().validateOrigin()
        );
    }
}
