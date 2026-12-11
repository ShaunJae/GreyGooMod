package net.durtle02.greygoo.blocks;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.Block;

public class Goo extends Block{

    public Goo(Properties properties) {
        super(properties);
    }

    public static final BlockPos[] SURROUNDING_BLOCKS = {
        new BlockPos(1, 0, 0),
        new BlockPos(0, 1, 0),
        new BlockPos(0, 0, 1),
        new BlockPos(-1, 0, 0),
        new BlockPos(0, -1, 0),
        new BlockPos(0, 0, -1)
    };

}
