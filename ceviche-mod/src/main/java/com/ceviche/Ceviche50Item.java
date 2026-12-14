package com.ceviche;

import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.BowlFoodItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

/** El unico ceviche que sube la vida maxima de forma permanente (+1 corazon por plato, tope 20). */
public class Ceviche50Item extends BowlFoodItem {
    public Ceviche50Item(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        if (HeartManager.getBonusHearts(player) >= HeartManager.MAX_BONUS_HEARTS) {
            if (!level.isClientSide) {
                player.displayClientMessage(Component.translatable("message.ceviche.max_hearts"), true);
            }
            return InteractionResultHolder.fail(player.getItemInHand(hand));
        }
        return super.use(level, player, hand);
    }

    @Override
    public ItemStack finishUsingItem(ItemStack stack, Level level, LivingEntity entity) {
        if (!level.isClientSide && entity instanceof ServerPlayer player) {
            if (HeartManager.addHeart(player)) {
                int total = (int) (player.getMaxHealth() / 2.0F);
                player.displayClientMessage(Component.translatable("message.ceviche.heart_gained", total), true);
            }
        }
        return super.finishUsingItem(stack, level, entity);
    }

    @Override
    public boolean isFoil(ItemStack stack) {
        return true;
    }
}
