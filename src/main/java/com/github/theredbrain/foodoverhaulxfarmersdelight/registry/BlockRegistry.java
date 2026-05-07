package com.github.theredbrain.foodoverhaulxfarmersdelight.registry;

import com.github.theredbrain.foodoverhaul.FoodOverhaul;
import com.github.theredbrain.foodoverhaul.block.OverhauledPieBlock;
import com.github.theredbrain.foodoverhaul.block.entity.FoodBlockEntity;
import com.github.theredbrain.foodoverhaul.component.type.FoodBlockDataComponent;
import com.github.theredbrain.foodoverhaul.registry.EntityRegistry;
import com.github.theredbrain.foodoverhaul.registry.FoodOverhaulDataComponents;
import com.github.theredbrain.foodoverhaulvanillafoods.FoodOverhaulVanillaFoods;
import com.github.theredbrain.foodoverhaulxfarmersdelight.FoodOverhaulXFarmersDelight;
import com.github.theredbrain.foodoverhaulxfarmersdelight.block.OverhauledGlazedHamBlock;
import com.github.theredbrain.foodoverhaulxfarmersdelight.block.OverhauledGleamingSaladBlock;
import com.github.theredbrain.foodoverhaulxfarmersdelight.block.OverhauledRoastChickenBlock;
import com.github.theredbrain.foodoverhaulxfarmersdelight.block.OverhauledShepherdsPieBlock;
import com.github.theredbrain.foodoverhaulxfarmersdelight.block.OverhauledStuffedPumpkinBlock;
import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.PushReaction;

import java.util.List;

public class BlockRegistry {

	public static ResourceKey<Block> OVERHAULED_APPLE_PIE_BLOCK_KEY = ResourceKey.create(Registries.BLOCK, FoodOverhaulXFarmersDelight.identifier("overhauled_apple_pie"));
	public static ResourceKey<Item> OVERHAULED_APPLE_PIE_ITEM_KEY = ResourceKey.create(Registries.ITEM, FoodOverhaulXFarmersDelight.identifier("overhauled_apple_pie"));
	public static FoodBlockEntity.FoodBlockData OVERHAULED_APPLE_PIE_FOOD_BLOCK_DATA = new FoodBlockEntity.FoodBlockData(
			List.of(
					new MobEffectInstance(
							FoodOverhaulXFarmersDelight.APPLE_PIE_FOOD_EFFECT,
							30000,
							0,
							false,
							false,
							true
					)
			),
			"farmersdelight:apple_pie_slice",
			"#farmersdelight:tools/knives",
			"",
			"",
			0,
			false
	);
	public static Block OVERHAULED_APPLE_PIE = registerBlockWithFoodBlockData(OVERHAULED_APPLE_PIE_FOOD_BLOCK_DATA, OVERHAULED_APPLE_PIE_BLOCK_KEY, OVERHAULED_APPLE_PIE_ITEM_KEY, new OverhauledPieBlock(BlockBehaviour.Properties.of().setId(OVERHAULED_APPLE_PIE_BLOCK_KEY).forceSolidOn().strength(0.5F).sound(SoundType.WOOL).pushReaction(PushReaction.DESTROY)), List.of(FoodOverhaul.CREATIVE_MODE_TAB_KEY));

