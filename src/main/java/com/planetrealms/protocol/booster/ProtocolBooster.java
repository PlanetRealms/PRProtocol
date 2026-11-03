package com.planetrealms.protocol.booster;

import com.planetrealms.morphia.annotations.Entity;
import com.planetrealms.morphia.annotations.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.jetbrains.annotations.NotNullByDefault;

import java.util.UUID;

/**
 * Booster shared by backend, proxy and persisted player/planet documents.
 * Retains the legacy field names and no-arg constructor for Morphia.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity(value = "boosters", useDiscriminator = false)
@NotNullByDefault
public class ProtocolBooster {
    @Id
    private UUID uuid;
    private BoosterType type;
    private float multiplier;
    private long startTime;
    private long expireTime;

    public boolean isPermanent() {
        return this.expireTime == -1L;
    }
}
