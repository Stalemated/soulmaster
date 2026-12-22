package com.stalemated.soulmaster.config;

import com.stalemated.lib.config.LocalConfigManager;
import com.stalemated.lib.config.SLibConfig;
import com.stalemated.lib.config.io.ConfigLoadFailure;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class SoulmasterConfigLoadTest {
    @TempDir
    Path tempDir;

    @Test
    void aFileWrittenByTinyConfigKeepsItsSixValues() throws IOException {
        Path file = tempDir.resolve("soulmaster.json");
        Files.writeString(file, """
                {
                  "soul_overflow_soul_fuse_multiply": 0.1,
                  "soul_overflow_soul_power_multiply": 0.1,
                  "soul_barq_esna_soul_damage_vulnerability": 0.1,
                  "soul_barq_esna_attack_damage_reduction": 0.1,
                  "soul_barq_esna_critical_chance_bonus": 0.05,
                  "soul_barq_esna_critical_damage_bonus": 0.2
                }""");
        List<ConfigLoadFailure> failures = new ArrayList<>();

        LocalConfigManager<SoulmasterConfig> manager = load(file, failures);
        manager.save();

        assertEquals(List.of(), failures);
        assertEquals(List.of(0.1f, 0.1f, 0.1f, 0.1f, 0.05f, 0.2f), valuesOf(manager.get()));
        assertTrue(Files.readString(file).contains("\"soul_barq_esna_critical_damage_bonus\": 0.2"), Files.readString(file));
    }

    @Test
    void aMissingFileIsCreatedWithTheDefaults() throws IOException {
        Path file = tempDir.resolve("soulmaster").resolve("soulmaster.json");
        List<ConfigLoadFailure> failures = new ArrayList<>();

        LocalConfigManager<SoulmasterConfig> manager = load(file, failures);

        assertEquals(List.of(), failures);
        assertEquals(List.of(0.15f, 0.05f, 0.2f, 0.15f, 0.05f, 0.1f), valuesOf(manager.get()));
        assertTrue(Files.readString(file).contains("\"soul_overflow_soul_fuse_multiply\": 0.15"), Files.readString(file));
    }

    private static LocalConfigManager<SoulmasterConfig> load(Path file, List<ConfigLoadFailure> failures) {
        return SLibConfig.local("soulmaster", SoulmasterConfig.class)
                .configPath(file)
                .onLoadFailed(failures::add)
                .register();
    }

    private static List<Float> valuesOf(SoulmasterConfig config) {
        return List.of(
                config.soul_overflow_soul_fuse_multiply,
                config.soul_overflow_soul_power_multiply,
                config.soul_barq_esna_soul_damage_vulnerability,
                config.soul_barq_esna_attack_damage_reduction,
                config.soul_barq_esna_critical_chance_bonus,
                config.soul_barq_esna_critical_damage_bonus
        );
    }
}
