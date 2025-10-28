package com.github.theredbrain.foodoverhaulxfarmersdelight.registry;

import com.github.theredbrain.foodoverhaul.FoodOverhaul;
import com.github.theredbrain.foodoverhaul.block.OverhauledPieBlock;
import com.github.theredbrain.foodoverhaul.block.entity.FoodBlockEntity;
import com.github.theredbrain.foodoverhaul.component.type.FoodBlockDataComponent;
import com.github.theredbrain.foodoverhaul.registry.EntityRegistry;
import com.github.theredbrain.foodoverhaulxfarmersdelight.FoodOverhaulXFarmersDelight;
import com.github.theredbrain.foodoverhaulxfarmersdelight.block.OverhauledGlazedHamBlock;
import com.github.theredbrain.foodoverhaulxfarmersdelight.block.OverhauledRoastChickenBlock;
import com.github.theredbrain.foodoverhaulxfarmersdelight.block.OverhauledShepherdsPieBlock;
import com.github.theredbrain.foodoverhaulxfarmersdelight.block.OverhauledStuffedPumpkinBlock;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.block.AbstractBlock;
import net.minecraft.block.Block;
import net.minecraft.block.piston.PistonBehavior;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroup;
import net.minecraft.item.ItemGroups;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.sound.BlockSoundGroup;

import java.util.List;

public class BlockRegistry {

	public static RegistryKey<Block> OVERHAULED_APPLE_PIE_BLOCK_KEY = RegistryKey.of(RegistryKeys.BLOCK, FoodOverhaulXFarmersDelight.identifier("overhauled_apple_pie"));
	public static RegistryKey<Item> OVERHAULED_APPLE_PIE_ITEM_KEY = RegistryKey.of(RegistryKeys.ITEM, FoodOverhaulXFarmersDelight.identifier("overhauled_apple_pie"));
	public static FoodBlockEntity.FoodBlockData OVERHAULED_APPLE_PIE_FOOD_BLOCK_DATA = new FoodBlockEntity.FoodBlockData(
			"foodoverhaulxfarmersdelight:apple_pie_food_effect",
			30000,
			0,
			false,
			false,
			true,
			"farmersdelight:apple_pie_slice",
			"#farmersdelight:tools/knives",
			"",
			"",
			0,
			false
	);
	public static Block OVERHAULED_APPLE_PIE = registerBlockWithFoodBlockData(OVERHAULED_APPLE_PIE_FOOD_BLOCK_DATA, OVERHAULED_APPLE_PIE_BLOCK_KEY, OVERHAULED_APPLE_PIE_ITEM_KEY, new OverhauledPieBlock(AbstractBlock.Settings.create().registryKey(OVERHAULED_APPLE_PIE_BLOCK_KEY).solid().strength(0.5F).sounds(BlockSoundGroup.WOOL).pistonBehavior(PistonBehavior.DESTROY)), List.of(ItemGroups.FOOD_AND_DRINK));
	
	public static RegistryKey<Block> OVERHAULED_SWEET_BERRY_CHEESECAKE_BLOCK_KEY = RegistryKey.of(RegistryKeys.BLOCK, FoodOverhaulXFarmersDelight.identifier("overhauled_sweet_berry_cheesecake"));
	public static RegistryKey<Item> OVERHAULED_SWEET_BERRY_CHEESECAKE_ITEM_KEY = RegistryKey.of(RegistryKeys.ITEM, FoodOverhaulXFarmersDelight.identifier("overhauled_sweet_berry_cheesecake"));
	public static FoodBlockEntity.FoodBlockData OVERHAULED_SWEET_BERRY_CHEESECAKE_FOOD_BLOCK_DATA = new FoodBlockEntity.FoodBlockData(
			"foodoverhaulxfarmersdelight:sweet_berry_cheesecake_food_effect",
			30000,
			0,
			false,
			false,
			true,
			"farmersdelight:sweet_berry_cheesecake_slice",
			"#farmersdelight:tools/knives",
			"",
			"",
			0,
			false
	);
	public static Block OVERHAULED_SWEET_BERRY_CHEESECAKE = registerBlockWithFoodBlockData(OVERHAULED_SWEET_BERRY_CHEESECAKE_FOOD_BLOCK_DATA, OVERHAULED_SWEET_BERRY_CHEESECAKE_BLOCK_KEY, OVERHAULED_SWEET_BERRY_CHEESECAKE_ITEM_KEY, new OverhauledPieBlock(AbstractBlock.Settings.create().registryKey(OVERHAULED_SWEET_BERRY_CHEESECAKE_BLOCK_KEY).solid().strength(0.5F).sounds(BlockSoundGroup.WOOL).pistonBehavior(PistonBehavior.DESTROY)), List.of(ItemGroups.FOOD_AND_DRINK));
	
