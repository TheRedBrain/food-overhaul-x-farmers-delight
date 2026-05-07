package com.github.theredbrain.foodoverhaulxfarmersdelight.block;

import com.github.theredbrain.foodoverhaul.block.GenericFoodBlock;
import com.github.theredbrain.foodoverhaul.block.entity.FoodBlockEntity;
import com.mojang.serialization.MapCodec;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.stats.Stats;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.phys.shapes.BooleanOp;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import vectorwing.farmersdelight.common.registry.ModParticleTypes;

public class OverhauledGleamingSaladBlock extends GenericFoodBlock {
	public static final MapCodec<OverhauledGleamingSaladBlock> CODEC = simpleCodec(OverhauledGleamingSaladBlock::new);

	public static final IntegerProperty BITES;
	protected static final VoxelShape PLATE_SHAPE = Block.box(1.0, 0.0, 1.0, 15.0, 2.0, 15.0);
	protected static final VoxelShape FOOD_SHAPE;

	@Override
	protected MapCodec<OverhauledGleamingSaladBlock> codec() {
		return CODEC;
	}

	public OverhauledGleamingSaladBlock(final Properties properties) {
		super(properties);
		this.registerDefaultState(this.stateDefinition.any().setValue(BITES, 0));
	}

	@Override
	protected void createBlockStateDefinition(final StateDefinition.Builder<Block, BlockState> builder) {
		super.createBlockStateDefinition(builder);
		builder.add(BITES);
	}

	@Override
	protected VoxelShape getShape(final BlockState state, final BlockGetter level, final BlockPos pos, final CollisionContext context) {
		return state.getValue(BITES) >= getMaxBites() - 1 ? PLATE_SHAPE : FOOD_SHAPE;
	}

	@Override
	protected void onSuccessfulInteraction(LevelAccessor world, BlockPos pos, BlockState state, FoodBlockEntity foodBlockEntity, Player player) {

		super.onSuccessfulInteraction(world, pos, state, foodBlockEntity, player);

		player.awardStat(Stats.EAT_CAKE_SLICE);
		int i = state.getValue(BITES);
		world.gameEvent(player, GameEvent.EAT, pos);
		if (!foodBlockEntity.getFoodBlockData().infinite_uses()) {
			if (i < getMaxBites() - 1) {
				world.setBlock(pos, state.setValue(BITES, i + 1), Block.UPDATE_ALL);
			} else {
				world.removeBlock(pos, false);
				world.gameEvent(player, GameEvent.BLOCK_DESTROY, pos);
			}
		}
	}

	protected void onSuccessfulItemInteraction(LevelAccessor world, BlockPos pos, BlockState state, FoodBlockEntity foodBlockEntity, Player player) {

		super.onSuccessfulItemInteraction(world, pos, state, foodBlockEntity, player);

		player.awardStat(Stats.EAT_CAKE_SLICE);
		int i = state.getValue(BITES);
		world.playSound(player, pos, SoundEvents.WOOL_BREAK, SoundSource.BLOCKS, 1.0F, 1.0F);
		world.gameEvent(player, GameEvent.EAT, pos);
		if (!foodBlockEntity.getFoodBlockData().infinite_uses()) {
			if (i < this.getMaxBites() - 1) {
				world.setBlock(pos, state.setValue(BITES, i + 1), Block.UPDATE_ALL);
			} else {
				world.removeBlock(pos, false);
				world.gameEvent(player, GameEvent.BLOCK_DESTROY, pos);
			}
		}
	}

	@Override
	protected boolean canPlayerInteract(LevelAccessor world, BlockPos pos, BlockState state, FoodBlockEntity foodBlockEntity, Player player) {
		return super.canPlayerInteract(world, pos, state, foodBlockEntity, player) && state.getValue(BITES) < this.getMaxBites() - 1;
	}

	@Override
	protected void onRecoveryTick(Level world, BlockPos pos, BlockState state) {

		int i = state.getValue(BITES);
		if (i > 0) {
			world.setBlock(pos, state.setValue(BITES, i - 1), Block.UPDATE_ALL);
		}
	}

	public int getMaxBites() {
		return 5;
	}

	@Override
	protected int getAnalogOutputSignal(final BlockState state, final Level level, final BlockPos pos, final Direction direction) {
		return this.getMaxBites() - state.getValue(BITES);
	}

	@Override
	public void animateTick(BlockState state, Level level, BlockPos pos, RandomSource random) {
		int bites = state.getValue(BITES);
		if (bites < getMaxBites() - 1) {
			if (random.nextFloat() < 0.05F * (float)getMaxBites() - bites) {
				double x = (double)pos.getX() + (double)0.5F + (random.nextDouble() * (double)0.5F - (double)0.25F);
				double y = (double)pos.getY() + (double)0.5F;
				double z = (double)pos.getZ() + (double)0.5F + (random.nextDouble() * (double)0.5F - (double)0.25F);
				level.addParticle((ParticleOptions) ModParticleTypes.SPARKLE.get(), x, y, z, (double)0.0F, (double)0.0F, (double)0.0F);
			}

		}
	}

	static {
		BITES = IntegerProperty.create("bites", 0, 4);
		FOOD_SHAPE = Shapes.joinUnoptimized(PLATE_SHAPE, Block.box(2.0, 2.0, 2.0, 14.0, 8.0, 14.0), BooleanOp.OR);
	}
}
