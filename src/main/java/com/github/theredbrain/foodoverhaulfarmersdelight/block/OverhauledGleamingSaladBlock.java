package com.github.theredbrain.foodoverhaulfarmersdelight.block;

import com.mojang.serialization.MapCodec;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import vectorwing.farmersdelight.common.registry.ModParticleTypes;

public class OverhauledGleamingSaladBlock extends AbstractFiveUsesFoodBlock {
	public static final MapCodec<OverhauledGleamingSaladBlock> CODEC = simpleCodec(OverhauledGleamingSaladBlock::new);

	protected static final VoxelShape[] FOOD_SHAPE;

	@Override
	protected MapCodec<OverhauledGleamingSaladBlock> codec() {
		return CODEC;
	}

	public OverhauledGleamingSaladBlock(final Properties properties) {
		super(properties, FOOD_SHAPE, null);
	}

	@Override
	public VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
		return this.combinedShapes[0][state.getValue(FACING).get2DDataValue()];
	}

	@Override
	public void animateTick(BlockState state, Level level, BlockPos pos, RandomSource random) {
		int bites = getBites(state);
		if (bites < getMaxUses() - 1) {
			if (random.nextFloat() < 0.05F * (float) getMaxUses() - bites) {
				double x = (double) pos.getX() + (double) 0.5F + (random.nextDouble() * (double) 0.5F - (double) 0.25F);
				double y = (double) pos.getY() + (double) 0.5F;
				double z = (double) pos.getZ() + (double) 0.5F + (random.nextDouble() * (double) 0.5F - (double) 0.25F);
				level.addParticle(ModParticleTypes.SPARKLE.get(), x, y, z, 0.0F, 0.0F, 0.0F);
			}
		}
	}

	static {
		FOOD_SHAPE = new VoxelShape[]{
				Shapes.or(
						Block.box(3.0F, 0.0F, 3.0F, 13.0F, 2.0F, 13.0F),
						Block.box(2.0F, 2.0F, 2.0F, 14.0F, 6.0F, 14.0F)
				)
		};
	}
}
