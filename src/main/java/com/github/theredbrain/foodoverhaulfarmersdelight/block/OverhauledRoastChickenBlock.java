package com.github.theredbrain.foodoverhaulfarmersdelight.block;

import com.mojang.serialization.MapCodec;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.phys.shapes.BooleanOp;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

public class OverhauledRoastChickenBlock extends AbstractFiveUsesFoodBlock {
	public static final MapCodec<OverhauledRoastChickenBlock> CODEC = simpleCodec(OverhauledRoastChickenBlock::new);

	protected static final VoxelShape PLATE_SHAPE;
	protected static final VoxelShape[] FOOD_SHAPES;

	@Override
	protected MapCodec<OverhauledRoastChickenBlock> codec() {
		return CODEC;
	}

	public OverhauledRoastChickenBlock(final BlockBehaviour.Properties properties) {
		super(properties, FOOD_SHAPES, PLATE_SHAPE);
	}

	static {
		PLATE_SHAPE = Shapes.join(
				Block.box(1.0F, 0.0F, 1.0F, 15.0F, 2.0F, 15.0F),
				Block.box(2.0F, 1.0F, 2.0F, 14.0F, 2.0F, 14.0F),
				BooleanOp.ONLY_FIRST
		);
		FOOD_SHAPES = new VoxelShape[]{
				Block.box(4.0F, 1.0F, 10.0F, 12.0F, 8.0F, 12.0F),
				Block.box(4.0F, 1.0F, 8.0F, 12.0F, 8.0F, 12.0F),
				Block.box(4.0F, 1.0F, 6.0F, 12.0F, 8.0F, 12.0F),
				Block.box(4.0F, 1.0F, 4.0F, 12.0F, 8.0F, 12.0F),
				Shapes.empty()
		};
	}
}
