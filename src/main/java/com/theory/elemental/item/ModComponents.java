package com.theory.elemental.item;

import com.mojang.serialization.Codec;
import com.theory.elemental.AdvanceElementalTheory;
import net.minecraft.core.Registry;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.codec.ByteBufCodecs;

public class ModComponents {

    public static final DataComponentType<Integer> ELEMENT = Registry.register(
            BuiltInRegistries.DATA_COMPONENT_TYPE,
            AdvanceElementalTheory.id("element"),
            DataComponentType.<Integer>builder().persistent(Codec.INT).networkSynchronized(ByteBufCodecs.INT).build()
    );

    protected static void register() {}
}
