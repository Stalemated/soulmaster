package com.stalemated.soulmaster.config;

import com.stalemated.lib.compat.yacl.SLibTesting;
import com.stalemated.lib.config.InMemoryConfigManager;
import org.junit.jupiter.api.Test;

import java.nio.file.Path;

class SoulmasterConfigScreenTest {
    @Test
    void theConfigScreenBuilds() throws Exception {
        SLibTesting.assertScreenBuilds(
                SoulmasterConfigScreen.builder(null, new InMemoryConfigManager<>(new SoulmasterConfig(), SoulmasterConfig::new, null)),
                Path.of(SoulmasterConfigScreenTest.class.getResource("/assets/soulmaster/lang/en_us.json").toURI())
        );
    }
}
