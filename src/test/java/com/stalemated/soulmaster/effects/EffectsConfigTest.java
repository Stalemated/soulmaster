package com.stalemated.soulmaster.effects;

import com.stalemated.soulmaster.config.SoulmasterConfig;
import com.stalemated.soulmaster.entity.attribute.SoulFuseAttribute;
import net.minecraft.SharedConstants;
import net.minecraft.server.Bootstrap;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeMap;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.spell_power.api.SpellPower;
import net.spell_power.api.SpellSchools;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;

class EffectsConfigTest {
    @BeforeAll
    static void bootMinecraft() {
        SharedConstants.tryDetectVersion();
        Bootstrap.bootStrap();
    }

    @Test
    void aConfigChangeReachesBothEffects() {
        Effects.applyConfig(new SoulmasterConfig());
        Effects.applyConfig(changedConfig());

        assertEquals(0.4f, amountOn(Effects.SOUL_OVERFLOW, SoulFuseAttribute.SOUL_FUSE_MODIFIER));
        assertEquals(0.5f, amountOn(Effects.SOUL_OVERFLOW, SpellSchools.SOUL.attribute));
        assertEquals(-0.6f, amountOn(Effects.SOUL_BARQ_ESNA, Attributes.ATTACK_DAMAGE));
        assertEquals(SpellSchools.SOUL, Effects.SOUL_BARQ_ESNA.school);
        assertEquals(new SpellPower.Vulnerability(0.7f, 0.8f, 0.9f), Effects.SOUL_BARQ_ESNA.vulnerability);
    }

    @Test
    void applyingTheConfigTwiceKeepsOneModifierPerAttributeWithItsUuid() {
        Effects.applyConfig(changedConfig());
        Effects.applyConfig(changedConfig());

        assertEquals(Map.of(
                SoulFuseAttribute.SOUL_FUSE_MODIFIER, UUID.fromString("3f1ff4db-d7a0-47cf-b5a8-16cdfc0982c6"),
                SpellSchools.SOUL.attribute, UUID.fromString("d05b2145-bf68-4523-9708-38e513741476")
        ), modifierIdsOf(Effects.SOUL_OVERFLOW));
        assertEquals(Map.of(
                Attributes.ATTACK_DAMAGE, UUID.fromString("3e9a5cd1-55b3-4f50-89bf-14efc6d7668c")
        ), modifierIdsOf(Effects.SOUL_BARQ_ESNA));
    }

    @Test
    void anEffectThatEndsAfterAConfigChangeLeavesNoModifiers() {
        AttributeMap attributes = new AttributeMap(AttributeSupplier.builder()
                .add(SoulFuseAttribute.SOUL_FUSE_MODIFIER)
                .add(SpellSchools.SOUL.attribute)
                .add(Attributes.ATTACK_DAMAGE)
                .build());
        Effects.applyConfig(new SoulmasterConfig());
        Effects.SOUL_OVERFLOW.addAttributeModifiers(null, attributes, 0);
        Effects.SOUL_BARQ_ESNA.addAttributeModifiers(null, attributes, 0);
        assertEquals(3, modifiersOn(attributes).size());

        Effects.applyConfig(changedConfig());
        Effects.SOUL_OVERFLOW.removeAttributeModifiers(null, attributes, 0);
        Effects.SOUL_BARQ_ESNA.removeAttributeModifiers(null, attributes, 0);

        assertEquals(List.of(), modifiersOn(attributes));
        assertEquals(SoulFuseAttribute.BASE, attributes.getValue(SoulFuseAttribute.SOUL_FUSE_MODIFIER));
    }

    private static SoulmasterConfig changedConfig() {
        SoulmasterConfig config = new SoulmasterConfig();
        config.soul_overflow_soul_fuse_multiply = 0.4f;
        config.soul_overflow_soul_power_multiply = 0.5f;
        config.soul_barq_esna_attack_damage_reduction = 0.6f;
        config.soul_barq_esna_soul_damage_vulnerability = 0.7f;
        config.soul_barq_esna_critical_chance_bonus = 0.8f;
        config.soul_barq_esna_critical_damage_bonus = 0.9f;
        return config;
    }

    private static double amountOn(MobEffect effect, Attribute attribute) {
        return effect.getAttributeModifiers().get(attribute).getAmount();
    }

    private static Map<Attribute, UUID> modifierIdsOf(MobEffect effect) {
        return effect.getAttributeModifiers().entrySet().stream()
                .collect(Collectors.toMap(Map.Entry::getKey, entry -> entry.getValue().getId()));
    }

    private static List<AttributeModifier> modifiersOn(AttributeMap attributes) {
        return Stream.of(SoulFuseAttribute.SOUL_FUSE_MODIFIER, SpellSchools.SOUL.attribute, Attributes.ATTACK_DAMAGE)
                .flatMap(attribute -> attributes.getInstance(attribute).getModifiers().stream())
                .toList();
    }
}
