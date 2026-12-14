package com.theory.elemental.item;

import com.theory.elemental.AdvanceElementalTheory;
import com.theory.elemental.data.element.Element;
import com.theory.elemental.data.element.Elements;
import net.minecraft.core.BlockPos;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import org.jspecify.annotations.NonNull;
import util.PositionHelper;

import java.util.Map;

public class ElementalPearl extends Item {
    private static final double DISTANCE = 100;
    private static final Map<Integer, Elements> ELEMENTS_MAP = Map.of(
            -1, Elements.PHYSICS,
            0, Elements.HYDRO,
            1, Elements.PYRO,
            2, Elements.ANEMO,
            3, Elements.ELECTRO,
            4, Elements.DENDRO,
            5, Elements.CRYO,
            6, Elements.GEO);

    public ElementalPearl(Properties properties) {
        super(properties);
    }

    @Override
    public @NonNull Component getName(ItemStack itemStack) {
        return Component.translatable(String.format("item.advance_elemental_theory.elemental_pearl.%d", itemStack.getOrDefault(ModComponents.ELEMENT, -1)));
    }

    @Override
    public @NonNull InteractionResult use(Level level, @NonNull Player player, @NonNull InteractionHand hand) {
        if (level.isClientSide()) {return super.use(level, player, hand);}
        ItemStack itemStack = player.getItemInHand(hand);
        if (player.isCrouching()) {
            if (itemStack.getOrDefault(ModComponents.ELEMENT, -1) >= 6) {
                itemStack.set(ModComponents.ELEMENT, 0);
            } else {
                itemStack.set(ModComponents.ELEMENT, itemStack.getOrDefault(ModComponents.ELEMENT, -1) + 1);
            }
            itemStack.set(DataComponents.ITEM_MODEL, AdvanceElementalTheory.id(String.format("elemental_pearl_%d", itemStack.getOrDefault(ModComponents.ELEMENT, -1))));
        } else {
            Vec3 pos = PositionHelper.getBlockLooking(level, player, DISTANCE);
            if (pos != null) {
                PositionHelper.getLivingEntitiesNearBy(level, pos, 3, true, player).forEach(livingEntity -> Element.hurtElemental(livingEntity, (ServerLevel) level, livingEntity.damageSources().playerAttack(player), 10, ELEMENTS_MAP.get(itemStack.getOrDefault(ModComponents.ELEMENT, -1)), 0, 0));
                level.playSound(null, BlockPos.containing(pos), SoundEvents.AMETHYST_BLOCK_PLACE, SoundSource.PLAYERS, 1, 1);
                ((ServerLevel) level).sendParticles(ParticleTypes.END_ROD, pos.x, pos.y, pos.z,50, 0, 0, 0, 0.1);
            }
        }
        return super.use(level, player, hand);
    }
}
