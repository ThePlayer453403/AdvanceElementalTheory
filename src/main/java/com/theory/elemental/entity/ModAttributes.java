package com.theory.elemental.entity;

import com.theory.elemental.AdvanceElementalTheory;
import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.RangedAttribute;


public class ModAttributes {

    public static final Holder<Attribute> CRIT_RATE = register("crit_rate", 0.05, 0, Double.MAX_VALUE, false);
    public static final Holder<Attribute> CRIT_DAMAGE = register("crit_damage", 0.5, 0, Double.MAX_VALUE, false);

    private static Holder<Attribute> register(String name, double defaultValue, double minValue, double maxValue, boolean syncedWithClient) {
        Identifier identifier = AdvanceElementalTheory.id(name);
        Attribute entityAttribute = new RangedAttribute(
                identifier.toLanguageKey(),
                defaultValue,
                minValue,
                maxValue
        ).setSyncable(syncedWithClient);

        return Registry.registerForHolder(BuiltInRegistries.ATTRIBUTE, identifier, entityAttribute);
    }

    public static void register() {}
}
