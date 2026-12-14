package com.ceviche;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

public class ModTabs {
    public static final DeferredRegister<CreativeModeTab> TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, CevicheMod.MOD_ID);

    public static final RegistryObject<CreativeModeTab> CEVICHE_TAB = TABS.register("ceviche_tab",
            () -> CreativeModeTab.builder()
                    .title(Component.translatable("itemGroup.ceviche"))
                    .icon(() -> ModItems.CEVICHE_PESCADO.get().getDefaultInstance())
                    .displayItems((params, output) ->
                            ModItems.ITEMS.getEntries().forEach(item -> output.accept(item.get())))
                    .build());
}
