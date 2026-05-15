package com.github.theredbrain.foodoverhaulfarmersdelight.block;

import com.mojang.serialization.MapCodec;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.phys.shapes.VoxelShape;

public class OverhauledStuffedPumpkinBlock extends AbstractFiveUsesFoodBlock {
	public static final MapCodec<OverhauledStuffedPumpkinBlock> CODEC = simpleCodec(OverhauledStuffedPumpkinBlock::new);

	protected static final VoxelShape[] FOOD_SHAPES;

	@Override
	protected MapCodec<OverhauledStuffedPumpkinBlock> codec() {
		return CODEC;
	}

	public OverhauledStuffedPumpkinBlock(final BlockBehaviour.Properties properties) {
		super(properties, FOOD_SHAPES, null);
	}

	static {
		FOOD_SHAPES = new VoxelShape[]{
				Block.box(2.0F, 0.0F, 2.0F, 14.0F, 2.0F, 14.0F),
				Block.box(2.0F, 0.0F, 2.0F, 14.0F, 2.0F, 14.0F),
				Block.box(2.0F, 0.0F, 2.0F, 14.0F, 4.0F, 14.0F),
				Block.box(2.0F, 0.0F, 2.0F, 14.0F, 6.0F, 14.0F),
				Block.box(2.0F, 0.0F, 2.0F, 14.0F, 8.0F, 14.0F)
		};
	}
}
