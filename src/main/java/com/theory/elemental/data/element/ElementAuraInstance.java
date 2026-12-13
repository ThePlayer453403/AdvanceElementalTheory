package com.theory.elemental.data.element;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.world.level.Level;

public record ElementAuraInstance(float lossSpeed, float totalAmount, long timestamp) {
    public ElementAuraInstance(float lossSpeed, float totalSpeed, Level level) {
        this(lossSpeed, totalSpeed, level.getGameTime());
    }

    public float getAmount(Level level) {
        return totalAmount - (level.getGameTime() - timestamp) * lossSpeed;
    }

    public static final Codec<ElementAuraInstance> CODEC = RecordCodecBuilder.create(instance ->
            instance.group(
                    Codec.FLOAT.fieldOf("loss_speed").forGetter(ElementAuraInstance::lossSpeed),
                    Codec.FLOAT.fieldOf("total_amount").forGetter(ElementAuraInstance::totalAmount),
                    Codec.LONG.fieldOf("timestamp").forGetter(ElementAuraInstance::timestamp)
            ).apply(instance, ElementAuraInstance::new)
    );
}
