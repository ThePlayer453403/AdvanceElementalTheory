package com.theory.elemental.item;

import com.theory.elemental.AdvanceElementalTheory;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import org.jspecify.annotations.NonNull;

public class ElementalPearl extends Item {
    public ElementalPearl(Properties properties) {
        super(properties);
    }

    @Override
    public @NonNull Component getName(ItemStack itemStack) {
        return Component.translatable(String.format("item.advance_elemental_theory.elemental_pearl.%d", itemStack.getOrDefault(ModComponents.ELEMENT, -1)));
    }

    @Override
    public InteractionResult use(Level level, Player player, InteractionHand hand) {
        if (player.isCrouching()) {
            ItemStack itemStack = player.getItemInHand(hand);
            if (itemStack.getOrDefault(ModComponents.ELEMENT, -1) >= 6) {
                itemStack.set(ModComponents.ELEMENT, 0);
            } else {
                itemStack.set(ModComponents.ELEMENT, itemStack.getOrDefault(ModComponents.ELEMENT, -1) + 1);
            }
            itemStack.set(DataComponents.ITEM_MODEL, AdvanceElementalTheory.id(String.format("elemental_pearl_%d", itemStack.getOrDefault(ModComponents.ELEMENT, -1))));
        }
        return super.use(level, player, hand);
    }
}
