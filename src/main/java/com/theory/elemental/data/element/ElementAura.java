package com.theory.elemental.data.element;

import com.theory.elemental.data.ModDataAttachments;
import net.minecraft.world.entity.LivingEntity;

import java.util.HashMap;
import java.util.Map;

public class ElementAura {
    public static void add(LivingEntity entity, Elements element, float amount, float lossSpeed) {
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
}
