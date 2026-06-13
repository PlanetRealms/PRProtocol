package com.planetrealms.protocol.sound;

import com.google.common.reflect.TypeToken;
import com.google.gson.Gson;
import com.planetrealms.commons.data.DataSavingManager;
import com.planetrealms.commons.data.SavingDataMapManager;
import com.planetrealms.commons.file.FileLoader;
import org.jetbrains.annotations.NotNull;

import java.io.File;
import java.util.Map;

public class PRSounds extends SavingDataMapManager<String, PRSound> {

    public PRSounds(@NotNull FileLoader fileLoader,
                     @NotNull File soundFile,
                     @NotNull DataSavingManager dataSavingManager,
                     @NotNull Gson gson) {
        super(
                fileLoader,
                dataSavingManager,
                gson,
                soundFile,
                new TypeToken<Map<String, PRSound>>() {}.getType(),
                true
        );
    }

    @Override
    public @NotNull PRSound get(@NotNull String key) {
        return super.getOrThrow(key, () -> new NullPointerException("Sound with key " + key + " not found"));
    }
}