package com.github.theredbrain.foodoverhaulxfarmersdelight.block;

import com.github.theredbrain.foodoverhaul.block.GenericFoodBlock;
import com.github.theredbrain.foodoverhaul.block.entity.FoodBlockEntity;
import com.mojang.serialization.MapCodec;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.ShapeContext;
import net.minecraft.entity.ai.pathing.NavigationType;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemPlacementContext;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.stat.Stats;
import net.minecraft.state.StateManager;
import net.minecraft.state.property.IntProperty;
import net.minecraft.state.property.Properties;
import net.minecraft.state.property.Property;
import net.minecraft.util.function.BooleanBiFunction;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.random.Random;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.util.shape.VoxelShapes;
import net.minecraft.world.BlockView;
import net.minecraft.world.World;
import net.minecraft.world.WorldAccess;
import net.minecraft.world.WorldView;
import net.minecraft.world.event.GameEvent;
import net.minecraft.world.tick.ScheduledTickView;

public class OverhauledRoastChickenBlock extends GenericFoodBlock {
	public static final MapCodec<OverhauledRoastChickenBlock> CODEC = createCodec(OverhauledRoastChickenBlock::new);

	public static final IntProperty BITES;
	protected static final VoxelShape PLATE_SHAPE = Block.createCuboidShape(1.0, 0.0, 1.0, 15.0, 2.0, 15.0);
	protected static final VoxelShape FOOD_SHAPE;

	@Override
	protected MapCodec<OverhauledRoastChickenBlock> getCodec() {
		return CODEC;
	}

	public OverhauledRoastChickenBlock(Settings settings) {
		super(settings);
		this.setDefaultState(this.stateManager.getDefaultState().with(BITES, 0));
	}

	@Override
	protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
		super.appendProperties(builder);
		builder.add(BITES);
	}

	@Override
	public VoxelShape getOutlineShape(BlockState state, BlockView level, BlockPos pos, ShapeContext context) {
		return state.get(BITES) >= getMaxBites() - 1 ? PLATE_SHAPE : FOOD_SHAPE;
	}

	@Override
	protected void onSuccessfulInteraction(WorldAccess world, BlockPos pos, BlockState state, FoodBlockEntity foodBlockEntity, PlayerEntity player) {

		super.onSuccessfulInteraction(world, pos, state, foodBlockEntity, player);

//		player.incrementStat(Stats.EAT_CAKE_SLICE);
		int i = state.get(BITES);
		world.emitGameEvent(player, GameEvent.EAT, pos);
		if (!foodBlockEntity.getFoodBlockData().infinite_uses()) {
			if (i < getMaxBites() - 1) {
				world.setBlockState(pos, state.with(BITES, i + 1), Block.NOTIFY_ALL);
			} else {
				world.removeBlock(pos, false);
				world.emitGameEvent(player, GameEvent.BLOCK_DESTROY, pos);
			}
		}
	}

	protected void onSuccessfulItemInteraction(WorldAccess world, BlockPos pos, BlockState state, FoodBlockEntity foodBlockEntity, PlayerEntity player) {

		super.onSuccessfulItemInteraction(world, pos, state, foodBlockEntity, player);

//		player.incrementStat(Stats.EAT_CAKE_SLICE);
		int i = state.get(BITES);
		world.playSound(player, pos, SoundEvents.BLOCK_WOOL_BREAK, SoundCategory.BLOCKS, 1.0F, 1.0F);
		world.emitGameEvent(player, GameEvent.EAT, pos);
		if (!foodBlockEntity.getFoodBlockData().infinite_uses()) {
			if (i < this.getMaxBites() - 1) {
				world.setBlockState(pos, state.with(BITES, i + 1), Block.NOTIFY_ALL);
			} else {
				world.removeBlock(pos, false);
				world.emitGameEvent(player, GameEvent.BLOCK_DESTROY, pos);
			}
		}
	}

	@Override
	protected boolean canPlayerInteract(WorldAccess world, BlockPos pos, BlockState state, FoodBlockEntity foodBlockEntity, PlayerEntity player) {
		return super.canPlayerInteract(world, pos, state, foodBlockEntity, player) && state.get(BITES) < this.getMaxBites() - 1;
	}

	@Override
	protected void onRecoveryTick(World world, BlockPos pos, BlockState state) {

		int i = state.get(BITES);
		if (i > 0) {
			world.setBlockState(pos, state.with(BITES, i - 1), Block.NOTIFY_ALL);
		}
	}

	public int getMaxBites() {
		return 5;
	}

	@Override
	protected int getComparatorOutput(BlockState state, World world, BlockPos pos, Direction direction) {
		return this.getMaxBites() - state.get(BITES);
	}

	static {
		BITES = IntProperty.of("bites", 0, 4);
		FOOD_SHAPE = VoxelShapes.combine(PLATE_SHAPE, Block.createCuboidShape(4.0, 2.0, 4.0, 12.0, 9.0, 12.0), BooleanBiFunction.OR);
	}
}
