package com.planetrealms.protocol.communication.planet;

import com.planetrealms.protocol.communication.BackendBoundRequest;
import java.lang.reflect.Type;
import java.util.UUID;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.jetbrains.annotations.NotNullByDefault;
import org.jetbrains.annotations.Nullable;

/** Load a planet on a backend and return the load data. */
@Getter
@RequiredArgsConstructor
@NotNullByDefault
public final class PlanetLoadRequest extends BackendBoundRequest<PlanetLoadResult> {
    private final UUID planetId;
    private final @Nullable UUID loader;

    @Override
    public Type getResponseType() {
        return PlanetLoadResult.class;
    }
}
