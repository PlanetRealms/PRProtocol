package gg.mylittleplanet.protocol.gson;

import com.google.gson.GsonBuilder;
import gg.mylittleplanet.commons.json.AbstractGsonFactory;
import gg.mylittleplanet.protocol.annotation.reflection.MLPAnnotationsReflection;
import org.jetbrains.annotations.NotNull;

public class GsonFactory extends AbstractGsonFactory {

    @Override
    public @NotNull GsonBuilder newBuilder() {
        return super.newBuilder();
    }

    public @NotNull GsonBuilder withAnnotations(@NotNull ClassLoader classLoader, @NotNull String packageName) {
        final GsonBuilder builder = this.newBuilder();
        MLPAnnotationsReflection.registerGsonAdapters(classLoader, packageName, builder);
        return builder;
    }
}