	public static RegistryKey<Block> OVERHAULED_CHOCOLATE_PIE_BLOCK_KEY = RegistryKey.of(RegistryKeys.BLOCK, FoodOverhaulXFarmersDelight.identifier("overhauled_chocolate_pie"));
	public static RegistryKey<Item> OVERHAULED_CHOCOLATE_PIE_ITEM_KEY = RegistryKey.of(RegistryKeys.ITEM, FoodOverhaulXFarmersDelight.identifier("overhauled_chocolate_pie"));
	public static FoodBlockEntity.FoodBlockData OVERHAULED_CHOCOLATE_PIE_FOOD_BLOCK_DATA = new FoodBlockEntity.FoodBlockData(
			"foodoverhaulxfarmersdelight:chocolate_pie_food_effect",
			30000,
			0,
			false,
			false,
			true,
			"farmersdelight:chocolate_pie_slice",
			"#farmersdelight:tools/knives",
			"",
			"",
			0,
			false
	);
	public static Block OVERHAULED_CHOCOLATE_PIE = registerBlockWithFoodBlockData(OVERHAULED_CHOCOLATE_PIE_FOOD_BLOCK_DATA, OVERHAULED_CHOCOLATE_PIE_BLOCK_KEY, OVERHAULED_CHOCOLATE_PIE_ITEM_KEY, new OverhauledPieBlock(AbstractBlock.Settings.create().registryKey(OVERHAULED_CHOCOLATE_PIE_BLOCK_KEY).solid().strength(0.5F).sounds(BlockSoundGroup.WOOL).pistonBehavior(PistonBehavior.DESTROY)), List.of(ItemGroups.FOOD_AND_DRINK));

	public static RegistryKey<Block> OVERHAULED_ROAST_CHICKEN_BLOCK_KEY = RegistryKey.of(RegistryKeys.BLOCK, FoodOverhaulXFarmersDelight.identifier("overhauled_roast_chicken"));
	public static RegistryKey<Item> OVERHAULED_ROAST_CHICKEN_ITEM_KEY = RegistryKey.of(RegistryKeys.ITEM, FoodOverhaulXFarmersDelight.identifier("overhauled_roast_chicken"));
	public static FoodBlockEntity.FoodBlockData OVERHAULED_ROAST_CHICKEN_FOOD_BLOCK_DATA = new FoodBlockEntity.FoodBlockData(
			"foodoverhaulxfarmersdelight:roast_chicken_food_effect",
			30000,
			0,
			false,
			false,
			true,
			"farmersdelight:roast_chicken",
			"minecraft:bowl",
			"",
			"",
			0,
			false
	);
	public static Block OVERHAULED_ROAST_CHICKEN = registerBlockWithFoodBlockData(OVERHAULED_ROAST_CHICKEN_FOOD_BLOCK_DATA, OVERHAULED_ROAST_CHICKEN_BLOCK_KEY, OVERHAULED_ROAST_CHICKEN_ITEM_KEY, new OverhauledRoastChickenBlock(AbstractBlock.Settings.create().registryKey(OVERHAULED_ROAST_CHICKEN_BLOCK_KEY).solid().strength(0.5F).sounds(BlockSoundGroup.WOOL).pistonBehavior(PistonBehavior.DESTROY)), List.of(ItemGroups.FOOD_AND_DRINK));

	public static RegistryKey<Block> OVERHAULED_STUFFED_PUMPKIN_BLOCK_KEY = RegistryKey.of(RegistryKeys.BLOCK, FoodOverhaulXFarmersDelight.identifier("overhauled_stuffed_pumpkin"));
	public static RegistryKey<Item> OVERHAULED_STUFFED_PUMPKIN_ITEM_KEY = RegistryKey.of(RegistryKeys.ITEM, FoodOverhaulXFarmersDelight.identifier("overhauled_stuffed_pumpkin"));
	public static FoodBlockEntity.FoodBlockData OVERHAULED_STUFFED_PUMPKIN_FOOD_BLOCK_DATA = new FoodBlockEntity.FoodBlockData(
			"foodoverhaulxfarmersdelight:stuffed_pumpkin_food_effect",
			30000,
			0,
			false,
			false,
			true,
			"farmersdelight:stuffed_pumpkin",
			"minecraft:bowl",
			"",
			"",
			0,
			false
	);
	public static Block OVERHAULED_STUFFED_PUMPKIN = registerBlockWithFoodBlockData(OVERHAULED_STUFFED_PUMPKIN_FOOD_BLOCK_DATA, OVERHAULED_STUFFED_PUMPKIN_BLOCK_KEY, OVERHAULED_STUFFED_PUMPKIN_ITEM_KEY, new OverhauledStuffedPumpkinBlock(AbstractBlock.Settings.create().registryKey(OVERHAULED_STUFFED_PUMPKIN_BLOCK_KEY).solid().strength(0.5F).sounds(BlockSoundGroup.WOOL).pistonBehavior(PistonBehavior.DESTROY)), List.of(ItemGroups.FOOD_AND_DRINK));

