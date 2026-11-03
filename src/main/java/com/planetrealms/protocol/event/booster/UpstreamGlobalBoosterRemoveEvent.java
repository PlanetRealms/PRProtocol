package com.planetrealms.protocol.event.booster;

import com.planetrealms.protocol.event.ProtocolRPCEvent;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.jetbrains.annotations.NotNullByDefault;

import java.lang.reflect.Type;
import java.util.UUID;

@Getter
@RequiredArgsConstructor
@NotNullByDefault
public class UpstreamGlobalBoosterRemoveEvent extends ProtocolRPCEvent<Boolean> {
    private final UUID boosterId;

    @Override
    public Type getResponseType() {
        return Boolean.class;
    }
}
