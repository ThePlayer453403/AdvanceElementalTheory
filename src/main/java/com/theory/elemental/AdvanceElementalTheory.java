package com.theory.elemental;

import com.theory.elemental.data.ModDataAttachments;
import com.theory.elemental.entity.ModAttributes;
import com.theory.elemental.item.ModComponents;
import com.theory.elemental.item.ModItems;
import net.fabricmc.api.ModInitializer;
import net.minecraft.resources.Identifier;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class AdvanceElementalTheory implements ModInitializer {
	/*
		TODO: 元素附着 #2
		TODO: 元素伤害加成、防御、元素精通 #3
		TODO: 水火雷冰岩元素之间的反应 #4
		TODO: 风元素翻译 #5
		TODO: 草元素翻译 #6
		TODO: 月曜、星烁反应 #7
	 */
	
	public static final String MOD_ID = "advance_elemental_theory";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		ModAttributes.register();
		ModDataAttachments.register();

		ModItems.register();
		ModComponents.register();

		LOGGER.info("Advanced Elemental Theory Has Successfully Loaded!");
	}

	public static Identifier id(String path) {
		return Identifier.fromNamespaceAndPath(MOD_ID, path);
	}
}