	public static ResourceKey<Block> OVERHAULED_CHOCOLATE_PIE_BLOCK_KEY = ResourceKey.create(Registries.BLOCK, FoodOverhaulXFarmersDelight.identifier("overhauled_chocolate_pie"));
	public static ResourceKey<Item> OVERHAULED_CHOCOLATE_PIE_ITEM_KEY = ResourceKey.create(Registries.ITEM, FoodOverhaulXFarmersDelight.identifier("overhauled_chocolate_pie"));
	public static FoodBlockEntity.FoodBlockData OVERHAULED_CHOCOLATE_PIE_FOOD_BLOCK_DATA = new FoodBlockEntity.FoodBlockData(
			List.of(
					new MobEffectInstance(
							FoodOverhaulXFarmersDelight.CHOCOLATE_PIE_FOOD_EFFECT,
							30000,
							0,
							false,
							false,
							true
					)
			),
			"farmersdelight:chocolate_pie_slice",
			"#farmersdelight:tools/knives",
			"",
			"",
			0,
			false
	);
	public static Block OVERHAULED_CHOCOLATE_PIE = registerBlockWithFoodBlockData(OVERHAULED_CHOCOLATE_PIE_FOOD_BLOCK_DATA, OVERHAULED_CHOCOLATE_PIE_BLOCK_KEY, OVERHAULED_CHOCOLATE_PIE_ITEM_KEY, new OverhauledPieBlock(BlockBehaviour.Properties.of().setId(OVERHAULED_CHOCOLATE_PIE_BLOCK_KEY).forceSolidOn().strength(0.5F).sound(SoundType.WOOL).pushReaction(PushReaction.DESTROY)), List.of(FoodOverhaul.CREATIVE_MODE_TAB_KEY));

	public static ResourceKey<Block> OVERHAULED_GLEAMING_SALAD_BLOCK_KEY = ResourceKey.create(Registries.BLOCK, FoodOverhaulXFarmersDelight.identifier("overhauled_gleaming_salad"));
	public static ResourceKey<Item> OVERHAULED_GLEAMING_SALAD_ITEM_KEY = ResourceKey.create(Registries.ITEM, FoodOverhaulXFarmersDelight.identifier("overhauled_gleaming_salad"));
	public static FoodBlockEntity.FoodBlockData OVERHAULED_GLEAMING_SALAD_FOOD_BLOCK_DATA = new FoodBlockEntity.FoodBlockData(
			List.of(
					new MobEffectInstance(
							FoodOverhaulXFarmersDelight.GLEAMING_SALAD_FOOD_EFFECT,
							30000,
							0,
							false,
							false,
							true
					),
					new MobEffectInstance(
							MobEffects.GLOWING,
							30000,
							0,
							false,
							false,
							true
					)
			),
			"farmersdelight:gleaming_salad",
			"minecraft:bowl",
			"",
			"",
			0,
			false
	);
	public static Block OVERHAULED_GLEAMING_SALAD = registerBlockWithFoodBlockData(OVERHAULED_GLEAMING_SALAD_FOOD_BLOCK_DATA, OVERHAULED_GLEAMING_SALAD_BLOCK_KEY, OVERHAULED_GLEAMING_SALAD_ITEM_KEY, new OverhauledGleamingSaladBlock(BlockBehaviour.Properties.of().setId(OVERHAULED_GLEAMING_SALAD_BLOCK_KEY).forceSolidOn().strength(0.5F).sound(SoundType.WOOL).pushReaction(PushReaction.DESTROY)), List.of(FoodOverhaul.CREATIVE_MODE_TAB_KEY));

	public static ResourceKey<Block> OVERHAULED_HONEY_GLAZED_HAM_BLOCK_KEY = ResourceKey.create(Registries.BLOCK, FoodOverhaulXFarmersDelight.identifier("overhauled_honey_glazed_ham"));
	public static ResourceKey<Item> OVERHAULED_HONEY_GLAZED_HAM_ITEM_KEY = ResourceKey.create(Registries.ITEM, FoodOverhaulXFarmersDelight.identifier("overhauled_honey_glazed_ham"));
	public static FoodBlockEntity.FoodBlockData OVERHAULED_HONEY_GLAZED_HAM_FOOD_BLOCK_DATA = new FoodBlockEntity.FoodBlockData(
			List.of(
					new MobEffectInstance(
							FoodOverhaulXFarmersDelight.HONEY_GLAZED_HAM_FOOD_EFFECT,
							30000,
							0,
							false,
							false,
							true
					)
			),
			"farmersdelight:honey_glazed_ham",
			"minecraft:bowl",
			"",
			"",
			0,
			false
	);
	public static Block OVERHAULED_HONEY_GLAZED_HAM = registerBlockWithFoodBlockData(OVERHAULED_HONEY_GLAZED_HAM_FOOD_BLOCK_DATA, OVERHAULED_HONEY_GLAZED_HAM_BLOCK_KEY, OVERHAULED_HONEY_GLAZED_HAM_ITEM_KEY, new OverhauledGlazedHamBlock(BlockBehaviour.Properties.of().setId(OVERHAULED_HONEY_GLAZED_HAM_BLOCK_KEY).forceSolidOn().strength(0.5F).sound(SoundType.WOOL).pushReaction(PushReaction.DESTROY)), List.of(FoodOverhaul.CREATIVE_MODE_TAB_KEY));

