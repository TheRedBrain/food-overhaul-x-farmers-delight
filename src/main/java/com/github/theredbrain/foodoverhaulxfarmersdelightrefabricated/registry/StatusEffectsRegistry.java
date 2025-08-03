package com.github.theredbrain.foodoverhaulxfarmersdelightrefabricated.registry;

import com.github.theredbrain.foodoverhaul.effect.FoodStatusEffect;
import com.github.theredbrain.foodoverhaulxfarmersdelightrefabricated.FoodOverhaulXFarmersDelightRefabricated;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.entry.RegistryEntry;

public class StatusEffectsRegistry {
	public static final StatusEffect APPLE_CIDER_FOOD_EFFECT = new FoodStatusEffect();
	public static final StatusEffect APPLE_PIE_FOOD_EFFECT = new FoodStatusEffect();
	public static final StatusEffect BEACON_AND_EGGS_FOOD_EFFECT = new FoodStatusEffect();
	public static final StatusEffect BEACON_SANDWICH_FOOD_EFFECT = new FoodStatusEffect();
	public static final StatusEffect BAKED_COD_STEW_FOOD_EFFECT = new FoodStatusEffect();
	public static final StatusEffect BARBECUE_STICK_FOOD_EFFECT = new FoodStatusEffect();
	public static final StatusEffect BEEF_STEW_FOOD_EFFECT = new FoodStatusEffect();
	public static final StatusEffect BONE_BROTH_FOOD_EFFECT = new FoodStatusEffect();
	public static final StatusEffect CABBAGE_FOOD_EFFECT = new FoodStatusEffect();
	public static final StatusEffect CABBAGE_ROLLS_FOOD_EFFECT = new FoodStatusEffect();
	public static final StatusEffect CHICKEN_SANDWICH_FOOD_EFFECT = new FoodStatusEffect();
	public static final StatusEffect CHICKEN_SOUP_FOOD_EFFECT = new FoodStatusEffect();
	public static final StatusEffect CHOCOLATE_PIE_FOOD_EFFECT = new FoodStatusEffect();
	public static final StatusEffect COD_ROLL_FOOD_EFFECT = new FoodStatusEffect();
	public static final StatusEffect COOKED_RICE_FOOD_EFFECT = new FoodStatusEffect();
	public static final StatusEffect DUMPLINGS_FOOD_EFFECT = new FoodStatusEffect();
	public static final StatusEffect EGG_SANDWICH_FOOD_EFFECT = new FoodStatusEffect();
	public static final StatusEffect FISH_STEW_FOOD_EFFECT = new FoodStatusEffect();
	public static final StatusEffect FRIED_EGG_FOOD_EFFECT = new FoodStatusEffect();
	public static final StatusEffect FRIED_RICE_FOOD_EFFECT = new FoodStatusEffect();
	public static final StatusEffect FRUIT_SALAD_FOOD_EFFECT = new FoodStatusEffect();
	public static final StatusEffect GLOW_BERRY_CUSTARD_FOOD_EFFECT = new FoodStatusEffect();
	public static final StatusEffect GRILLED_SALMON_FOOD_EFFECT = new FoodStatusEffect();
	public static final StatusEffect HAM_FOOD_EFFECT = new FoodStatusEffect();
	public static final StatusEffect HAMBURGER_FOOD_EFFECT = new FoodStatusEffect();
	public static final StatusEffect HONEY_COOKIE_FOOD_EFFECT = new FoodStatusEffect();
	public static final StatusEffect HONEY_GLAZED_HAM_FOOD_EFFECT = new FoodStatusEffect();
	public static final StatusEffect HOT_COCOA_FOOD_EFFECT = new FoodStatusEffect();
	public static final StatusEffect KELP_ROLL_FOOD_EFFECT = new FoodStatusEffect();
	public static final StatusEffect MELON_JUICE_FOOD_EFFECT = new FoodStatusEffect();
	public static final StatusEffect MELON_POPSICLE_FOOD_EFFECT = new FoodStatusEffect();
	public static final StatusEffect MIXED_SALAD_FOOD_EFFECT = new FoodStatusEffect();
	public static final StatusEffect MUSHROOM_RICE_FOOD_EFFECT = new FoodStatusEffect();
	public static final StatusEffect MUTTON_WRAP_FOOD_EFFECT = new FoodStatusEffect();
	public static final StatusEffect NETHER_SALAD_FOOD_EFFECT = new FoodStatusEffect();
	public static final StatusEffect NOODLE_SOUP_FOOD_EFFECT = new FoodStatusEffect();
	public static final StatusEffect ONION_FOOD_EFFECT = new FoodStatusEffect();
	public static final StatusEffect PASTA_WITH_MEATBALLS_FOOD_EFFECT = new FoodStatusEffect();
	public static final StatusEffect PASTA_WITH_MUTTON_CHOP_FOOD_EFFECT = new FoodStatusEffect();
	public static final StatusEffect PUMPKIN_SLICE_FOOD_EFFECT = new FoodStatusEffect();
	public static final StatusEffect PUMPKIN_SOUP_FOOD_EFFECT = new FoodStatusEffect();
	public static final StatusEffect RATATOUILLE_FOOD_EFFECT = new FoodStatusEffect();
	public static final StatusEffect RAW_PASTA_FOOD_EFFECT = new FoodStatusEffect();
	public static final StatusEffect ROAST_CHICKEN_FOOD_EFFECT = new FoodStatusEffect();
	public static final StatusEffect ROASTED_MUTTON_CHOPS_FOOD_EFFECT = new FoodStatusEffect();
	public static final StatusEffect SALMON_ROLL_FOOD_EFFECT = new FoodStatusEffect();
	public static final StatusEffect SHEPHERDS_PIE_FOOD_EFFECT = new FoodStatusEffect();
	public static final StatusEffect SMOKED_HAM_FOOD_EFFECT = new FoodStatusEffect();
	public static final StatusEffect SQUID_INK_PASTA_FOOD_EFFECT = new FoodStatusEffect();
	public static final StatusEffect STEAK_AND_POTATOES_FOOD_EFFECT = new FoodStatusEffect();
	public static final StatusEffect STUFFED_POTATO_FOOD_EFFECT = new FoodStatusEffect();
	public static final StatusEffect STUFFED_PUMPKIN_FOOD_EFFECT = new FoodStatusEffect();
	public static final StatusEffect SWEET_BERRY_CHEESECAKE_FOOD_EFFECT = new FoodStatusEffect();
	public static final StatusEffect SWEET_BERRY_COOKIE_FOOD_EFFECT = new FoodStatusEffect();
	public static final StatusEffect TOMATO_FOOD_EFFECT = new FoodStatusEffect();
	public static final StatusEffect TOMATO_SAUCE_FOOD_EFFECT = new FoodStatusEffect();
	public static final StatusEffect VEGETABLE_NOODLES_FOOD_EFFECT = new FoodStatusEffect();
	public static final StatusEffect VEGETABLE_SOUP_FOOD_EFFECT = new FoodStatusEffect();

