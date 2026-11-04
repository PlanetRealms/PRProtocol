package com.planetrealms.protocol.communication.booster;

import com.planetrealms.protocol.booster.ProtocolBooster;
import com.planetrealms.protocol.communication.ProxyBoundRequest;
import java.lang.reflect.Type;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.jetbrains.annotations.NotNullByDefault;

@Getter
@RequiredArgsConstructor
@NotNullByDefault
public final class GlobalBoosterAddRequest extends ProxyBoundRequest<Boolean> {
    private final ProtocolBooster booster;

    @Override
    public Type getResponseType() {
        return Boolean.class;
    }
}