	public static ResourceKey<Block> OVERHAULED_PUMPKIN_PIE_BLOCK_KEY = ResourceKey.create(Registries.BLOCK, FoodOverhaulXFarmersDelight.identifier("overhauled_pumpkin_pie"));
	public static ResourceKey<Item> OVERHAULED_PUMPKIN_PIE_ITEM_KEY = ResourceKey.create(Registries.ITEM, FoodOverhaulXFarmersDelight.identifier("overhauled_pumpkin_pie"));
	public static FoodBlockEntity.FoodBlockData OVERHAULED_PUMPKIN_PIE_FOOD_BLOCK_DATA = new FoodBlockEntity.FoodBlockData(
			List.of(
					new MobEffectInstance(
							FoodOverhaulVanillaFoods.PUMPKIN_PIE_FOOD_EFFECT,
							30000,
							0,
							false,
							false,
							true
					)
			),
			"farmersdelight:pumpkin_pie_slice",
			"#farmersdelight:tools/knives",
			"",
			"",
			0,
			false
	);
	public static Block OVERHAULED_PUMPKIN_PIE = registerBlockWithFoodBlockData(OVERHAULED_PUMPKIN_PIE_FOOD_BLOCK_DATA, OVERHAULED_PUMPKIN_PIE_BLOCK_KEY, OVERHAULED_PUMPKIN_PIE_ITEM_KEY, new OverhauledGlazedHamBlock(BlockBehaviour.Properties.of().setId(OVERHAULED_PUMPKIN_PIE_BLOCK_KEY).forceSolidOn().strength(0.5F).sound(SoundType.WOOL).pushReaction(PushReaction.DESTROY)), List.of(FoodOverhaul.CREATIVE_MODE_TAB_KEY));

	public static ResourceKey<Block> OVERHAULED_ROAST_CHICKEN_BLOCK_KEY = ResourceKey.create(Registries.BLOCK, FoodOverhaulXFarmersDelight.identifier("overhauled_roast_chicken"));
	public static ResourceKey<Item> OVERHAULED_ROAST_CHICKEN_ITEM_KEY = ResourceKey.create(Registries.ITEM, FoodOverhaulXFarmersDelight.identifier("overhauled_roast_chicken"));
	public static FoodBlockEntity.FoodBlockData OVERHAULED_ROAST_CHICKEN_FOOD_BLOCK_DATA = new FoodBlockEntity.FoodBlockData(
			List.of(
					new MobEffectInstance(
							FoodOverhaulXFarmersDelight.ROAST_CHICKEN_FOOD_EFFECT,
							30000,
							0,
							false,
							false,
							true
					)
			),
			"farmersdelight:roast_chicken",
			"minecraft:bowl",
			"",
			"",
			0,
			false
	);
	public static Block OVERHAULED_ROAST_CHICKEN = registerBlockWithFoodBlockData(OVERHAULED_ROAST_CHICKEN_FOOD_BLOCK_DATA, OVERHAULED_ROAST_CHICKEN_BLOCK_KEY, OVERHAULED_ROAST_CHICKEN_ITEM_KEY, new OverhauledRoastChickenBlock(BlockBehaviour.Properties.of().setId(OVERHAULED_ROAST_CHICKEN_BLOCK_KEY).forceSolidOn().strength(0.5F).sound(SoundType.WOOL).pushReaction(PushReaction.DESTROY)), List.of(FoodOverhaul.CREATIVE_MODE_TAB_KEY));

