package com.stalemated.soulmaster.mixin;

import com.stalemated.soulmaster.combat.SoulFuseDamage;
import com.stalemated.soulmaster.entity.attribute.SoulFuseAttribute;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = Player.class, priority = 15000)
public abstract class PlayerMixin {

    @Inject(method = "createAttributes()Lnet/minecraft/world/entity/ai/attributes/AttributeSupplier$Builder;", at = @At("RETURN"))
    private static void soulmaster$addSoulFuse(CallbackInfoReturnable<AttributeSupplier.Builder> cir) {
        cir.getReturnValue().add(SoulFuseAttribute.SOUL_FUSE_MODIFIER);
    }

    @Inject(method = "attack", at = @At("TAIL"))
    private void soulmaster$dealSoulFuseDamage(Entity entity, CallbackInfo ci) {
        SoulFuseDamage.strike((Player) (Object) this, entity);
    }
}
