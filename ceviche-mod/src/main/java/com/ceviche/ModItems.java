package com.ceviche;

import java.util.List;
import java.util.function.Supplier;

import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.BowlFoodItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemNameBlockItem;
import net.minecraft.world.item.Rarity;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModItems {
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, CevicheMod.MOD_ID);

    // ---------- Ingredientes ----------
    public static final RegistryObject<Item> SEMILLAS_LIMON = ITEMS.register("semillas_limon",
            () -> new ItemNameBlockItem(ModBlocks.LIMON_CROP.get(), new Item.Properties()));
    public static final RegistryObject<Item> LIMON = simple("limon");
    public static final RegistryObject<Item> CEBOLLA_ROJA = simple("cebolla_roja");
    public static final RegistryObject<Item> AJI_LIMO = simple("aji_limo");
    public static final RegistryObject<Item> PESCADO_APANADO = simple("pescado_apanado");
    public static final RegistryObject<Item> POTA = simple("pota");
    public static final RegistryObject<Item> CHICHARRON_PESCADO = ITEMS.register("chicharron_pescado",
            () -> new Item(new Item.Properties().food(
                    new FoodProperties.Builder().nutrition(6).saturationMod(0.6f).build())));

    // ---------- Acompanamientos clasicos ----------
    public static final RegistryObject<Item> SAL = simple("sal");
    public static final RegistryObject<Item> CAMOTE = simple("camote");
    public static final RegistryObject<Item> CHOCLO = simple("choclo");
    public static final RegistryObject<Item> CAMOTE_SANCOCHADO = food("camote_sancochado", 5, 0.6f);
    public static final RegistryObject<Item> CANCHITA = food("canchita", 3, 0.4f);

    // ---------- Ceviches ----------
    public static final RegistryObject<Item> CEVICHE_PESCADO = bowl("ceviche_pescado", 8, 0.8f,
            () -> List.of(
                    fx(MobEffects.MOVEMENT_SPEED, 90, 0),
                    fx(MobEffects.DOLPHINS_GRACE, 60, 0)));

    public static final RegistryObject<Item> CEVICHE_CHICHARRON = bowl("ceviche_chicharron", 11, 1.0f,
            () -> List.of(
                    fx(MobEffects.DAMAGE_BOOST, 90, 0),
                    fx(MobEffects.DAMAGE_RESISTANCE, 60, 0)));

    public static final RegistryObject<Item> CEVICHE_POTA = bowl("ceviche_pota", 9, 0.8f,
            () -> List.of(
                    fx(MobEffects.WATER_BREATHING, 180, 0),
                    fx(MobEffects.NIGHT_VISION, 120, 0)));

    /** Unico que sube la vida maxima. Ver Ceviche50Item + HeartManager. */
    public static final RegistryObject<Item> CEVICHE_50_SOLES = ITEMS.register("ceviche_50_soles", () -> {
        FoodProperties.Builder food = new FoodProperties.Builder()
                .nutrition(20).saturationMod(1.2f).alwaysEat();
        food.effect(() -> fx(MobEffects.ABSORPTION, 120, 1), 1.0f);
        food.effect(() -> fx(MobEffects.REGENERATION, 30, 1), 1.0f);
        return new Ceviche50Item(new Item.Properties().stacksTo(1).rarity(Rarity.EPIC).food(food.build()));
    });

    // ---------- Helpers ----------
    private static MobEffectInstance fx(MobEffect effect, int seconds, int amplifier) {
        return new MobEffectInstance(effect, seconds * 20, amplifier);
    }

    private static RegistryObject<Item> simple(String name) {
        return ITEMS.register(name, () -> new Item(new Item.Properties()));
    }

    private static RegistryObject<Item> food(String name, int nutrition, float saturation) {
        return ITEMS.register(name, () -> new Item(new Item.Properties().food(
                new FoodProperties.Builder().nutrition(nutrition).saturationMod(saturation).build())));
    }

    private static RegistryObject<Item> bowl(String name, int nutrition, float saturation,
                                             Supplier<List<MobEffectInstance>> effects) {
        return ITEMS.register(name, () -> {
            FoodProperties.Builder food = new FoodProperties.Builder()
                    .nutrition(nutrition).saturationMod(saturation).alwaysEat();
            for (MobEffectInstance e : effects.get()) {
                food.effect(() -> e, 1.0f);
            }
            return new BowlFoodItem(new Item.Properties().stacksTo(1).food(food.build()));
        });
    }
}