	public static void registerEffects() {

//		// region --- Attribute Modifiers ---
//		APPLE_FOOD_EFFECT
//				.addAttributeModifier(EntityAttributes.GENERIC_MAX_HEALTH, FoodOverhaulVanillaFoods.identifier("effect.apple_food_effect"), 5.0F, EntityAttributeModifier.Operation.ADD_VALUE)
//		;
//		BAKED_POTATO_FOOD_EFFECT
//				.addAttributeModifier(EntityAttributes.GENERIC_MAX_HEALTH, FoodOverhaulVanillaFoods.identifier("effect.baked_potato_food_effect"), 10.0F, EntityAttributeModifier.Operation.ADD_VALUE)
//		;
//		BEEF_FOOD_EFFECT
//				.addAttributeModifier(EntityAttributes.GENERIC_MAX_HEALTH, FoodOverhaulVanillaFoods.identifier("effect.beef_food_effect"), 5.0F, EntityAttributeModifier.Operation.ADD_VALUE)
//		;
//		BEETROOT_FOOD_EFFECT
//				.addAttributeModifier(EntityAttributes.GENERIC_MAX_HEALTH, FoodOverhaulVanillaFoods.identifier("effect.beetroot_food_effect"), 1.0F, EntityAttributeModifier.Operation.ADD_VALUE)
//		;
//		BEETROOT_SOUP_FOOD_EFFECT
//				.addAttributeModifier(EntityAttributes.GENERIC_MAX_HEALTH, FoodOverhaulVanillaFoods.identifier("effect.beetroot_soup_food_effect"), 15.0F, EntityAttributeModifier.Operation.ADD_VALUE)
//		;
//		BREAD_FOOD_EFFECT
//				.addAttributeModifier(EntityAttributes.GENERIC_MAX_HEALTH, FoodOverhaulVanillaFoods.identifier("effect.bread_food_effect"), 10.0F, EntityAttributeModifier.Operation.ADD_VALUE)
//		;
//		BROWN_MUSHROOM_FOOD_EFFECT
//				.addAttributeModifier(EntityAttributes.GENERIC_MAX_HEALTH, FoodOverhaulVanillaFoods.identifier("effect.brown_mushroom_food_effect"), 5.0F, EntityAttributeModifier.Operation.ADD_VALUE)
//		;
//		CAKE_FOOD_EFFECT
//				.addAttributeModifier(EntityAttributes.GENERIC_MAX_HEALTH, FoodOverhaulVanillaFoods.identifier("effect.cake_food_effect"), 10.0F, EntityAttributeModifier.Operation.ADD_VALUE)
//		;
//		CARROT_FOOD_EFFECT
//				.addAttributeModifier(EntityAttributes.GENERIC_MAX_HEALTH, FoodOverhaulVanillaFoods.identifier("effect.carrot_food_effect"), 5.0F, EntityAttributeModifier.Operation.ADD_VALUE)
//		;
//		CHICKEN_FOOD_EFFECT
//				.addAttributeModifier(EntityAttributes.GENERIC_MAX_HEALTH, FoodOverhaulVanillaFoods.identifier("effect.chicken_food_effect"), 5.0F, EntityAttributeModifier.Operation.ADD_VALUE)
//		;
//		CHORUS_FRUIT_FOOD_EFFECT
//				.addAttributeModifier(EntityAttributes.GENERIC_MAX_HEALTH, FoodOverhaulVanillaFoods.identifier("effect.chorus_fruit_food_effect"), 1.0F, EntityAttributeModifier.Operation.ADD_VALUE)
//		;
//		COCOA_BEANS_FOOD_EFFECT
//				.addAttributeModifier(EntityAttributes.GENERIC_MAX_HEALTH, FoodOverhaulVanillaFoods.identifier("effect.cocoa_beans_food_effect"), 5.0F, EntityAttributeModifier.Operation.ADD_VALUE)
//		;
//		COD_FOOD_EFFECT
//				.addAttributeModifier(EntityAttributes.GENERIC_MAX_HEALTH, FoodOverhaulVanillaFoods.identifier("effect.cod_food_effect"), 5.0F, EntityAttributeModifier.Operation.ADD_VALUE)
//		;
//		COOKED_BEEF_FOOD_EFFECT
//				.addAttributeModifier(EntityAttributes.GENERIC_MAX_HEALTH, FoodOverhaulVanillaFoods.identifier("effect.cooked_beef_food_effect"), 10.0F, EntityAttributeModifier.Operation.ADD_VALUE)
//		;
//		COOKED_CHICKEN_FOOD_EFFECT
//				.addAttributeModifier(EntityAttributes.GENERIC_MAX_HEALTH, FoodOverhaulVanillaFoods.identifier("effect.cooked_chicken_food_effect"), 10.0F, EntityAttributeModifier.Operation.ADD_VALUE)
//		;
//		COOKED_COD_FOOD_EFFECT
//				.addAttributeModifier(EntityAttributes.GENERIC_MAX_HEALTH, FoodOverhaulVanillaFoods.identifier("effect.cooked_cod_food_effect"), 10.0F, EntityAttributeModifier.Operation.ADD_VALUE)
//		;
//		COOKED_MUTTON_FOOD_EFFECT
//				.addAttributeModifier(EntityAttributes.GENERIC_MAX_HEALTH, FoodOverhaulVanillaFoods.identifier("effect.cooked_mutton_food_effect"), 10.0F, EntityAttributeModifier.Operation.ADD_VALUE)
//		;
//		COOKED_PORKCHOP_FOOD_EFFECT
//				.addAttributeModifier(EntityAttributes.GENERIC_MAX_HEALTH, FoodOverhaulVanillaFoods.identifier("effect.cooked_porkchop_food_effect"), 10.0F, EntityAttributeModifier.Operation.ADD_VALUE)
//		;
//		COOKED_RABBIT_FOOD_EFFECT
//				.addAttributeModifier(EntityAttributes.GENERIC_MAX_HEALTH, FoodOverhaulVanillaFoods.identifier("effect.cooked_rabbit_food_effect"), 10.0F, EntityAttributeModifier.Operation.ADD_VALUE)
//		;
//		COOKED_SALMON_FOOD_EFFECT
//				.addAttributeModifier(EntityAttributes.GENERIC_MAX_HEALTH, FoodOverhaulVanillaFoods.identifier("effect.cooked_salmon_food_effect"), 10.0F, EntityAttributeModifier.Operation.ADD_VALUE)
//		;
//		COOKIE_FOOD_EFFECT
//				.addAttributeModifier(EntityAttributes.GENERIC_MAX_HEALTH, FoodOverhaulVanillaFoods.identifier("effect.cookie_food_effect"), 5.0F, EntityAttributeModifier.Operation.ADD_VALUE)
//		;
//		DRIED_KELP_FOOD_EFFECT
//				.addAttributeModifier(EntityAttributes.GENERIC_MAX_HEALTH, FoodOverhaulVanillaFoods.identifier("effect.dried_kelp_food_effect"), 1.0F, EntityAttributeModifier.Operation.ADD_VALUE)
//		;
//		ENCHANTED_GOLDEN_APPLE_FOOD_EFFECT
//				.addAttributeModifier(EntityAttributes.GENERIC_MAX_HEALTH, FoodOverhaulVanillaFoods.identifier("effect.enchanted_golden_apple_food_effect"), 15.0F, EntityAttributeModifier.Operation.ADD_VALUE)
//		;
//		GLOW_BERRIES_FOOD_EFFECT
//				.addAttributeModifier(EntityAttributes.GENERIC_MAX_HEALTH, FoodOverhaulVanillaFoods.identifier("effect.glow_berries_food_effect"), 5.0F, EntityAttributeModifier.Operation.ADD_VALUE)
//		;
//		GOLDEN_APPLE_FOOD_EFFECT
//				.addAttributeModifier(EntityAttributes.GENERIC_MAX_HEALTH, FoodOverhaulVanillaFoods.identifier("effect.golden_apple_food_effect"), 10.0F, EntityAttributeModifier.Operation.ADD_VALUE)
//		;
//		GOLDEN_CARROT_FOOD_EFFECT
//				.addAttributeModifier(EntityAttributes.GENERIC_MAX_HEALTH, FoodOverhaulVanillaFoods.identifier("effect.golden_carrot_food_effect"), 10.0F, EntityAttributeModifier.Operation.ADD_VALUE)
//		;
//		MELON_SLICE_FOOD_EFFECT
//				.addAttributeModifier(EntityAttributes.GENERIC_MAX_HEALTH, FoodOverhaulVanillaFoods.identifier("effect.melon_slice_food_effect"), 3.0F, EntityAttributeModifier.Operation.ADD_VALUE)
//		;
//		MUSHROOM_STEW_FOOD_EFFECT
//				.addAttributeModifier(EntityAttributes.GENERIC_MAX_HEALTH, FoodOverhaulVanillaFoods.identifier("effect.mushroom_stew_food_effect"), 10.0F, EntityAttributeModifier.Operation.ADD_VALUE)
//		;
//		MUTTON_FOOD_EFFECT
//				.addAttributeModifier(EntityAttributes.GENERIC_MAX_HEALTH, FoodOverhaulVanillaFoods.identifier("effect.mutton_food_effect"), 5.0F, EntityAttributeModifier.Operation.ADD_VALUE)
//		;
//		PORKCHOP_FOOD_EFFECT
//				.addAttributeModifier(EntityAttributes.GENERIC_MAX_HEALTH, FoodOverhaulVanillaFoods.identifier("effect.porkchop_porkchop_food_effect"), 5.0F, EntityAttributeModifier.Operation.ADD_VALUE)
//		;
//		POTATO_FOOD_EFFECT
//				.addAttributeModifier(EntityAttributes.GENERIC_MAX_HEALTH, FoodOverhaulVanillaFoods.identifier("effect.potato_food_effect"), 5.0F, EntityAttributeModifier.Operation.ADD_VALUE)
//		;
//		PUMPKIN_PIE_FOOD_EFFECT
//				.addAttributeModifier(EntityAttributes.GENERIC_MAX_HEALTH, FoodOverhaulVanillaFoods.identifier("effect.pumpkin_pie_food_effect"), 10.0F, EntityAttributeModifier.Operation.ADD_VALUE)
//		;
//		RABBIT_FOOD_EFFECT
//				.addAttributeModifier(EntityAttributes.GENERIC_MAX_HEALTH, FoodOverhaulVanillaFoods.identifier("effect.rabbit_food_effect"), 5.0F, EntityAttributeModifier.Operation.ADD_VALUE)
//		;
//		RABBIT_STEW_FOOD_EFFECT
//				.addAttributeModifier(EntityAttributes.GENERIC_MAX_HEALTH, FoodOverhaulVanillaFoods.identifier("effect.rabbit_stew_food_effect"), 15.0F, EntityAttributeModifier.Operation.ADD_VALUE)
//		;
//		SALMON_FOOD_EFFECT
//				.addAttributeModifier(EntityAttributes.GENERIC_MAX_HEALTH, FoodOverhaulVanillaFoods.identifier("effect.salmon_food_effect"), 5.0F, EntityAttributeModifier.Operation.ADD_VALUE)
//		;
//		SUGAR_FOOD_EFFECT
//				.addAttributeModifier(EntityAttributes.GENERIC_MAX_HEALTH, FoodOverhaulVanillaFoods.identifier("effect.sugar_food_effect"), 5.0F, EntityAttributeModifier.Operation.ADD_VALUE)
//		;
//		SUSPICIOUS_STEW_FOOD_EFFECT
//				.addAttributeModifier(EntityAttributes.GENERIC_MAX_HEALTH, FoodOverhaulVanillaFoods.identifier("effect.suspicious_stew_food_effect"), 5.0F, EntityAttributeModifier.Operation.ADD_VALUE)
//		;
//		SWEET_BERRIES_FOOD_EFFECT
//				.addAttributeModifier(EntityAttributes.GENERIC_MAX_HEALTH, FoodOverhaulVanillaFoods.identifier("effect.sweet_berries_food_effect"), 5.0F, EntityAttributeModifier.Operation.ADD_VALUE)
//		;
//		TROPICAL_FISH_FOOD_EFFECT
//				.addAttributeModifier(EntityAttributes.GENERIC_MAX_HEALTH, FoodOverhaulVanillaFoods.identifier("effect.tropical_fish_food_effect"), 5.0F, EntityAttributeModifier.Operation.ADD_VALUE)
//		;
//		FoodOverhaulVanillaFoods.addModdedAttributesToFoodEffects();
//		// endregion --- Attribute Modifiers ---
//
		// --- Registration ---
		FoodOverhaulXFarmersDelightRefabricated.APPLE_CIDER_FOOD_EFFECT = register("apple_cider_food_effect", APPLE_CIDER_FOOD_EFFECT);
		FoodOverhaulXFarmersDelightRefabricated.APPLE_PIE_FOOD_EFFECT = register("apple_pie_food_effect", APPLE_PIE_FOOD_EFFECT);
		FoodOverhaulXFarmersDelightRefabricated.BEACON_AND_EGGS_FOOD_EFFECT = register("bacon_and_eggs_food_effect", BEACON_AND_EGGS_FOOD_EFFECT);
		FoodOverhaulXFarmersDelightRefabricated.BEACON_SANDWICH_FOOD_EFFECT = register("bacon_sandwich_food_effect", BEACON_SANDWICH_FOOD_EFFECT);
		FoodOverhaulXFarmersDelightRefabricated.BAKED_COD_STEW_FOOD_EFFECT = register("baked_cod_stew_food_effect", BAKED_COD_STEW_FOOD_EFFECT);
		FoodOverhaulXFarmersDelightRefabricated.BARBECUE_STICK_FOOD_EFFECT = register("barbecue_stick_food_effect", BARBECUE_STICK_FOOD_EFFECT);
		FoodOverhaulXFarmersDelightRefabricated.BEEF_STEW_FOOD_EFFECT = register("beef_stew_food_effect", BEEF_STEW_FOOD_EFFECT);
		FoodOverhaulXFarmersDelightRefabricated.BONE_BROTH_FOOD_EFFECT = register("bone_broth_food_effect", BONE_BROTH_FOOD_EFFECT);
		FoodOverhaulXFarmersDelightRefabricated.CABBAGE_FOOD_EFFECT = register("cabbage_food_effect", CABBAGE_FOOD_EFFECT);
		FoodOverhaulXFarmersDelightRefabricated.CABBAGE_ROLLS_FOOD_EFFECT = register("cabbage_rolls_food_effect", CABBAGE_ROLLS_FOOD_EFFECT);
		FoodOverhaulXFarmersDelightRefabricated.CHICKEN_SANDWICH_FOOD_EFFECT = register("chicken_sandwich_food_effect", CHICKEN_SANDWICH_FOOD_EFFECT);
		FoodOverhaulXFarmersDelightRefabricated.CHICKEN_SOUP_FOOD_EFFECT = register("chicken_soup_food_effect", CHICKEN_SOUP_FOOD_EFFECT);
		FoodOverhaulXFarmersDelightRefabricated.CHOCOLATE_PIE_FOOD_EFFECT = register("chocolate_pie_food_effect", CHOCOLATE_PIE_FOOD_EFFECT);
		FoodOverhaulXFarmersDelightRefabricated.COD_ROLL_FOOD_EFFECT = register("cod_roll_food_effect", COD_ROLL_FOOD_EFFECT);
		FoodOverhaulXFarmersDelightRefabricated.COOKED_RICE_FOOD_EFFECT = register("cooked_rice_food_effect", COOKED_RICE_FOOD_EFFECT);
		FoodOverhaulXFarmersDelightRefabricated.DUMPLINGS_FOOD_EFFECT = register("dumplings_food_effect", DUMPLINGS_FOOD_EFFECT);
		FoodOverhaulXFarmersDelightRefabricated.EGG_SANDWICH_FOOD_EFFECT = register("egg_sandwich_food_effect", EGG_SANDWICH_FOOD_EFFECT);
		FoodOverhaulXFarmersDelightRefabricated.FISH_STEW_FOOD_EFFECT = register("fish_stew_food_effect", FISH_STEW_FOOD_EFFECT);
		FoodOverhaulXFarmersDelightRefabricated.FRIED_EGG_FOOD_EFFECT = register("fried_egg_food_effect", FRIED_EGG_FOOD_EFFECT);
		FoodOverhaulXFarmersDelightRefabricated.FRIED_RICE_FOOD_EFFECT = register("fried_rice_food_effect", FRIED_RICE_FOOD_EFFECT);
		FoodOverhaulXFarmersDelightRefabricated.FRUIT_SALAD_FOOD_EFFECT = register("fruit_salad_food_effect", FRUIT_SALAD_FOOD_EFFECT);
		FoodOverhaulXFarmersDelightRefabricated.GLOW_BERRY_CUSTARD_FOOD_EFFECT = register("glow_berry_custard_food_effect", GLOW_BERRY_CUSTARD_FOOD_EFFECT);
		FoodOverhaulXFarmersDelightRefabricated.GRILLED_SALMON_FOOD_EFFECT = register("grilled_salmon_food_effect", GRILLED_SALMON_FOOD_EFFECT);
		FoodOverhaulXFarmersDelightRefabricated.HAM_FOOD_EFFECT = register("ham_food_effect", HAM_FOOD_EFFECT);
		FoodOverhaulXFarmersDelightRefabricated.HAMBURGER_FOOD_EFFECT = register("hamburger_food_effect", HAMBURGER_FOOD_EFFECT);
		FoodOverhaulXFarmersDelightRefabricated.HONEY_COOKIE_FOOD_EFFECT = register("honey_cookie_food_effect", HONEY_COOKIE_FOOD_EFFECT);
		FoodOverhaulXFarmersDelightRefabricated.HONEY_GLAZED_HAM_FOOD_EFFECT = register("honey_glazed_ham_food_effect", HONEY_GLAZED_HAM_FOOD_EFFECT);
		FoodOverhaulXFarmersDelightRefabricated.HOT_COCOA_FOOD_EFFECT = register("hot_cocoa_food_effect", HOT_COCOA_FOOD_EFFECT);
		FoodOverhaulXFarmersDelightRefabricated.KELP_ROLL_FOOD_EFFECT = register("kelp_roll_food_effect", KELP_ROLL_FOOD_EFFECT);
		FoodOverhaulXFarmersDelightRefabricated.MELON_JUICE_FOOD_EFFECT = register("melon_juice_food_effect", MELON_JUICE_FOOD_EFFECT);
		FoodOverhaulXFarmersDelightRefabricated.MELON_POPSICLE_FOOD_EFFECT = register("melon_popsicle_food_effect", MELON_POPSICLE_FOOD_EFFECT);
		FoodOverhaulXFarmersDelightRefabricated.MIXED_SALAD_FOOD_EFFECT = register("mixed_salad_food_effect", MIXED_SALAD_FOOD_EFFECT);
		FoodOverhaulXFarmersDelightRefabricated.MUSHROOM_RICE_FOOD_EFFECT = register("mushroom_rice_food_effect", MUSHROOM_RICE_FOOD_EFFECT);
		FoodOverhaulXFarmersDelightRefabricated.MUTTON_WRAP_FOOD_EFFECT = register("mutton_wrap_food_effect", MUTTON_WRAP_FOOD_EFFECT);
		FoodOverhaulXFarmersDelightRefabricated.NETHER_SALAD_FOOD_EFFECT = register("nether_salad_food_effect", NETHER_SALAD_FOOD_EFFECT);
		FoodOverhaulXFarmersDelightRefabricated.NOODLE_SOUP_FOOD_EFFECT = register("noodle_soup_food_effect", NOODLE_SOUP_FOOD_EFFECT);
		FoodOverhaulXFarmersDelightRefabricated.ONION_FOOD_EFFECT = register("onion_food_effect", ONION_FOOD_EFFECT);
		FoodOverhaulXFarmersDelightRefabricated.PASTA_WITH_MEATBALLS_FOOD_EFFECT = register("pasta_with_meatballs_food_effect", PASTA_WITH_MEATBALLS_FOOD_EFFECT);
		FoodOverhaulXFarmersDelightRefabricated.PASTA_WITH_MUTTON_CHOP_FOOD_EFFECT = register("pasta_with_mutton_chop_food_effect", PASTA_WITH_MUTTON_CHOP_FOOD_EFFECT);
		FoodOverhaulXFarmersDelightRefabricated.PUMPKIN_SLICE_FOOD_EFFECT = register("pumpkin_slice_food_effect", PUMPKIN_SLICE_FOOD_EFFECT);
		FoodOverhaulXFarmersDelightRefabricated.PUMPKIN_SOUP_FOOD_EFFECT = register("pumpkin_soup_food_effect", PUMPKIN_SOUP_FOOD_EFFECT);
		FoodOverhaulXFarmersDelightRefabricated.RATATOUILLE_FOOD_EFFECT = register("ratatouille_food_effect", RATATOUILLE_FOOD_EFFECT);
		FoodOverhaulXFarmersDelightRefabricated.RAW_PASTA_FOOD_EFFECT = register("raw_pasta_food_effect", RAW_PASTA_FOOD_EFFECT);
		FoodOverhaulXFarmersDelightRefabricated.ROAST_CHICKEN_FOOD_EFFECT = register("roast_chicken_food_effect", ROAST_CHICKEN_FOOD_EFFECT);
		FoodOverhaulXFarmersDelightRefabricated.ROASTED_MUTTON_CHOPS_FOOD_EFFECT = register("roasted_mutton_chops_food_effect", ROASTED_MUTTON_CHOPS_FOOD_EFFECT);
		FoodOverhaulXFarmersDelightRefabricated.SALMON_ROLL_FOOD_EFFECT = register("salmon_roll_food_effect", SALMON_ROLL_FOOD_EFFECT);
		FoodOverhaulXFarmersDelightRefabricated.SHEPHERDS_PIE_FOOD_EFFECT = register("shepherds_pie_food_effect", SHEPHERDS_PIE_FOOD_EFFECT);
		FoodOverhaulXFarmersDelightRefabricated.SMOKED_HAM_FOOD_EFFECT = register("smoked_ham_food_effect", SMOKED_HAM_FOOD_EFFECT);
		FoodOverhaulXFarmersDelightRefabricated.SQUID_INK_PASTA_FOOD_EFFECT = register("squid_ink_pasta_food_effect", SQUID_INK_PASTA_FOOD_EFFECT);
		FoodOverhaulXFarmersDelightRefabricated.STEAK_AND_POTATOES_FOOD_EFFECT = register("steak_and_potatoes_food_effect", STEAK_AND_POTATOES_FOOD_EFFECT);
		FoodOverhaulXFarmersDelightRefabricated.STUFFED_POTATO_FOOD_EFFECT = register("stuffed_potato_food_effect", STUFFED_POTATO_FOOD_EFFECT);
		FoodOverhaulXFarmersDelightRefabricated.STUFFED_PUMPKIN_FOOD_EFFECT = register("stuffed_pumpkin_food_effect", STUFFED_PUMPKIN_FOOD_EFFECT);
		FoodOverhaulXFarmersDelightRefabricated.SWEET_BERRY_CHEESECAKE_FOOD_EFFECT = register("sweet_berry_cheesecake_food_effect", SWEET_BERRY_CHEESECAKE_FOOD_EFFECT);
		FoodOverhaulXFarmersDelightRefabricated.SWEET_BERRY_COOKIE_FOOD_EFFECT = register("sweet_berry_cookie_food_effect", SWEET_BERRY_COOKIE_FOOD_EFFECT);
		FoodOverhaulXFarmersDelightRefabricated.TOMATO_FOOD_EFFECT = register("tomato_food_effect", TOMATO_FOOD_EFFECT);
		FoodOverhaulXFarmersDelightRefabricated.TOMATO_SAUCE_FOOD_EFFECT = register("tomato_sauce_food_effect", TOMATO_SAUCE_FOOD_EFFECT);
		FoodOverhaulXFarmersDelightRefabricated.VEGETABLE_NOODLES_FOOD_EFFECT = register("vegetable_noodles_food_effect", VEGETABLE_NOODLES_FOOD_EFFECT);
		FoodOverhaulXFarmersDelightRefabricated.VEGETABLE_SOUP_FOOD_EFFECT = register("vegetable_soup_food_effect", VEGETABLE_SOUP_FOOD_EFFECT);

	}

	private static RegistryEntry<StatusEffect> register(String identifierString, StatusEffect statusEffect) {
		return Registry.registerReference(Registries.STATUS_EFFECT, FoodOverhaulXFarmersDelightRefabricated.identifier(identifierString), statusEffect);
	}
}
