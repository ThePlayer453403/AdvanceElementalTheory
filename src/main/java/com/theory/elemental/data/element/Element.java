package com.theory.elemental.data.element;

import com.damage.showme.data.ModDataAttachment;
import com.theory.elemental.data.ModDataAttachments;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.LivingEntity;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

public class Element {
    public static Map<Elements, Integer> COLOR = new LinkedHashMap<>(Map.of(
            Elements.HYDRO, 0xff80c0ff,
            Elements.PYRO, 0xfffd9900,
            Elements.ANEMO, 0xff66ffcc,
            Elements.ELECTRO, 0xe19bff,
            Elements.DENDRO, 0xff99ff88,
            Elements.CRYO, 0xff99ffff,
            Elements.GEO, 0xffffe699,
            Elements.PHYSICS, 0xffffffff));

    public static void addAura(LivingEntity entity, Elements element, float amount, float lossSpeed) {
        if (element == Elements.PHYSICS) {return;}
         Map<Elements, ElementAuraInstance> auraInstanceMap = entity.getAttachedOrElse(ModDataAttachments.ELEMENT_AURA, new HashMap<>());
         if (auraInstanceMap.containsKey(element)) {
             ElementAuraInstance auraInstance = auraInstanceMap.get(element);
            if (auraInstance.getAmount(entity.level()) < amount) {
                Map<Elements, ElementAuraInstance> newAuraInstanceMap = new HashMap<>(auraInstanceMap);
                if (element == Elements.PYRO) {
                    newAuraInstanceMap.put(element, new ElementAuraInstance(amount, lossSpeed, entity.level()));
                } else {
                    newAuraInstanceMap.put(element, new ElementAuraInstance(amount, auraInstance.lossSpeed(), entity.level()));
                }
                entity.setAttached(ModDataAttachments.ELEMENT_AURA, newAuraInstanceMap);
            }
         } else {
             Map<Elements, ElementAuraInstance> newAuraInstanceMap = new HashMap<>(auraInstanceMap);
             newAuraInstanceMap.put(element, new ElementAuraInstance(amount, lossSpeed, entity.level()));
             entity.setAttached(ModDataAttachments.ELEMENT_AURA, newAuraInstanceMap);
         }
    }

    public static void hurtElemental(LivingEntity entity, ServerLevel level, DamageSource source, float damage, Elements element, float amount, float lossSpeed) {
        entity.setAttached(ModDataAttachment.NEXT_DAMAGE_COLOR_OVERRIDE, COLOR.get(element));
        addAura(entity, element, amount, lossSpeed);
        entity.hurtServer(level, source, damage);
    }
}
