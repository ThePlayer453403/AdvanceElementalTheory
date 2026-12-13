package com.theory.elemental.data;

import com.mojang.serialization.Codec;
import com.theory.elemental.AdvanceElementalTheory;
import com.theory.elemental.data.element.ElementAuraInstance;
import com.theory.elemental.data.element.Elements;
import net.fabricmc.fabric.api.attachment.v1.AttachmentRegistry;
import net.fabricmc.fabric.api.attachment.v1.AttachmentType;

import java.util.HashMap;
import java.util.Map;

public class ModDataAttachments {
    public static final AttachmentType<Map<Elements, ElementAuraInstance>> ELEMENT_AURA = AttachmentRegistry.create(AdvanceElementalTheory.id("element_aura"), builder -> builder.initializer(HashMap::new).persistent(Codec.unboundedMap(Elements.CODEC, ElementAuraInstance.CODEC)));

    public static void register() {}
}
