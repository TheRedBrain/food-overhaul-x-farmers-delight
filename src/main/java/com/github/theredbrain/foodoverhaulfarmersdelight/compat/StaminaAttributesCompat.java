package com.github.theredbrain.foodoverhaulfarmersdelight.compat;

import com.github.theredbrain.foodoverhaulfarmersdelight.FoodOverhaulFarmersDelight;
import com.github.theredbrain.foodoverhaulfarmersdelight.registry.FoodOverhaulFarmersDelightStatusEffects;
import com.github.theredbrain.staminaattributes.StaminaAttributes;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;

public class StaminaAttributesCompat {
	public static void addAttributes() {
		FoodOverhaulFarmersDelightStatusEffects.APPLE_CIDER_FOOD_EFFECT_INSTANCE
				.addAttributeModifier(StaminaAttributes.MAX_STAMINA, FoodOverhaulFarmersDelight.identifier("effect.apple_cider_food_effect"), 30.0F, AttributeModifier.Operation.ADD_VALUE)
				.addAttributeModifier(StaminaAttributes.STAMINA_REGENERATION, FoodOverhaulFarmersDelight.identifier("effect.apple_cider_food_effect"), 1.0F, AttributeModifier.Operation.ADD_VALUE)
		;
		FoodOverhaulFarmersDelightStatusEffects.APPLE_PIE_FOOD_EFFECT_INSTANCE
				.addAttributeModifier(StaminaAttributes.MAX_STAMINA, FoodOverhaulFarmersDelight.identifier("effect.apple_pie_food_effect"), 40.0F, AttributeModifier.Operation.ADD_VALUE)
				.addAttributeModifier(StaminaAttributes.STAMINA_REGENERATION, FoodOverhaulFarmersDelight.identifier("effect.apple_pie_food_effect"), 2.0F, AttributeModifier.Operation.ADD_VALUE)
		;
		FoodOverhaulFarmersDelightStatusEffects.BACON_SANDWICH_FOOD_EFFECT_INSTANCE
				.addAttributeModifier(StaminaAttributes.MAX_STAMINA, FoodOverhaulFarmersDelight.identifier("effect.bacon_sandwich_food_effect"), 30.0F, AttributeModifier.Operation.ADD_VALUE)
		;
		FoodOverhaulFarmersDelightStatusEffects.BAKED_COD_STEW_FOOD_EFFECT_INSTANCE
				.addAttributeModifier(StaminaAttributes.MAX_STAMINA, FoodOverhaulFarmersDelight.identifier("effect.baked_cod_stew_food_effect"), 15.0F, AttributeModifier.Operation.ADD_VALUE)
		;
		FoodOverhaulFarmersDelightStatusEffects.BARBECUE_STICK_FOOD_EFFECT_INSTANCE
				.addAttributeModifier(StaminaAttributes.MAX_STAMINA, FoodOverhaulFarmersDelight.identifier("effect.barbecue_stick_food_effect"), 20.0F, AttributeModifier.Operation.ADD_VALUE)
		;
		FoodOverhaulFarmersDelightStatusEffects.BEEF_STEW_FOOD_EFFECT_INSTANCE
				.addAttributeModifier(StaminaAttributes.MAX_STAMINA, FoodOverhaulFarmersDelight.identifier("effect.beef_stew_food_effect"), 15.0F, AttributeModifier.Operation.ADD_VALUE)
		;
		FoodOverhaulFarmersDelightStatusEffects.BONE_BROTH_FOOD_EFFECT_INSTANCE
				.addAttributeModifier(StaminaAttributes.MAX_STAMINA, FoodOverhaulFarmersDelight.identifier("effect.bone_broth_food_effect"), 20.0F, AttributeModifier.Operation.ADD_VALUE)
		;
		FoodOverhaulFarmersDelightStatusEffects.CABBAGE_FOOD_EFFECT_INSTANCE
				.addAttributeModifier(StaminaAttributes.MAX_STAMINA, FoodOverhaulFarmersDelight.identifier("effect.cabbage_food_effect"), 10.0F, AttributeModifier.Operation.ADD_VALUE)
		;
		FoodOverhaulFarmersDelightStatusEffects.CABBAGE_ROLLS_FOOD_EFFECT_INSTANCE
				.addAttributeModifier(StaminaAttributes.MAX_STAMINA, FoodOverhaulFarmersDelight.identifier("effect.cabbage_rolls_food_effect"), 20.0F, AttributeModifier.Operation.ADD_VALUE)
		;
		FoodOverhaulFarmersDelightStatusEffects.CHICKEN_SANDWICH_FOOD_EFFECT_INSTANCE
				.addAttributeModifier(StaminaAttributes.MAX_STAMINA, FoodOverhaulFarmersDelight.identifier("effect.chicken_sandwich_food_effect"), 30.0F, AttributeModifier.Operation.ADD_VALUE)
		;
		FoodOverhaulFarmersDelightStatusEffects.CHICKEN_SOUP_FOOD_EFFECT_INSTANCE
				.addAttributeModifier(StaminaAttributes.MAX_STAMINA, FoodOverhaulFarmersDelight.identifier("effect.chicken_soup_food_effect"), 25.0F, AttributeModifier.Operation.ADD_VALUE)
		;
		FoodOverhaulFarmersDelightStatusEffects.CHOCOLATE_PIE_FOOD_EFFECT_INSTANCE
				.addAttributeModifier(StaminaAttributes.MAX_STAMINA, FoodOverhaulFarmersDelight.identifier("effect.chocolate_pie_food_effect"), 10.0F, AttributeModifier.Operation.ADD_VALUE)
				.addAttributeModifier(StaminaAttributes.STAMINA_REGENERATION, FoodOverhaulFarmersDelight.identifier("effect.chocolate_pie_food_effect"), 5.0F, AttributeModifier.Operation.ADD_VALUE)
		;
		FoodOverhaulFarmersDelightStatusEffects.COD_ROLL_FOOD_EFFECT_INSTANCE
				.addAttributeModifier(StaminaAttributes.MAX_STAMINA, FoodOverhaulFarmersDelight.identifier("effect.cod_roll_food_effect"), 15.0F, AttributeModifier.Operation.ADD_VALUE)
		;
		FoodOverhaulFarmersDelightStatusEffects.COOKED_RICE_FOOD_EFFECT_INSTANCE
				.addAttributeModifier(StaminaAttributes.MAX_STAMINA, FoodOverhaulFarmersDelight.identifier("effect.cooked_rice_food_effect"), 15.0F, AttributeModifier.Operation.ADD_VALUE)
		;
		FoodOverhaulFarmersDelightStatusEffects.DUMPLINGS_FOOD_EFFECT_INSTANCE
				.addAttributeModifier(StaminaAttributes.MAX_STAMINA, FoodOverhaulFarmersDelight.identifier("effect.dumplings_food_effect"), 30.0F, AttributeModifier.Operation.ADD_VALUE)
		;
		FoodOverhaulFarmersDelightStatusEffects.EGG_SANDWICH_FOOD_EFFECT_INSTANCE
				.addAttributeModifier(StaminaAttributes.MAX_STAMINA, FoodOverhaulFarmersDelight.identifier("effect.egg_sandwich_food_effect"), 20.0F, AttributeModifier.Operation.ADD_VALUE)
		;
		FoodOverhaulFarmersDelightStatusEffects.FISH_STEW_FOOD_EFFECT_INSTANCE
				.addAttributeModifier(StaminaAttributes.MAX_STAMINA, FoodOverhaulFarmersDelight.identifier("effect.fish_stew_food_effect"), 25.0F, AttributeModifier.Operation.ADD_VALUE)
		;
		FoodOverhaulFarmersDelightStatusEffects.FRIED_RICE_FOOD_EFFECT_INSTANCE
				.addAttributeModifier(StaminaAttributes.MAX_STAMINA, FoodOverhaulFarmersDelight.identifier("effect.fried_rice_food_effect"), 30.0F, AttributeModifier.Operation.ADD_VALUE)
		;
		FoodOverhaulFarmersDelightStatusEffects.FRUIT_SALAD_FOOD_EFFECT_INSTANCE
				.addAttributeModifier(StaminaAttributes.MAX_STAMINA, FoodOverhaulFarmersDelight.identifier("effect.fruit_salad_food_effect"), 55.0F, AttributeModifier.Operation.ADD_VALUE)
//				.addAttributeModifier(StaminaAttributes.MAX_STAMINA, FoodOverhaulXFarmersDelight.identifier("effect.fruit_salad_food_effect"), 25.0F, AttributeModifier.Operation.ADD_VALUE) // TODO Minecrawl change recipe to 3 ingredients without pumpkin
		;
		FoodOverhaulFarmersDelightStatusEffects.GLEAMING_SALAD_FOOD_EFFECT_INSTANCE
				.addAttributeModifier(StaminaAttributes.MAX_STAMINA, FoodOverhaulFarmersDelight.identifier("effect.gleaming_salad_food_effect"), 30.0F, AttributeModifier.Operation.ADD_VALUE)
		;
		FoodOverhaulFarmersDelightStatusEffects.GLOW_BERRY_CUSTARD_FOOD_EFFECT_INSTANCE
				.addAttributeModifier(StaminaAttributes.MAX_STAMINA, FoodOverhaulFarmersDelight.identifier("effect.glow_berry_custard_food_effect"), 10.0F, AttributeModifier.Operation.ADD_VALUE)
				.addAttributeModifier(StaminaAttributes.STAMINA_REGENERATION, FoodOverhaulFarmersDelight.identifier("effect.glow_berry_custard_food_effect"), 1.0F, AttributeModifier.Operation.ADD_VALUE)
		;
		FoodOverhaulFarmersDelightStatusEffects.GRILLED_SALMON_FOOD_EFFECT_INSTANCE
				.addAttributeModifier(StaminaAttributes.MAX_STAMINA, FoodOverhaulFarmersDelight.identifier("effect.grilled_salmon_food_effect"), 25.0F, AttributeModifier.Operation.ADD_VALUE)
		;
		FoodOverhaulFarmersDelightStatusEffects.HAMBURGER_FOOD_EFFECT_INSTANCE
				.addAttributeModifier(StaminaAttributes.MAX_STAMINA, FoodOverhaulFarmersDelight.identifier("effect.hamburger_food_effect"), 30.0F, AttributeModifier.Operation.ADD_VALUE)
		;
		FoodOverhaulFarmersDelightStatusEffects.HONEY_COOKIE_FOOD_EFFECT_INSTANCE
				.addAttributeModifier(StaminaAttributes.MAX_STAMINA, FoodOverhaulFarmersDelight.identifier("effect.honey_cookie_food_effect"), 5.0F, AttributeModifier.Operation.ADD_VALUE)
		;
		FoodOverhaulFarmersDelightStatusEffects.HONEY_GLAZED_HAM_FOOD_EFFECT_INSTANCE
				.addAttributeModifier(StaminaAttributes.MAX_STAMINA, FoodOverhaulFarmersDelight.identifier("effect.honey_glazed_ham_food_effect"), 70.0F, AttributeModifier.Operation.ADD_VALUE)
		;
		FoodOverhaulFarmersDelightStatusEffects.HOT_COCOA_FOOD_EFFECT_INSTANCE
				.addAttributeModifier(StaminaAttributes.STAMINA_REGENERATION, FoodOverhaulFarmersDelight.identifier("effect.hot_cocoa_food_effect"), 3.0F, AttributeModifier.Operation.ADD_VALUE)
		;
		FoodOverhaulFarmersDelightStatusEffects.KELP_ROLL_FOOD_EFFECT_INSTANCE
				.addAttributeModifier(StaminaAttributes.MAX_STAMINA, FoodOverhaulFarmersDelight.identifier("effect.kelp_roll_food_effect"), 20.0F, AttributeModifier.Operation.ADD_VALUE)
				.addAttributeModifier(StaminaAttributes.DEPLETED_STAMINA_REGENERATION_DELAY_THRESHOLD, FoodOverhaulFarmersDelight.identifier("effect.kelp_roll_food_effect"), -30.0F, AttributeModifier.Operation.ADD_VALUE)
				.addAttributeModifier(StaminaAttributes.STAMINA_REGENERATION_DELAY_THRESHOLD, FoodOverhaulFarmersDelight.identifier("effect.kelp_roll_food_effect"), -10.0F, AttributeModifier.Operation.ADD_VALUE)
		;
		FoodOverhaulFarmersDelightStatusEffects.MELON_JUICE_FOOD_EFFECT_INSTANCE
				.addAttributeModifier(StaminaAttributes.MAX_STAMINA, FoodOverhaulFarmersDelight.identifier("effect.melon_juice_food_effect"), 30.0F, AttributeModifier.Operation.ADD_VALUE)
				.addAttributeModifier(StaminaAttributes.STAMINA_REGENERATION, FoodOverhaulFarmersDelight.identifier("effect.melon_juice_food_effect"), 1.0F, AttributeModifier.Operation.ADD_VALUE)
		;
		FoodOverhaulFarmersDelightStatusEffects.MELON_POPSICLE_FOOD_EFFECT_INSTANCE
				.addAttributeModifier(StaminaAttributes.MAX_STAMINA, FoodOverhaulFarmersDelight.identifier("effect.melon_popsicle_food_effect"), 20.0F, AttributeModifier.Operation.ADD_VALUE)
		;
		FoodOverhaulFarmersDelightStatusEffects.MIXED_SALAD_FOOD_EFFECT_INSTANCE
				.addAttributeModifier(StaminaAttributes.MAX_STAMINA, FoodOverhaulFarmersDelight.identifier("effect.mixed_salad_food_effect"), 25.0F, AttributeModifier.Operation.ADD_VALUE)
		;
		FoodOverhaulFarmersDelightStatusEffects.MUSHROOM_RICE_FOOD_EFFECT_INSTANCE
				.addAttributeModifier(StaminaAttributes.MAX_STAMINA, FoodOverhaulFarmersDelight.identifier("effect.mushroom_rice_food_effect"), 25.0F, AttributeModifier.Operation.ADD_VALUE)
		;
		FoodOverhaulFarmersDelightStatusEffects.MUTTON_WRAP_FOOD_EFFECT_INSTANCE
				.addAttributeModifier(StaminaAttributes.MAX_STAMINA, FoodOverhaulFarmersDelight.identifier("effect.mutton_wrap_food_effect"), 30.0F, AttributeModifier.Operation.ADD_VALUE)
		;
//		FoodOverhaulXFarmersDelightStatusEffects.NETHER_SALAD_FOOD_EFFECT_INSTANCE // TODO Minecrawl
//				.addAttributeModifier(StaminaAttributes.STAMINA_TICK_THRESHOLD, FoodOverhaulXFarmersDelight.identifier("effect.nether_salad_food_effect"), 0.5F, AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL)
//		;
		FoodOverhaulFarmersDelightStatusEffects.NOODLE_SOUP_FOOD_EFFECT_INSTANCE
				.addAttributeModifier(StaminaAttributes.MAX_STAMINA, FoodOverhaulFarmersDelight.identifier("effect.noodle_soup_food_effect"), 20.0F, AttributeModifier.Operation.ADD_VALUE)
				.addAttributeModifier(StaminaAttributes.DEPLETED_STAMINA_REGENERATION_DELAY_THRESHOLD, FoodOverhaulFarmersDelight.identifier("effect.noodle_soup_food_effect"), -30.0F, AttributeModifier.Operation.ADD_VALUE)
				.addAttributeModifier(StaminaAttributes.STAMINA_REGENERATION_DELAY_THRESHOLD, FoodOverhaulFarmersDelight.identifier("effect.noodle_soup_food_effect"), -10.0F, AttributeModifier.Operation.ADD_VALUE)
		;
		FoodOverhaulFarmersDelightStatusEffects.ONION_FOOD_EFFECT_INSTANCE
				.addAttributeModifier(StaminaAttributes.MAX_STAMINA, FoodOverhaulFarmersDelight.identifier("effect.onion_food_effect"), 10.0F, AttributeModifier.Operation.ADD_VALUE)
		;
		FoodOverhaulFarmersDelightStatusEffects.ONION_SOUP_FOOD_EFFECT_INSTANCE
				.addAttributeModifier(StaminaAttributes.MAX_STAMINA, FoodOverhaulFarmersDelight.identifier("effect.onion_soup_food_effect"), 30.0F, AttributeModifier.Operation.ADD_VALUE)
		;
		FoodOverhaulFarmersDelightStatusEffects.PASTA_WITH_MEATBALLS_FOOD_EFFECT_INSTANCE
				.addAttributeModifier(StaminaAttributes.MAX_STAMINA, FoodOverhaulFarmersDelight.identifier("effect.pasta_with_meatballs_food_effect"), 35.0F, AttributeModifier.Operation.ADD_VALUE)
		;
		FoodOverhaulFarmersDelightStatusEffects.PASTA_WITH_MUTTON_CHOP_FOOD_EFFECT_INSTANCE
				.addAttributeModifier(StaminaAttributes.MAX_STAMINA, FoodOverhaulFarmersDelight.identifier("effect.pasta_with_mutton_chop_food_effect"), 35.0F, AttributeModifier.Operation.ADD_VALUE)
		;
		FoodOverhaulFarmersDelightStatusEffects.PUMPKIN_SLICE_FOOD_EFFECT_INSTANCE
				.addAttributeModifier(StaminaAttributes.MAX_STAMINA, FoodOverhaulFarmersDelight.identifier("effect.pumpkin_slice_food_effect"), 10.0F, AttributeModifier.Operation.ADD_VALUE)
		;
		FoodOverhaulFarmersDelightStatusEffects.PUMPKIN_SOUP_FOOD_EFFECT_INSTANCE
				.addAttributeModifier(StaminaAttributes.MAX_STAMINA, FoodOverhaulFarmersDelight.identifier("effect.pumpkin_soup_food_effect"), 15.0F, AttributeModifier.Operation.ADD_VALUE)
		;
		FoodOverhaulFarmersDelightStatusEffects.RATATOUILLE_FOOD_EFFECT_INSTANCE
				.addAttributeModifier(StaminaAttributes.MAX_STAMINA, FoodOverhaulFarmersDelight.identifier("effect.ratatouille_food_effect"), 35.0F, AttributeModifier.Operation.ADD_VALUE)
		;
		FoodOverhaulFarmersDelightStatusEffects.ROAST_CHICKEN_FOOD_EFFECT_INSTANCE
				.addAttributeModifier(StaminaAttributes.MAX_STAMINA, FoodOverhaulFarmersDelight.identifier("effect.roast_chicken_food_effect"), 80.0F, AttributeModifier.Operation.ADD_VALUE)
		;
		FoodOverhaulFarmersDelightStatusEffects.ROASTED_MUTTON_CHOPS_FOOD_EFFECT_INSTANCE
				.addAttributeModifier(StaminaAttributes.MAX_STAMINA, FoodOverhaulFarmersDelight.identifier("effect.roasted_mutton_chops_food_effect"), 30.0F, AttributeModifier.Operation.ADD_VALUE)
		;
		FoodOverhaulFarmersDelightStatusEffects.SALMON_ROLL_FOOD_EFFECT_INSTANCE
				.addAttributeModifier(StaminaAttributes.MAX_STAMINA, FoodOverhaulFarmersDelight.identifier("effect.salmon_roll_food_effect"), 15.0F, AttributeModifier.Operation.ADD_VALUE)
		;
		FoodOverhaulFarmersDelightStatusEffects.SHEPHERDS_PIE_FOOD_EFFECT_INSTANCE
				.addAttributeModifier(StaminaAttributes.MAX_STAMINA, FoodOverhaulFarmersDelight.identifier("effect.shepherds_pie_food_effect"), 50.0F, AttributeModifier.Operation.ADD_VALUE)
		;
		FoodOverhaulFarmersDelightStatusEffects.SQUID_INK_PASTA_FOOD_EFFECT_INSTANCE
				.addAttributeModifier(StaminaAttributes.MAX_STAMINA, FoodOverhaulFarmersDelight.identifier("effect.squid_ink_pasta_food_effect"), 30.0F, AttributeModifier.Operation.ADD_VALUE)
		;
		FoodOverhaulFarmersDelightStatusEffects.STEAK_AND_POTATOES_FOOD_EFFECT_INSTANCE
				.addAttributeModifier(StaminaAttributes.MAX_STAMINA, FoodOverhaulFarmersDelight.identifier("effect.steak_and_potatoes_food_effect"), 30.0F, AttributeModifier.Operation.ADD_VALUE)
		;
		FoodOverhaulFarmersDelightStatusEffects.STUFFED_POTATO_FOOD_EFFECT_INSTANCE
				.addAttributeModifier(StaminaAttributes.MAX_STAMINA, FoodOverhaulFarmersDelight.identifier("effect.stuffed_potato_food_effect"), 15.0F, AttributeModifier.Operation.ADD_VALUE)
		;
		FoodOverhaulFarmersDelightStatusEffects.STUFFED_PUMPKIN_FOOD_EFFECT_INSTANCE
				.addAttributeModifier(StaminaAttributes.MAX_STAMINA, FoodOverhaulFarmersDelight.identifier("effect.stuffed_pumpkin_food_effect"), 50.0F, AttributeModifier.Operation.ADD_VALUE)
		;
		FoodOverhaulFarmersDelightStatusEffects.SWEET_BERRY_CHEESECAKE_FOOD_EFFECT_INSTANCE
				.addAttributeModifier(StaminaAttributes.MAX_STAMINA, FoodOverhaulFarmersDelight.identifier("effect.sweet_berry_cheesecake_food_effect"), 30.0F, AttributeModifier.Operation.ADD_VALUE)
		;
		FoodOverhaulFarmersDelightStatusEffects.SWEET_BERRY_COOKIE_FOOD_EFFECT_INSTANCE
				.addAttributeModifier(StaminaAttributes.MAX_STAMINA, FoodOverhaulFarmersDelight.identifier("effect.sweet_berry_cookie_food_effect"), 15.0F, AttributeModifier.Operation.ADD_VALUE)
		;
		FoodOverhaulFarmersDelightStatusEffects.TOMATO_FOOD_EFFECT_INSTANCE
				.addAttributeModifier(StaminaAttributes.MAX_STAMINA, FoodOverhaulFarmersDelight.identifier("effect.tomato_food_effect"), 10.0F, AttributeModifier.Operation.ADD_VALUE)
		;
		FoodOverhaulFarmersDelightStatusEffects.TOMATO_SAUCE_FOOD_EFFECT_INSTANCE
				.addAttributeModifier(StaminaAttributes.MAX_STAMINA, FoodOverhaulFarmersDelight.identifier("effect.tomato_sauce_food_effect"), 15.0F, AttributeModifier.Operation.ADD_VALUE)
		;
		FoodOverhaulFarmersDelightStatusEffects.VEGETABLE_NOODLES_FOOD_EFFECT_INSTANCE
				.addAttributeModifier(StaminaAttributes.MAX_STAMINA, FoodOverhaulFarmersDelight.identifier("effect.vegetable_noodles_food_effect"), 50.0F, AttributeModifier.Operation.ADD_VALUE)
		;
		FoodOverhaulFarmersDelightStatusEffects.VEGETABLE_SOUP_FOOD_EFFECT_INSTANCE
				.addAttributeModifier(StaminaAttributes.MAX_STAMINA, FoodOverhaulFarmersDelight.identifier("effect.vegetable_soup_food_effect"), 30.0F, AttributeModifier.Operation.ADD_VALUE)
		;
	}
}
