package com.ceviche;

import java.util.UUID;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;

/**
 * Guarda por jugador cuantos corazones extra compro con el Ceviche de 50 soles.
 * Minecraft base = 10 corazones. Maximo extra = 10 -> 20 corazones (40 de vida).
 */
public class HeartManager {
    public static final int MAX_BONUS_HEARTS = 10;
    public static final String KEY = "ceviche_bonus_hearts";
    private static final UUID MODIFIER_ID = UUID.fromString("6f1c7a52-3b0e-4d8a-9a41-c3d1e5b7a020");

    /** Corazones extra actuales (funciona en cliente y servidor, lee el atributo). */
    public static int getBonusHearts(Player player) {
        AttributeInstance inst = player.getAttribute(Attributes.MAX_HEALTH);
        if (inst == null) {
            return 0;
        }
        AttributeModifier mod = inst.getModifier(MODIFIER_ID);
        return mod == null ? 0 : (int) Math.round(mod.getAmount() / 2.0);
    }

    /** Aplica (o reaplica) el bono de vida segun lo guardado en el jugador. */
    public static void apply(Player player, int hearts) {
        AttributeInstance inst = player.getAttribute(Attributes.MAX_HEALTH);
        if (inst == null) {
            return;
        }
        inst.removeModifier(MODIFIER_ID);
        if (hearts > 0) {
            inst.addTransientModifier(new AttributeModifier(
                    MODIFIER_ID, "Ceviche de 50 soles", hearts * 2.0, AttributeModifier.Operation.ADDITION));
        }
        if (player.getHealth() > player.getMaxHealth()) {
            player.setHealth(player.getMaxHealth());
        }
    }

    public static int getStored(Player player) {
        return Math.min(player.getPersistentData().getInt(KEY), MAX_BONUS_HEARTS);
    }

    public static void reapply(Player player) {
        apply(player, getStored(player));
    }

    /** Suma 1 corazon permanente. Devuelve false si ya esta en el maximo. */
    public static boolean addHeart(ServerPlayer player) {
        CompoundTag data = player.getPersistentData();
        int current = Math.min(data.getInt(KEY), MAX_BONUS_HEARTS);
        if (current >= MAX_BONUS_HEARTS) {
            return false;
        }
        current++;
        data.putInt(KEY, current);
        apply(player, current);
        player.setHealth(Math.min(player.getMaxHealth(), player.getHealth() + 2.0F));
        return true;
    }
}
