package com.stalemated.soulmaster.config;

import com.stalemated.lib.compat.yacl.builder.YaclCategoryBuilder;
import com.stalemated.lib.compat.yacl.builder.YaclScreenBuilder;
import com.stalemated.lib.config.ConfigManager;
import com.stalemated.soulmaster.Soulmaster;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public final class SoulmasterConfigScreen {
    private SoulmasterConfigScreen() {
    }

    public static Screen create(Screen parent) {
        return builder(parent, SoulmasterConfigRegistry.CONFIG).generateScreen();
    }

    static YaclScreenBuilder builder(Screen parent, ConfigManager<SoulmasterConfig> config) {
        return YaclScreenBuilder.create(parent, Component.translatable("soulmaster.config_screen.title"), Soulmaster.MOD_ID)
                .category(config, "effects", YaclCategoryBuilder::autoGenerate);
    }
}
