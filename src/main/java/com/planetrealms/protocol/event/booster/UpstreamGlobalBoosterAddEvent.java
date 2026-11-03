package com.planetrealms.protocol.event.booster;

import com.planetrealms.protocol.booster.ProtocolBooster;
import com.planetrealms.protocol.event.ProtocolRPCEvent;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.jetbrains.annotations.NotNullByDefault;

import java.lang.reflect.Type;

@Getter
@RequiredArgsConstructor
@NotNullByDefault
public class UpstreamGlobalBoosterAddEvent extends ProtocolRPCEvent<Boolean> {
    private final ProtocolBooster booster;

    @Override
    public Type getResponseType() {
        return Boolean.class;
    }
}
