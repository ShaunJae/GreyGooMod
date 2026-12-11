package net.durtle02.greygoo.blocks;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;

public class PurpleGoo extends Goo{

    public PurpleGoo() {
        super(BlockBehaviour.Properties.of()
            .strength(2.0f)
            .sound(SoundType.STONE)
            .randomTicks()
        );
    }
    
    @Override
    protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hitResult) {
        if (level instanceof ServerLevel serverLevel) {
            spreadBlock(state, serverLevel, pos, null);
        }

        return InteractionResult.sidedSuccess(level.isClientSide);
    }

    @Override
    public void randomTick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        spreadBlock(state, level, pos, random);
    }

    public void spreadBlock(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        super.randomTick(state, level, pos, random);
        level.setBlock(pos, Blocks.AIR.defaultBlockState(), 3);
        for (BlockPos surroundingBlock : SURROUNDING_BLOCKS) {
                BlockPos spreadPosition = pos.offset(surroundingBlock);
                if (!level.getBlockState(spreadPosition).isAir() && !(level.getBlockState(spreadPosition).getBlock() instanceof Goo)) {
                    level.setBlock(spreadPosition, this.defaultBlockState(), 3);
                }
        }
    }

}
