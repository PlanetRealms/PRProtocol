package gg.mylittleplanet.protocol.sound;

import com.google.common.reflect.TypeToken;
import com.google.gson.Gson;
import gg.mylittleplanet.commons.data.DataSavingManager;
import gg.mylittleplanet.commons.data.SavingDataMapManager;
import gg.mylittleplanet.commons.file.FileLoader;
import org.jetbrains.annotations.NotNull;

import java.io.File;
import java.util.Map;

public class MLPSounds extends SavingDataMapManager<String, MLPSound> {

    public MLPSounds(@NotNull FileLoader fileLoader,
                     @NotNull File soundFile,
                     @NotNull DataSavingManager dataSavingManager,
                     @NotNull Gson gson) {
        super(
                fileLoader,
                dataSavingManager,
                gson,
                soundFile,
                new TypeToken<Map<String, MLPSound>>() {}.getType(),
                true
        );
    }

    @Override
    public @NotNull MLPSound get(@NotNull String key) {
        return super.getOrThrow(key, () -> new NullPointerException("Sound with key " + key + " not found"));
    }
}