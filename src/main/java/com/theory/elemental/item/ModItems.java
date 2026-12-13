package com.theory.elemental.item;

import com.theory.elemental.AdvanceElementalTheory;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;

import java.util.function.Function;

public class ModItems {
    public static final Item ELEMENTAL_PEARL = register(ModItemIds.ELEMENTAL_PEARL, ElementalPearl::new, new Item.Properties().stacksTo(1).component(ModComponents.ELEMENT, -1));

    public static Item register(ResourceKey<Item> itemKey, Function<Item.Properties, Item> itemFactory, Item.Properties settings) {
        Item item = itemFactory.apply(settings.setId(itemKey));
        Registry.register(BuiltInRegistries.ITEM, itemKey, item);
        return item;
    }

    public static void register() {}

    public static class ModItemIds {
        public static ResourceKey<Item> ELEMENTAL_PEARL = create("elemental_pearl");

        public static ResourceKey<Item> create(String name) {
            return ResourceKey.create(Registries.ITEM, AdvanceElementalTheory.id(name));
        }
    }
}
