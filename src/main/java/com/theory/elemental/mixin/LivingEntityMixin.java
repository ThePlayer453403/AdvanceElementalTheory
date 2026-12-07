package com.theory.elemental.mixin;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.theory.elemental.entity.ModAttributes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

import java.util.Random;

@Mixin(LivingEntity.class)
public class LivingEntityMixin {
    @Unique
    private static final Random random = new Random();

    @ModifyVariable(method = "hurtServer", at = @At("HEAD"), argsOnly = true, name = "damage")
    private float applyCritDamage$AdvanceElementalTheory(float damage, ServerLevel level, DamageSource source) {
        Entity entity = source.getEntity();
        if (entity instanceof LivingEntity livingEntity) {
            if (random.nextDouble() <= livingEntity.getAttributeValue(ModAttributes.CRIT_RATE)) {
                return (float) (damage * (livingEntity.getAttributeValue(ModAttributes.CRIT_DAMAGE) + 1));
            }
        }
        return damage;
    }

    @ModifyReturnValue(method = "createLivingAttributes", at = @At("RETURN"))
    private static AttributeSupplier.Builder applyModAttributes$AdvancedElementalTheory(AttributeSupplier.Builder original) {
        original.add(ModAttributes.CRIT_RATE);
        original.add(ModAttributes.CRIT_DAMAGE);

        return original;
    }
}
