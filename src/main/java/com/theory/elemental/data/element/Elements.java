package com.theory.elemental.data.element;

import com.mojang.serialization.Codec;
import net.minecraft.util.StringRepresentable;
import org.jspecify.annotations.NonNull;

public enum Elements implements StringRepresentable {
    PYRO, HYDRO, DENDRO, ELECTRO, ANEMO, CRYO, GEO, PHYSICS;

    @Override
    public @NonNull String getSerializedName() {
        return this.name().toLowerCase();
    }
    public static final Codec<Elements> CODEC = StringRepresentable.fromEnum(Elements::values);
}
