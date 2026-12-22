package com.stalemated.soulmaster.config;

import com.stalemated.lib.config.annotation.Comment;
import com.stalemated.lib.config.annotation.RangeFloat;
import com.stalemated.lib.config.annotation.Sync;
import com.stalemated.lib.config.annotation.Title;
import com.stalemated.lib.config.network.SyncMode;

@Sync(SyncMode.OVERRIDE_CLIENT)
public class SoulmasterConfig {
    @Title("soul_overflow")
    @Comment("Soul Fuse gained per level of Soul Overflow (0.15 = +15%)")
    @RangeFloat(min = 0.0f, max = 2.0f, step = 0.01f)
    public float soul_overflow_soul_fuse_multiply = 0.15f;

    @Comment("Soul spell power gained per level of Soul Overflow (0.05 = +5%)")
    @RangeFloat(min = 0.0f, max = 2.0f, step = 0.01f)
    public float soul_overflow_soul_power_multiply = 0.05f;

    @Title("soul_barq_esna")
    @Comment("Extra Soul spell damage taken per level of Flames of Baraqijal (0.2 = +20%)")
    @RangeFloat(min = 0.0f, max = 2.0f, step = 0.01f)
    public float soul_barq_esna_soul_damage_vulnerability = 0.2f;

    @Comment("Attack damage lost per level of Flames of Baraqijal (0.15 = -15%)")
    @RangeFloat(min = 0.0f, max = 1.0f, step = 0.01f)
    public float soul_barq_esna_attack_damage_reduction = 0.15f;

    @Comment("Extra critical chance of Soul spells per level of Flames of Baraqijal on the target (0.05 = +5%)")
    @RangeFloat(min = 0.0f, max = 1.0f, step = 0.01f)
    public float soul_barq_esna_critical_chance_bonus = 0.05f;

    @Comment("Extra critical damage of Soul spells per level of Flames of Baraqijal on the target (0.1 = +10%)")
    @RangeFloat(min = 0.0f, max = 2.0f, step = 0.01f)
    public float soul_barq_esna_critical_damage_bonus = 0.1f;
}
