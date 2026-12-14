package com.ceviche;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModBlocks {
    public static final DeferredRegister<Block> BLOCKS =
            DeferredRegister.create(ForgeRegistries.BLOCKS, CevicheMod.MOD_ID);

    public static final RegistryObject<Block> LIMON_CROP = BLOCKS.register("limon_crop",
            () -> new LimonCropBlock(BlockBehaviour.Properties.copy(Blocks.WHEAT)));
}
