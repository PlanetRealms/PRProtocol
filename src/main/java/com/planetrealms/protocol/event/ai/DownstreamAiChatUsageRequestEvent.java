package com.planetrealms.protocol.event.ai;

import com.planetrealms.protocol.ai.chat.ProtocolAiChatUsageData;
import com.planetrealms.protocol.event.ProtocolRPCEvent;
import org.jetbrains.annotations.NotNull;

import java.lang.reflect.Type;

/**
 * Requests runtime AI chat filter usage statistics from a backend server.
 */
public class DownstreamAiChatUsageRequestEvent extends ProtocolRPCEvent<ProtocolAiChatUsageData> {

    @Override
    public @NotNull Type getResponseType() {
        return ProtocolAiChatUsageData.class;
    }
}
