package com.planetrealms.protocol.gson;

import com.google.gson.GsonBuilder;
import com.planetrealms.commons.json.AbstractGsonFactory;
import com.planetrealms.protocol.annotation.reflection.PRAnnotationsReflection;
import org.jetbrains.annotations.NotNull;

public class GsonFactory extends AbstractGsonFactory {

    @Override
    public @NotNull GsonBuilder newBuilder() {
        return super.newBuilder();
    }

    public @NotNull GsonBuilder withAnnotations(@NotNull ClassLoader classLoader, @NotNull String packageName) {
        final GsonBuilder builder = this.newBuilder();
        PRAnnotationsReflection.registerGsonAdapters(classLoader, packageName, builder);
        return builder;
    }
}
