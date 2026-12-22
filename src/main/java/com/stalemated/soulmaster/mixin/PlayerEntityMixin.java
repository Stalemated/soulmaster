package com.stalemated.soulmaster.mixin;

import com.stalemated.soulmaster.entity.attribute.SoulFuseAttribute;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.player.Player;
import net.spell_power.api.SpellDamageSource;
import net.spell_power.api.SpellSchools;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = Player.class, priority = 15000)
public abstract class PlayerEntityMixin {

    @Inject(method = "createAttributes()Lnet/minecraft/world/entity/ai/attributes/AttributeSupplier$Builder;", at = @At("RETURN"))
    private static void addAttributes(CallbackInfoReturnable<AttributeSupplier.Builder> info) {
        info.getReturnValue().add(SoulFuseAttribute.SOUL_FUSE_MODIFIER);
    }

    @Inject(method = "attack", at = @At("TAIL"))
    private void onAttackSoulFuse(Entity target, CallbackInfo ci) {
        Player player = (Player)(Object) this;

        if (target instanceof LivingEntity livingTarget && !player.level().isClientSide()) {
            AttributeInstance soulFuse = player.getAttribute(SoulFuseAttribute.SOUL_FUSE_MODIFIER);

            if (soulFuse != null && soulFuse.getValue() != 100.0) {
                float soulBonus = (float) ((soulFuse.getValue() - 100) / 100f);
                float soulPower = (float) player.getAttributeValue(SpellSchools.SOUL.attribute);
                float magicDamage = Math.max(0.1f, soulBonus * soulPower);

                DamageSource soulSource = player.damageSources().magic(); // fallback
                livingTarget.invulnerableTime = 0;
                livingTarget.hurt(SpellDamageSource.create(SpellSchools.SOUL, player), magicDamage);
            }
        }
    }
}