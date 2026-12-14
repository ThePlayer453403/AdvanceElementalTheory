package com.theory.elemental.item;

import com.theory.elemental.AdvanceElementalTheory;
import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;

import java.util.function.Function;

public class ModItems {
    public static final Item ELEMENTAL_PEARL = register(ModItemIds.ELEMENTAL_PEARL, ElementalPearl::new, new Item.Properties().stacksTo(1).component(ModComponents.ELEMENT, -1));

    public static Item register(ResourceKey<Item> itemKey, Function<Item.Properties, Item> itemFactory, Item.Properties settings) {
        Item item = itemFactory.apply(settings.setId(itemKey));
        Registry.register(BuiltInRegistries.ITEM, itemKey, item);
        return item;
    }

    public static void register() {
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.OP_BLOCKS).register(tab -> tab.accept(ELEMENTAL_PEARL));
    }

    public static class ModItemIds {
        public static final ResourceKey<Item> ELEMENTAL_PEARL = create("elemental_pearl");

        public static ResourceKey<Item> create(String name) {
            return ResourceKey.create(Registries.ITEM, AdvanceElementalTheory.id(name));
        }
    }
}