	public static RegistryKey<Block> OVERHAULED_HONEY_GLAZED_HAM_BLOCK_KEY = RegistryKey.of(RegistryKeys.BLOCK, FoodOverhaulXFarmersDelight.identifier("overhauled_honey_glazed_ham"));
	public static RegistryKey<Item> OVERHAULED_HONEY_GLAZED_HAM_ITEM_KEY = RegistryKey.of(RegistryKeys.ITEM, FoodOverhaulXFarmersDelight.identifier("overhauled_honey_glazed_ham"));
	public static FoodBlockEntity.FoodBlockData OVERHAULED_HONEY_GLAZED_HAM_FOOD_BLOCK_DATA = new FoodBlockEntity.FoodBlockData(
			"foodoverhaulxfarmersdelight:honey_glazed_ham_food_effect",
			30000,
			0,
			false,
			false,
			true,
			"farmersdelight:honey_glazed_ham",
			"minecraft:bowl",
			"",
			"",
			0,
			false
	);
	public static Block OVERHAULED_HONEY_GLAZED_HAM = registerBlockWithFoodBlockData(OVERHAULED_HONEY_GLAZED_HAM_FOOD_BLOCK_DATA, OVERHAULED_HONEY_GLAZED_HAM_BLOCK_KEY, OVERHAULED_HONEY_GLAZED_HAM_ITEM_KEY, new OverhauledGlazedHamBlock(AbstractBlock.Settings.create().registryKey(OVERHAULED_HONEY_GLAZED_HAM_BLOCK_KEY).solid().strength(0.5F).sounds(BlockSoundGroup.WOOL).pistonBehavior(PistonBehavior.DESTROY)), List.of(ItemGroups.FOOD_AND_DRINK));

	public static RegistryKey<Block> OVERHAULED_SHEPHERDS_PIE_BLOCK_KEY = RegistryKey.of(RegistryKeys.BLOCK, FoodOverhaulXFarmersDelight.identifier("overhauled_shepherds_pie"));
	public static RegistryKey<Item> OVERHAULED_SHEPHERDS_PIE_ITEM_KEY = RegistryKey.of(RegistryKeys.ITEM, FoodOverhaulXFarmersDelight.identifier("overhauled_shepherds_pie"));
	public static FoodBlockEntity.FoodBlockData OVERHAULED_SHEPHERDS_PIE_FOOD_BLOCK_DATA = new FoodBlockEntity.FoodBlockData(
			"foodoverhaulxfarmersdelight:shepherds_pie_food_effect",
			30000,
			0,
			false,
			false,
			true,
			"farmersdelight:shepherds_pie",
			"minecraft:bowl",
			"",
			"",
			0,
			false
	);
	public static Block OVERHAULED_SHEPHERDS_PIE = registerBlockWithFoodBlockData(OVERHAULED_SHEPHERDS_PIE_FOOD_BLOCK_DATA, OVERHAULED_SHEPHERDS_PIE_BLOCK_KEY, OVERHAULED_SHEPHERDS_PIE_ITEM_KEY, new OverhauledShepherdsPieBlock(AbstractBlock.Settings.create().registryKey(OVERHAULED_SHEPHERDS_PIE_BLOCK_KEY).solid().strength(0.5F).sounds(BlockSoundGroup.WOOL).pistonBehavior(PistonBehavior.DESTROY)), List.of(ItemGroups.FOOD_AND_DRINK));

//	public static final Block OVERHAULED_RICE_ROLL_MEDLEY_BLOCK;

	public static void init() {
		EntityRegistry.FOOD_BLOCK_ENTITY.addSupportedBlock(OVERHAULED_APPLE_PIE);
		EntityRegistry.FOOD_BLOCK_ENTITY.addSupportedBlock(OVERHAULED_SWEET_BERRY_CHEESECAKE);
		EntityRegistry.FOOD_BLOCK_ENTITY.addSupportedBlock(OVERHAULED_CHOCOLATE_PIE);
		EntityRegistry.FOOD_BLOCK_ENTITY.addSupportedBlock(OVERHAULED_ROAST_CHICKEN);
		EntityRegistry.FOOD_BLOCK_ENTITY.addSupportedBlock(OVERHAULED_STUFFED_PUMPKIN);
		EntityRegistry.FOOD_BLOCK_ENTITY.addSupportedBlock(OVERHAULED_HONEY_GLAZED_HAM);
		EntityRegistry.FOOD_BLOCK_ENTITY.addSupportedBlock(OVERHAULED_SHEPHERDS_PIE);
	}

	private static Block registerBlockWithFoodBlockData(FoodBlockEntity.FoodBlockData foodBlockData, RegistryKey<Block> block_key, RegistryKey<Item> item_key, Block block, List<RegistryKey<ItemGroup>> itemGroupList) {
		Registry.register(Registries.ITEM, item_key, new BlockItem(block, new Item.Settings().registryKey(item_key).component(FoodOverhaul.FOOD_BLOCK_DATA, new FoodBlockDataComponent(foodBlockData)).maxCount(1)));
		for (RegistryKey<ItemGroup> itemGroup : itemGroupList) {
			ItemGroupEvents.modifyEntriesEvent(itemGroup).register(content -> content.add(block));
		}
		return Registry.register(Registries.BLOCK, block_key, block);
	}
}
