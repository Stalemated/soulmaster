package com.stalemated.soulmaster.config;

import com.stalemated.lib.config.SLibConfig;
import com.stalemated.lib.config.SyncedConfigManager;
import com.stalemated.lib.util.io.PathUtils;
import com.stalemated.soulmaster.Soulmaster;
import com.stalemated.soulmaster.effects.Effects;

public final class SoulmasterConfigRegistry {
    public static final SyncedConfigManager<SoulmasterConfig> CONFIG = SLibConfig.synced(Soulmaster.MOD_ID, SoulmasterConfig.class)
            .configPath(PathUtils.buildPath("soulmaster", "soulmaster.json"))
            .onChange(Effects::applyConfig)
            .build();

    private SoulmasterConfigRegistry() {
    }

    public static void register() {
        CONFIG.register();
    }
}
