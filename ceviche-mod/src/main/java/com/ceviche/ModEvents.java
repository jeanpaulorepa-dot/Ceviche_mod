package com.ceviche;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.animal.Squid;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraftforge.event.entity.living.LivingDropsEvent;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = CevicheMod.MOD_ID)
public class ModEvents {

    // Al entrar al mundo: reaplica los corazones guardados.
    @SubscribeEvent
    public static void onLogin(PlayerEvent.PlayerLoggedInEvent event) {
        if (event.getEntity() instanceof ServerPlayer player) {
            HeartManager.reapply(player);
        }
    }

    @SubscribeEvent
    public static void onDimension(PlayerEvent.PlayerChangedDimensionEvent event) {
        if (event.getEntity() instanceof ServerPlayer player) {
            HeartManager.reapply(player);
        }
    }

    // Al morir: el jugador nuevo hereda los corazones del anterior.
    @SubscribeEvent
    public static void onClone(PlayerEvent.Clone event) {
        if (event.getEntity() instanceof ServerPlayer newPlayer) {
            int hearts = HeartManager.getStored(event.getOriginal());
            newPlayer.getPersistentData().putInt(HeartManager.KEY, hearts);
            HeartManager.apply(newPlayer, hearts);
        }
    }

    @SubscribeEvent
    public static void onRespawn(PlayerEvent.PlayerRespawnEvent event) {
        if (event.getEntity() instanceof ServerPlayer player) {
            HeartManager.reapply(player);
            if (!event.isEndConquered()) {
                player.setHealth(player.getMaxHealth());
            }
        }
    }

    // Los calamares (y calamares luminosos) sueltan pota.
    @SubscribeEvent
    public static void onDrops(LivingDropsEvent event) {
        if (event.getEntity() instanceof Squid squid) {
            Level level = squid.level();
            if (level.isClientSide) {
                return;
            }
            int count = 1 + level.random.nextInt(2 + event.getLootingLevel());
            event.getDrops().add(new ItemEntity(level, squid.getX(), squid.getY(), squid.getZ(),
                    new ItemStack(ModItems.POTA.get(), count)));
        }
    }
}
