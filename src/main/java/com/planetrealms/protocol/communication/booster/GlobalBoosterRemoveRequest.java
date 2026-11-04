package com.planetrealms.protocol.communication.booster;

import com.planetrealms.protocol.communication.ProxyBoundRequest;
import java.lang.reflect.Type;
import java.util.UUID;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.jetbrains.annotations.NotNullByDefault;

@Getter
@RequiredArgsConstructor
@NotNullByDefault
public final class GlobalBoosterRemoveRequest extends ProxyBoundRequest<Boolean> {
    private final UUID boosterId;

    @Override
    public Type getResponseType() {
        return Boolean.class;
    }
}