	public static ResourceKey<Block> OVERHAULED_SHEPHERDS_PIE_BLOCK_KEY = ResourceKey.create(Registries.BLOCK, FoodOverhaulXFarmersDelight.identifier("overhauled_shepherds_pie"));
	public static ResourceKey<Item> OVERHAULED_SHEPHERDS_PIE_ITEM_KEY = ResourceKey.create(Registries.ITEM, FoodOverhaulXFarmersDelight.identifier("overhauled_shepherds_pie"));
	public static FoodBlockEntity.FoodBlockData OVERHAULED_SHEPHERDS_PIE_FOOD_BLOCK_DATA = new FoodBlockEntity.FoodBlockData(
			List.of(
					new MobEffectInstance(
							FoodOverhaulXFarmersDelight.SHEPHERDS_PIE_FOOD_EFFECT,
							30000,
							0,
							false,
							false,
							true
					)
			),
			"farmersdelight:shepherds_pie",
			"minecraft:bowl",
			"",
			"",
			0,
			false
	);
	public static Block OVERHAULED_SHEPHERDS_PIE = registerBlockWithFoodBlockData(OVERHAULED_SHEPHERDS_PIE_FOOD_BLOCK_DATA, OVERHAULED_SHEPHERDS_PIE_BLOCK_KEY, OVERHAULED_SHEPHERDS_PIE_ITEM_KEY, new OverhauledShepherdsPieBlock(BlockBehaviour.Properties.of().setId(OVERHAULED_SHEPHERDS_PIE_BLOCK_KEY).forceSolidOn().strength(0.5F).sound(SoundType.WOOL).pushReaction(PushReaction.DESTROY)), List.of(FoodOverhaul.CREATIVE_MODE_TAB_KEY));

	public static ResourceKey<Block> OVERHAULED_STUFFED_PUMPKIN_BLOCK_KEY = ResourceKey.create(Registries.BLOCK, FoodOverhaulXFarmersDelight.identifier("overhauled_stuffed_pumpkin"));
	public static ResourceKey<Item> OVERHAULED_STUFFED_PUMPKIN_ITEM_KEY = ResourceKey.create(Registries.ITEM, FoodOverhaulXFarmersDelight.identifier("overhauled_stuffed_pumpkin"));
	public static FoodBlockEntity.FoodBlockData OVERHAULED_STUFFED_PUMPKIN_FOOD_BLOCK_DATA = new FoodBlockEntity.FoodBlockData(
			List.of(
					new MobEffectInstance(
							FoodOverhaulXFarmersDelight.STUFFED_PUMPKIN_FOOD_EFFECT,
							30000,
							0,
							false,
							false,
							true
					)
			),
			"farmersdelight:stuffed_pumpkin",
			"minecraft:bowl",
			"",
			"",
			0,
			false
	);
	public static Block OVERHAULED_STUFFED_PUMPKIN = registerBlockWithFoodBlockData(OVERHAULED_STUFFED_PUMPKIN_FOOD_BLOCK_DATA, OVERHAULED_STUFFED_PUMPKIN_BLOCK_KEY, OVERHAULED_STUFFED_PUMPKIN_ITEM_KEY, new OverhauledStuffedPumpkinBlock(BlockBehaviour.Properties.of().setId(OVERHAULED_STUFFED_PUMPKIN_BLOCK_KEY).forceSolidOn().strength(0.5F).sound(SoundType.WOOL).pushReaction(PushReaction.DESTROY)), List.of(FoodOverhaul.CREATIVE_MODE_TAB_KEY));

