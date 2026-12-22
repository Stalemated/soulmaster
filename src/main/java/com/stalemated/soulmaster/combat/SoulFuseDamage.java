package com.stalemated.soulmaster.combat;

import com.stalemated.soulmaster.entity.attribute.SoulFuseAttribute;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.player.Player;
import net.spell_power.api.SpellDamageSource;
import net.spell_power.api.SpellSchools;

public final class SoulFuseDamage {
    private static final float MINIMUM = 0.1f;

    private SoulFuseDamage() {
    }

    @SuppressWarnings("resource")
    public static void strike(Player attacker, Entity target) {
        if (!(target instanceof LivingEntity livingTarget) || attacker.level().isClientSide()) return;

        AttributeInstance soulFuse = attacker.getAttribute(SoulFuseAttribute.SOUL_FUSE_MODIFIER);
        if (soulFuse == null) return;

        float damage = bonusDamage(soulFuse.getValue(), attacker.getAttributeValue(SpellSchools.SOUL.attribute));
        if (damage == 0) return;

        livingTarget.invulnerableTime = 0;
        livingTarget.hurt(SpellDamageSource.create(SpellSchools.SOUL, attacker), damage);
    }

    static float bonusDamage(double soulFuse, double soulPower) {
        if (soulFuse == SoulFuseAttribute.BASE) return 0;

        float soulBonus = (float) ((soulFuse - SoulFuseAttribute.BASE) / 100f);
        return Math.max(MINIMUM, soulBonus * (float) soulPower);
    }
}
