package com.planetrealms.protocol.communication.ai;

import com.planetrealms.protocol.ai.chat.ProtocolAiChatUsageData;
import com.planetrealms.protocol.communication.BackendBoundRequest;
import java.lang.reflect.Type;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.jetbrains.annotations.NotNullByDefault;

/** Retrieve AI chat usage statistics from a backend. */
@Getter
@RequiredArgsConstructor
@NotNullByDefault
public final class AiChatUsageRequest extends BackendBoundRequest<ProtocolAiChatUsageData> {

    @Override
    public Type getResponseType() {
        return ProtocolAiChatUsageData.class;
    }
}