	public static ResourceKey<Block> OVERHAULED_SWEET_BERRY_CHEESECAKE_BLOCK_KEY = ResourceKey.create(Registries.BLOCK, FoodOverhaulXFarmersDelight.identifier("overhauled_sweet_berry_cheesecake"));
	public static ResourceKey<Item> OVERHAULED_SWEET_BERRY_CHEESECAKE_ITEM_KEY = ResourceKey.create(Registries.ITEM, FoodOverhaulXFarmersDelight.identifier("overhauled_sweet_berry_cheesecake"));
	public static FoodBlockEntity.FoodBlockData OVERHAULED_SWEET_BERRY_CHEESECAKE_FOOD_BLOCK_DATA = new FoodBlockEntity.FoodBlockData(
			List.of(
					new MobEffectInstance(
							FoodOverhaulXFarmersDelight.SWEET_BERRY_CHEESECAKE_FOOD_EFFECT,
							30000,
							0,
							false,
							false,
							true
					)
			),
			"farmersdelight:sweet_berry_cheesecake_slice",
			"#farmersdelight:tools/knives",
			"",
			"",
			0,
			false
	);
	public static Block OVERHAULED_SWEET_BERRY_CHEESECAKE = registerBlockWithFoodBlockData(OVERHAULED_SWEET_BERRY_CHEESECAKE_FOOD_BLOCK_DATA, OVERHAULED_SWEET_BERRY_CHEESECAKE_BLOCK_KEY, OVERHAULED_SWEET_BERRY_CHEESECAKE_ITEM_KEY, new OverhauledPieBlock(BlockBehaviour.Properties.of().setId(OVERHAULED_SWEET_BERRY_CHEESECAKE_BLOCK_KEY).forceSolidOn().strength(0.5F).sound(SoundType.WOOL).pushReaction(PushReaction.DESTROY)), List.of(FoodOverhaul.CREATIVE_MODE_TAB_KEY));

//	public static final Block OVERHAULED_RICE_ROLL_MEDLEY_BLOCK; // TODO

	public static void init() {
		EntityRegistry.FOOD_BLOCK_ENTITY.addValidBlock(OVERHAULED_APPLE_PIE);
		EntityRegistry.FOOD_BLOCK_ENTITY.addValidBlock(OVERHAULED_CHOCOLATE_PIE);
		EntityRegistry.FOOD_BLOCK_ENTITY.addValidBlock(OVERHAULED_GLEAMING_SALAD);
		EntityRegistry.FOOD_BLOCK_ENTITY.addValidBlock(OVERHAULED_HONEY_GLAZED_HAM);
		EntityRegistry.FOOD_BLOCK_ENTITY.addValidBlock(OVERHAULED_PUMPKIN_PIE);
		EntityRegistry.FOOD_BLOCK_ENTITY.addValidBlock(OVERHAULED_ROAST_CHICKEN);
		EntityRegistry.FOOD_BLOCK_ENTITY.addValidBlock(OVERHAULED_SHEPHERDS_PIE);
		EntityRegistry.FOOD_BLOCK_ENTITY.addValidBlock(OVERHAULED_STUFFED_PUMPKIN);
		EntityRegistry.FOOD_BLOCK_ENTITY.addValidBlock(OVERHAULED_SWEET_BERRY_CHEESECAKE);
	}

	private static Block registerBlockWithFoodBlockData(FoodBlockEntity.FoodBlockData foodBlockData, ResourceKey<Block> block_key, ResourceKey<Item> item_key, Block block, List<ResourceKey<CreativeModeTab>> itemGroupList) {
		Registry.register(BuiltInRegistries.ITEM, item_key, new BlockItem(block, new Item.Properties().setId(item_key).component(FoodOverhaulDataComponents.FOOD_BLOCK_DATA, new FoodBlockDataComponent(foodBlockData)).stacksTo(1)));
		for (ResourceKey<CreativeModeTab> itemGroup : itemGroupList) {
			CreativeModeTabEvents.modifyOutputEvent(itemGroup).register(content -> content.accept(block));
		}
		return Registry.register(BuiltInRegistries.BLOCK, block_key, block);
	}
}
