package com.ceviche;

import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.CropBlock;

/** Limonero: se planta en tierra labrada, crece en 8 etapas y acepta harina de hueso. */
public class LimonCropBlock extends CropBlock {
    public LimonCropBlock(Properties properties) {
        super(properties);
    }

    @Override
    protected ItemLike getBaseSeedId() {
        return ModItems.SEMILLAS_LIMON.get();
    }
}
