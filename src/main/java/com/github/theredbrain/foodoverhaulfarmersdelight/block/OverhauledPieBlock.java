package com.github.theredbrain.foodoverhaulfarmersdelight.block;

import com.mojang.serialization.MapCodec;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.phys.shapes.BooleanOp;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

public class OverhauledPieBlock extends AbstractFourUsesFoodBlock {
	public static final MapCodec<OverhauledPieBlock> CODEC = simpleCodec(OverhauledPieBlock::new);

	protected static final VoxelShape[] SHAPES;


	@Override
	protected MapCodec<OverhauledPieBlock> codec() {
		return CODEC;
	}

	public OverhauledPieBlock(BlockBehaviour.Properties settings) {
		super(settings, SHAPES, null);
	}

	static {
		SHAPES = new VoxelShape[]{
				Block.box(2.0F, 0.0F, 2.0F, 14.0F, 4.0F, 14.0F),
				Shapes.join(
						Block.box(2.0F, 0.0F, 8.0F, 8.0F, 4.0F, 14.0F),
						Block.box(2.0F, 0.0F, 2.0F, 14.0F, 4.0F, 8.0F),
						BooleanOp.OR
				),
				Block.box(2.0F, 0.0F, 2.0F, 14.0F, 4.0F, 8.0F),
				Block.box(8.0F, 0.0F, 2.0F, 14.0F, 4.0F, 8.0F)
		};
	}
}
