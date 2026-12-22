package com.stalemated.soulmaster.effects;

import com.stalemated.soulmaster.config.SoulmasterConfig;
import com.stalemated.soulmaster.config.SoulmasterConfigRegistry;
import com.stalemated.soulmaster.entity.attribute.SoulFuseAttribute;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.spell_engine.api.effect.*;
import net.spell_power.api.SpellPower;
import net.spell_power.api.SpellSchools;

import static com.stalemated.soulmaster.Soulmaster.MOD_ID;

public class Effects {
    public static MobEffect SOUL_OVERFLOW = new SoulOverflowEffect(MobEffectCategory.BENEFICIAL, 0x70e0e6);

    public static SoulBarqEsnaEffect SOUL_BARQ_ESNA = new SoulBarqEsnaEffect(MobEffectCategory.HARMFUL, 0x8db4fe);

    public static void register() {
        applyConfig(SoulmasterConfigRegistry.CONFIG.get());

        Synchronized.configure(SOUL_BARQ_ESNA,true);
        Synchronized.configure(SOUL_OVERFLOW,true);

        Registry.registerMapping(BuiltInRegistries.MOB_EFFECT, 7272, new ResourceLocation(MOD_ID, "soul_barq_esna").toString(), SOUL_BARQ_ESNA);
        Registry.registerMapping(BuiltInRegistries.MOB_EFFECT, 7273, new ResourceLocation(MOD_ID, "soul_overflow").toString(), SOUL_OVERFLOW);
    }

    public static void applyConfig(SoulmasterConfig config) {
        SOUL_OVERFLOW
                .addAttributeModifier(SoulFuseAttribute.SOUL_FUSE_MODIFIER, "3f1ff4db-d7a0-47cf-b5a8-16cdfc0982c6",
                        config.soul_overflow_soul_fuse_multiply, AttributeModifier.Operation.MULTIPLY_BASE)
                .addAttributeModifier(SpellSchools.SOUL.attribute, "d05b2145-bf68-4523-9708-38e513741476",
                        config.soul_overflow_soul_power_multiply, AttributeModifier.Operation.MULTIPLY_BASE);
        SOUL_BARQ_ESNA
                .setVulnerability(SpellSchools.SOUL, new SpellPower.Vulnerability(
                        config.soul_barq_esna_soul_damage_vulnerability,
                        config.soul_barq_esna_critical_chance_bonus,
                        config.soul_barq_esna_critical_damage_bonus
                ))
                .addAttributeModifier(Attributes.ATTACK_DAMAGE, "3e9a5cd1-55b3-4f50-89bf-14efc6d7668c",
                        -config.soul_barq_esna_attack_damage_reduction, AttributeModifier.Operation.MULTIPLY_BASE);
    }
}