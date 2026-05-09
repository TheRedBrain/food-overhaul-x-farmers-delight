package com.github.theredbrain.foodoverhaulxfarmersdelight.compat;

import com.github.theredbrain.foodoverhaulxfarmersdelight.FoodOverhaulXFarmersDelight;
import com.github.theredbrain.foodoverhaulxfarmersdelight.registry.FoodOverhaulXFarmersDelightStatusEffects;
import com.github.theredbrain.staminaattributes.StaminaAttributes;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;

public class StaminaAttributesCompat {
	public static void addAttributes() {
		FoodOverhaulXFarmersDelightStatusEffects.APPLE_CIDER_FOOD_EFFECT_INSTANCE
				.addAttributeModifier(StaminaAttributes.MAX_STAMINA, FoodOverhaulXFarmersDelight.identifier("effect.apple_cider_food_effect"), 5.0F, AttributeModifier.Operation.ADD_VALUE)
				.addAttributeModifier(StaminaAttributes.STAMINA_REGENERATION, FoodOverhaulXFarmersDelight.identifier("effect.apple_cider_food_effect"), 1.0F, AttributeModifier.Operation.ADD_VALUE)
		;
		FoodOverhaulXFarmersDelightStatusEffects.APPLE_PIE_FOOD_EFFECT_INSTANCE
				.addAttributeModifier(StaminaAttributes.MAX_STAMINA, FoodOverhaulXFarmersDelight.identifier("effect.apple_pie_food_effect"), 7.0F, AttributeModifier.Operation.ADD_VALUE)
				.addAttributeModifier(StaminaAttributes.STAMINA_REGENERATION, FoodOverhaulXFarmersDelight.identifier("effect.apple_pie_food_effect"), 1.0F, AttributeModifier.Operation.ADD_VALUE)
		;
		FoodOverhaulXFarmersDelightStatusEffects.BACON_AND_EGGS_FOOD_EFFECT_INSTANCE
				.addAttributeModifier(StaminaAttributes.MAX_STAMINA, FoodOverhaulXFarmersDelight.identifier("effect.bacon_and_eggs_food_effect"), 2.0F, AttributeModifier.Operation.ADD_VALUE)
				.addAttributeModifier(StaminaAttributes.STAMINA_REGENERATION, FoodOverhaulXFarmersDelight.identifier("effect.bacon_and_eggs_food_effect"), 2.0F, AttributeModifier.Operation.ADD_VALUE)
		;
		FoodOverhaulXFarmersDelightStatusEffects.BACON_SANDWICH_FOOD_EFFECT_INSTANCE
				.addAttributeModifier(StaminaAttributes.MAX_STAMINA, FoodOverhaulXFarmersDelight.identifier("effect.bacon_sandwich_food_effect"), 5.0F, AttributeModifier.Operation.ADD_VALUE)
				.addAttributeModifier(StaminaAttributes.STAMINA_REGENERATION, FoodOverhaulXFarmersDelight.identifier("effect.bacon_sandwich_food_effect"), 2.0F, AttributeModifier.Operation.ADD_VALUE)
		;
		FoodOverhaulXFarmersDelightStatusEffects.BAKED_COD_STEW_FOOD_EFFECT_INSTANCE
				.addAttributeModifier(StaminaAttributes.MAX_STAMINA, FoodOverhaulXFarmersDelight.identifier("effect.baked_cod_stew_food_effect"), 10.0F, AttributeModifier.Operation.ADD_VALUE)
				.addAttributeModifier(StaminaAttributes.STAMINA_REGENERATION, FoodOverhaulXFarmersDelight.identifier("effect.baked_cod_stew_food_effect"), 2.0F, AttributeModifier.Operation.ADD_VALUE)
		;
		FoodOverhaulXFarmersDelightStatusEffects.BARBECUE_STICK_FOOD_EFFECT_INSTANCE
				.addAttributeModifier(StaminaAttributes.MAX_STAMINA, FoodOverhaulXFarmersDelight.identifier("effect.barbecue_stick_food_effect"), 10.0F, AttributeModifier.Operation.ADD_VALUE)
				.addAttributeModifier(StaminaAttributes.STAMINA_REGENERATION, FoodOverhaulXFarmersDelight.identifier("effect.barbecue_stick_food_effect"), 2.0F, AttributeModifier.Operation.ADD_VALUE)
		;
		FoodOverhaulXFarmersDelightStatusEffects.BEEF_STEW_FOOD_EFFECT_INSTANCE
				.addAttributeModifier(StaminaAttributes.MAX_STAMINA, FoodOverhaulXFarmersDelight.identifier("effect.beef_stew_food_effect"), 3.0F, AttributeModifier.Operation.ADD_VALUE)
				.addAttributeModifier(StaminaAttributes.STAMINA_REGENERATION, FoodOverhaulXFarmersDelight.identifier("effect.beef_stew_food_effect"), 2.0F, AttributeModifier.Operation.ADD_VALUE)
		;
		FoodOverhaulXFarmersDelightStatusEffects.BONE_BROTH_FOOD_EFFECT_INSTANCE
				.addAttributeModifier(StaminaAttributes.MAX_STAMINA, FoodOverhaulXFarmersDelight.identifier("effect.bone_broth_food_effect"), 25.0F, AttributeModifier.Operation.ADD_VALUE)
				.addAttributeModifier(StaminaAttributes.STAMINA_REGENERATION, FoodOverhaulXFarmersDelight.identifier("effect.bone_broth_food_effect"), 1.0F, AttributeModifier.Operation.ADD_VALUE)
		;
		FoodOverhaulXFarmersDelightStatusEffects.CABBAGE_FOOD_EFFECT_INSTANCE
				.addAttributeModifier(StaminaAttributes.MAX_STAMINA, FoodOverhaulXFarmersDelight.identifier("effect.cabbage_food_effect"), 5.0F, AttributeModifier.Operation.ADD_VALUE)
				.addAttributeModifier(StaminaAttributes.STAMINA_REGENERATION, FoodOverhaulXFarmersDelight.identifier("effect.cabbage_food_effect"), 1.0F, AttributeModifier.Operation.ADD_VALUE)
		;
		FoodOverhaulXFarmersDelightStatusEffects.CABBAGE_ROLLS_FOOD_EFFECT_INSTANCE
				.addAttributeModifier(StaminaAttributes.STAMINA_REGENERATION, FoodOverhaulXFarmersDelight.identifier("effect.cabbage_rolls_food_effect"), 2.0F, AttributeModifier.Operation.ADD_VALUE)
		;
		FoodOverhaulXFarmersDelightStatusEffects.CHICKEN_SANDWICH_FOOD_EFFECT_INSTANCE
				.addAttributeModifier(StaminaAttributes.MAX_STAMINA, FoodOverhaulXFarmersDelight.identifier("effect.chicken_sandwich_food_effect"), 2.0F, AttributeModifier.Operation.ADD_VALUE)
				.addAttributeModifier(StaminaAttributes.STAMINA_REGENERATION, FoodOverhaulXFarmersDelight.identifier("effect.chicken_sandwich_food_effect"), 2.0F, AttributeModifier.Operation.ADD_VALUE)
		;
		FoodOverhaulXFarmersDelightStatusEffects.CHICKEN_SOUP_FOOD_EFFECT_INSTANCE
				.addAttributeModifier(StaminaAttributes.MAX_STAMINA, FoodOverhaulXFarmersDelight.identifier("effect.chicken_soup_food_effect"), 3.0F, AttributeModifier.Operation.ADD_VALUE)
				.addAttributeModifier(StaminaAttributes.STAMINA_REGENERATION, FoodOverhaulXFarmersDelight.identifier("effect.chicken_soup_food_effect"), 1.0F, AttributeModifier.Operation.ADD_VALUE)
		;
		FoodOverhaulXFarmersDelightStatusEffects.CHOCOLATE_PIE_FOOD_EFFECT_INSTANCE
				.addAttributeModifier(StaminaAttributes.MAX_STAMINA, FoodOverhaulXFarmersDelight.identifier("effect.chocolate_pie_food_effect"), 2.0F, AttributeModifier.Operation.ADD_VALUE)
				.addAttributeModifier(StaminaAttributes.STAMINA_REGENERATION, FoodOverhaulXFarmersDelight.identifier("effect.chocolate_pie_food_effect"), 2.0F, AttributeModifier.Operation.ADD_VALUE)
		;
		FoodOverhaulXFarmersDelightStatusEffects.COD_ROLL_FOOD_EFFECT_INSTANCE
				.addAttributeModifier(StaminaAttributes.MAX_STAMINA, FoodOverhaulXFarmersDelight.identifier("effect.cod_roll_food_effect"), 5.0F, AttributeModifier.Operation.ADD_VALUE)
				.addAttributeModifier(StaminaAttributes.STAMINA_REGENERATION, FoodOverhaulXFarmersDelight.identifier("effect.cod_roll_food_effect"), 2.0F, AttributeModifier.Operation.ADD_VALUE)
		;
		FoodOverhaulXFarmersDelightStatusEffects.COOKED_RICE_FOOD_EFFECT_INSTANCE
				.addAttributeModifier(StaminaAttributes.MAX_STAMINA, FoodOverhaulXFarmersDelight.identifier("effect.cooked_rice_food_effect"), 5.0F, AttributeModifier.Operation.ADD_VALUE)
				.addAttributeModifier(StaminaAttributes.STAMINA_REGENERATION, FoodOverhaulXFarmersDelight.identifier("effect.cooked_rice_food_effect"), 3.0F, AttributeModifier.Operation.ADD_VALUE)
		;
		FoodOverhaulXFarmersDelightStatusEffects.DUMPLINGS_FOOD_EFFECT_INSTANCE
				.addAttributeModifier(StaminaAttributes.MAX_STAMINA, FoodOverhaulXFarmersDelight.identifier("effect.dumplings_food_effect"), 5.0F, AttributeModifier.Operation.ADD_VALUE)
				.addAttributeModifier(StaminaAttributes.STAMINA_REGENERATION, FoodOverhaulXFarmersDelight.identifier("effect.dumplings_food_effect"), 3.0F, AttributeModifier.Operation.ADD_VALUE)
		;
		FoodOverhaulXFarmersDelightStatusEffects.EGG_SANDWICH_FOOD_EFFECT_INSTANCE
				.addAttributeModifier(StaminaAttributes.MAX_STAMINA, FoodOverhaulXFarmersDelight.identifier("effect.egg_sandwich_food_effect"), 5.0F, AttributeModifier.Operation.ADD_VALUE)
				.addAttributeModifier(StaminaAttributes.STAMINA_REGENERATION, FoodOverhaulXFarmersDelight.identifier("effect.egg_sandwich_food_effect"), 3.0F, AttributeModifier.Operation.ADD_VALUE)
		;
		FoodOverhaulXFarmersDelightStatusEffects.FISH_STEW_FOOD_EFFECT_INSTANCE
				.addAttributeModifier(StaminaAttributes.MAX_STAMINA, FoodOverhaulXFarmersDelight.identifier("effect.fish_stew_food_effect"), 5.0F, AttributeModifier.Operation.ADD_VALUE)
				.addAttributeModifier(StaminaAttributes.STAMINA_REGENERATION, FoodOverhaulXFarmersDelight.identifier("effect.fish_stew_food_effect"), 3.0F, AttributeModifier.Operation.ADD_VALUE)
		;
		FoodOverhaulXFarmersDelightStatusEffects.FRIED_EGG_FOOD_EFFECT_INSTANCE
				.addAttributeModifier(StaminaAttributes.MAX_STAMINA, FoodOverhaulXFarmersDelight.identifier("effect.fried_egg_food_effect"), 5.0F, AttributeModifier.Operation.ADD_VALUE)
				.addAttributeModifier(StaminaAttributes.STAMINA_REGENERATION, FoodOverhaulXFarmersDelight.identifier("effect.fried_egg_food_effect"), 3.0F, AttributeModifier.Operation.ADD_VALUE)
		;
		FoodOverhaulXFarmersDelightStatusEffects.FRIED_RICE_FOOD_EFFECT_INSTANCE
				.addAttributeModifier(StaminaAttributes.MAX_STAMINA, FoodOverhaulXFarmersDelight.identifier("effect.fried_rice_food_effect"), 5.0F, AttributeModifier.Operation.ADD_VALUE)
				.addAttributeModifier(StaminaAttributes.STAMINA_REGENERATION, FoodOverhaulXFarmersDelight.identifier("effect.fried_rice_food_effect"), 3.0F, AttributeModifier.Operation.ADD_VALUE)
		;
		FoodOverhaulXFarmersDelightStatusEffects.FRUIT_SALAD_FOOD_EFFECT_INSTANCE
				.addAttributeModifier(StaminaAttributes.MAX_STAMINA, FoodOverhaulXFarmersDelight.identifier("effect.fruit_salad_food_effect"), 10.0F, AttributeModifier.Operation.ADD_VALUE)
				.addAttributeModifier(StaminaAttributes.STAMINA_REGENERATION, FoodOverhaulXFarmersDelight.identifier("effect.fruit_salad_food_effect"), 3.0F, AttributeModifier.Operation.ADD_VALUE)
		;
		FoodOverhaulXFarmersDelightStatusEffects.GLEAMING_SALAD_FOOD_EFFECT_INSTANCE
				.addAttributeModifier(StaminaAttributes.MAX_STAMINA, FoodOverhaulXFarmersDelight.identifier("effect.fruit_salad_food_effect"), 10.0F, AttributeModifier.Operation.ADD_VALUE)
				.addAttributeModifier(StaminaAttributes.STAMINA_REGENERATION, FoodOverhaulXFarmersDelight.identifier("effect.fruit_salad_food_effect"), 3.0F, AttributeModifier.Operation.ADD_VALUE)
		;
		FoodOverhaulXFarmersDelightStatusEffects.GLOW_BERRY_CUSTARD_FOOD_EFFECT_INSTANCE
				.addAttributeModifier(StaminaAttributes.STAMINA_REGENERATION_DELAY_THRESHOLD, FoodOverhaulXFarmersDelight.identifier("effect.glow_berry_custard_food_effect"), -30.0F, AttributeModifier.Operation.ADD_VALUE)
				.addAttributeModifier(StaminaAttributes.STAMINA_TICK_THRESHOLD, FoodOverhaulXFarmersDelight.identifier("effect.glow_berry_custard_food_effect"), -10.0F, AttributeModifier.Operation.ADD_VALUE)
		;
		FoodOverhaulXFarmersDelightStatusEffects.GRILLED_SALMON_FOOD_EFFECT_INSTANCE
				.addAttributeModifier(StaminaAttributes.MAX_STAMINA, FoodOverhaulXFarmersDelight.identifier("effect.grilled_salmon_food_effect"), 30.0F, AttributeModifier.Operation.ADD_VALUE)
				.addAttributeModifier(StaminaAttributes.STAMINA_REGENERATION, FoodOverhaulXFarmersDelight.identifier("effect.grilled_salmon_food_effect"), 3.0F, AttributeModifier.Operation.ADD_VALUE)
		;
		FoodOverhaulXFarmersDelightStatusEffects.HAM_FOOD_EFFECT_INSTANCE
				.addAttributeModifier(StaminaAttributes.MAX_STAMINA, FoodOverhaulXFarmersDelight.identifier("effect.ham_food_effect"), 5.0F, AttributeModifier.Operation.ADD_VALUE)
				.addAttributeModifier(StaminaAttributes.STAMINA_REGENERATION, FoodOverhaulXFarmersDelight.identifier("effect.ham_food_effect"), 1.0F, AttributeModifier.Operation.ADD_VALUE)
		;
		FoodOverhaulXFarmersDelightStatusEffects.HAMBURGER_FOOD_EFFECT_INSTANCE
				.addAttributeModifier(StaminaAttributes.MAX_STAMINA, FoodOverhaulXFarmersDelight.identifier("effect.hamburger_food_effect"), 50.0F, AttributeModifier.Operation.ADD_VALUE)
				.addAttributeModifier(StaminaAttributes.STAMINA_REGENERATION, FoodOverhaulXFarmersDelight.identifier("effect.hamburger_food_effect"), 3.0F, AttributeModifier.Operation.ADD_VALUE)
		;
		FoodOverhaulXFarmersDelightStatusEffects.HONEY_COOKIE_FOOD_EFFECT_INSTANCE
				.addAttributeModifier(StaminaAttributes.MAX_STAMINA, FoodOverhaulXFarmersDelight.identifier("effect.honey_cookie_food_effect"), 50.0F, AttributeModifier.Operation.ADD_VALUE)
				.addAttributeModifier(StaminaAttributes.STAMINA_REGENERATION, FoodOverhaulXFarmersDelight.identifier("effect.honey_cookie_food_effect"), 3.0F, AttributeModifier.Operation.ADD_VALUE)
		;
		FoodOverhaulXFarmersDelightStatusEffects.HONEY_GLAZED_HAM_FOOD_EFFECT_INSTANCE
				.addAttributeModifier(StaminaAttributes.MAX_STAMINA, FoodOverhaulXFarmersDelight.identifier("effect.honey_glazed_ham_food_effect"), 3.0F, AttributeModifier.Operation.ADD_VALUE)
				.addAttributeModifier(StaminaAttributes.STAMINA_REGENERATION, FoodOverhaulXFarmersDelight.identifier("effect.honey_glazed_ham_food_effect"), 3.0F, AttributeModifier.Operation.ADD_VALUE)
		;
		FoodOverhaulXFarmersDelightStatusEffects.HOT_COCOA_FOOD_EFFECT_INSTANCE
				.addAttributeModifier(StaminaAttributes.MAX_STAMINA, FoodOverhaulXFarmersDelight.identifier("effect.hot_cocoa_food_effect"), 15.0F, AttributeModifier.Operation.ADD_VALUE)
				.addAttributeModifier(StaminaAttributes.STAMINA_REGENERATION, FoodOverhaulXFarmersDelight.identifier("effect.hot_cocoa_food_effect"), 3.0F, AttributeModifier.Operation.ADD_VALUE)
		;
		FoodOverhaulXFarmersDelightStatusEffects.KELP_ROLL_FOOD_EFFECT_INSTANCE
				.addAttributeModifier(StaminaAttributes.MAX_STAMINA, FoodOverhaulXFarmersDelight.identifier("effect.kelp_roll_food_effect"), 5.0F, AttributeModifier.Operation.ADD_VALUE)
				.addAttributeModifier(StaminaAttributes.STAMINA_REGENERATION, FoodOverhaulXFarmersDelight.identifier("effect.kelp_roll_food_effect"), 3.0F, AttributeModifier.Operation.ADD_VALUE)
		;
		FoodOverhaulXFarmersDelightStatusEffects.MELON_JUICE_FOOD_EFFECT_INSTANCE
				.addAttributeModifier(StaminaAttributes.MAX_STAMINA, FoodOverhaulXFarmersDelight.identifier("effect.melon_juice_food_effect"), 5.0F, AttributeModifier.Operation.ADD_VALUE)
				.addAttributeModifier(StaminaAttributes.STAMINA_REGENERATION, FoodOverhaulXFarmersDelight.identifier("effect.melon_juice_food_effect"), 3.0F, AttributeModifier.Operation.ADD_VALUE)
		;
		FoodOverhaulXFarmersDelightStatusEffects.MELON_POPSICLE_FOOD_EFFECT_INSTANCE
				.addAttributeModifier(StaminaAttributes.MAX_STAMINA, FoodOverhaulXFarmersDelight.identifier("effect.melon_popsicle_food_effect"), 15.0F, AttributeModifier.Operation.ADD_VALUE)
				.addAttributeModifier(StaminaAttributes.STAMINA_REGENERATION, FoodOverhaulXFarmersDelight.identifier("effect.melon_popsicle_food_effect"), 3.0F, AttributeModifier.Operation.ADD_VALUE)
		;
		FoodOverhaulXFarmersDelightStatusEffects.MIXED_SALAD_FOOD_EFFECT_INSTANCE
				.addAttributeModifier(StaminaAttributes.MAX_STAMINA, FoodOverhaulXFarmersDelight.identifier("effect.mixed_salad_food_effect"), 20.0F, AttributeModifier.Operation.ADD_VALUE)
				.addAttributeModifier(StaminaAttributes.STAMINA_REGENERATION, FoodOverhaulXFarmersDelight.identifier("effect.mixed_salad_food_effect"), 3.0F, AttributeModifier.Operation.ADD_VALUE)
		;
		FoodOverhaulXFarmersDelightStatusEffects.MUSHROOM_RICE_FOOD_EFFECT_INSTANCE
				.addAttributeModifier(StaminaAttributes.MAX_STAMINA, FoodOverhaulXFarmersDelight.identifier("effect.mushroom_rice_food_effect"), 7.0F, AttributeModifier.Operation.ADD_VALUE)
				.addAttributeModifier(StaminaAttributes.STAMINA_REGENERATION, FoodOverhaulXFarmersDelight.identifier("effect.mushroom_rice_food_effect"), 1.0F, AttributeModifier.Operation.ADD_VALUE)
		;
		FoodOverhaulXFarmersDelightStatusEffects.MUTTON_WRAP_FOOD_EFFECT_INSTANCE
				.addAttributeModifier(StaminaAttributes.MAX_STAMINA, FoodOverhaulXFarmersDelight.identifier("effect.mutton_wrap_food_effect"), 25.0F, AttributeModifier.Operation.ADD_VALUE)
				.addAttributeModifier(StaminaAttributes.STAMINA_REGENERATION, FoodOverhaulXFarmersDelight.identifier("effect.mutton_wrap_food_effect"), 4.0F, AttributeModifier.Operation.ADD_VALUE)
		;
		FoodOverhaulXFarmersDelightStatusEffects.NETHER_SALAD_FOOD_EFFECT_INSTANCE
				.addAttributeModifier(StaminaAttributes.MAX_STAMINA, FoodOverhaulXFarmersDelight.identifier("effect.nether_salad_food_effect"), 5.0F, AttributeModifier.Operation.ADD_VALUE)
		;
		FoodOverhaulXFarmersDelightStatusEffects.NOODLE_SOUP_FOOD_EFFECT_INSTANCE
				.addAttributeModifier(StaminaAttributes.MAX_STAMINA, FoodOverhaulXFarmersDelight.identifier("effect.noodle_soup_food_effect"), 5.0F, AttributeModifier.Operation.ADD_VALUE)
				.addAttributeModifier(StaminaAttributes.STAMINA_REGENERATION, FoodOverhaulXFarmersDelight.identifier("effect.noodle_soup_food_effect"), 1.0F, AttributeModifier.Operation.ADD_VALUE)
		;
		FoodOverhaulXFarmersDelightStatusEffects.ONION_FOOD_EFFECT_INSTANCE
				.addAttributeModifier(StaminaAttributes.MAX_STAMINA, FoodOverhaulXFarmersDelight.identifier("effect.onion_food_effect"), 5.0F, AttributeModifier.Operation.ADD_VALUE)
				.addAttributeModifier(StaminaAttributes.STAMINA_REGENERATION, FoodOverhaulXFarmersDelight.identifier("effect.onion_food_effect"), 1.0F, AttributeModifier.Operation.ADD_VALUE)
		;
		FoodOverhaulXFarmersDelightStatusEffects.ONION_SOUP_FOOD_EFFECT_INSTANCE
				.addAttributeModifier(StaminaAttributes.MAX_STAMINA, FoodOverhaulXFarmersDelight.identifier("effect.onion_food_effect"), 5.0F, AttributeModifier.Operation.ADD_VALUE)
				.addAttributeModifier(StaminaAttributes.STAMINA_REGENERATION, FoodOverhaulXFarmersDelight.identifier("effect.onion_food_effect"), 1.0F, AttributeModifier.Operation.ADD_VALUE)
		;
		FoodOverhaulXFarmersDelightStatusEffects.PASTA_WITH_MEATBALLS_FOOD_EFFECT_INSTANCE
				.addAttributeModifier(StaminaAttributes.MAX_STAMINA, FoodOverhaulXFarmersDelight.identifier("effect.pasta_with_meatballs_food_effect"), 5.0F, AttributeModifier.Operation.ADD_VALUE)
				.addAttributeModifier(StaminaAttributes.STAMINA_REGENERATION, FoodOverhaulXFarmersDelight.identifier("effect.pasta_with_meatballs_food_effect"), 1.0F, AttributeModifier.Operation.ADD_VALUE)
		;
		FoodOverhaulXFarmersDelightStatusEffects.PASTA_WITH_MUTTON_CHOP_FOOD_EFFECT_INSTANCE
				.addAttributeModifier(StaminaAttributes.MAX_STAMINA, FoodOverhaulXFarmersDelight.identifier("effect.pasta_with_mutton_chop_food_effect"), 5.0F, AttributeModifier.Operation.ADD_VALUE)
				.addAttributeModifier(StaminaAttributes.STAMINA_REGENERATION, FoodOverhaulXFarmersDelight.identifier("effect.pasta_with_mutton_chop_food_effect"), 1.0F, AttributeModifier.Operation.ADD_VALUE)
		;
		FoodOverhaulXFarmersDelightStatusEffects.PIE_CRUST_FOOD_EFFECT_INSTANCE
				.addAttributeModifier(StaminaAttributes.MAX_STAMINA, FoodOverhaulXFarmersDelight.identifier("effect.pasta_with_mutton_chop_food_effect"), 5.0F, AttributeModifier.Operation.ADD_VALUE)
				.addAttributeModifier(StaminaAttributes.STAMINA_REGENERATION, FoodOverhaulXFarmersDelight.identifier("effect.pasta_with_mutton_chop_food_effect"), 1.0F, AttributeModifier.Operation.ADD_VALUE)
		;
		FoodOverhaulXFarmersDelightStatusEffects.PUMPKIN_SLICE_FOOD_EFFECT_INSTANCE
				.addAttributeModifier(StaminaAttributes.MAX_STAMINA, FoodOverhaulXFarmersDelight.identifier("effect.pumpkin_slice_food_effect"), 5.0F, AttributeModifier.Operation.ADD_VALUE)
				.addAttributeModifier(StaminaAttributes.STAMINA_REGENERATION, FoodOverhaulXFarmersDelight.identifier("effect.pumpkin_slice_food_effect"), 1.0F, AttributeModifier.Operation.ADD_VALUE)
		;
		FoodOverhaulXFarmersDelightStatusEffects.PUMPKIN_SOUP_FOOD_EFFECT_INSTANCE
				.addAttributeModifier(StaminaAttributes.MAX_STAMINA, FoodOverhaulXFarmersDelight.identifier("effect.pumpkin_soup_food_effect"), 5.0F, AttributeModifier.Operation.ADD_VALUE)
				.addAttributeModifier(StaminaAttributes.STAMINA_REGENERATION, FoodOverhaulXFarmersDelight.identifier("effect.pumpkin_soup_food_effect"), 1.0F, AttributeModifier.Operation.ADD_VALUE)
		;
		FoodOverhaulXFarmersDelightStatusEffects.RATATOUILLE_FOOD_EFFECT_INSTANCE
				.addAttributeModifier(StaminaAttributes.MAX_STAMINA, FoodOverhaulXFarmersDelight.identifier("effect.ratatouille_food_effect"), 5.0F, AttributeModifier.Operation.ADD_VALUE)
				.addAttributeModifier(StaminaAttributes.STAMINA_REGENERATION, FoodOverhaulXFarmersDelight.identifier("effect.ratatouille_food_effect"), 1.0F, AttributeModifier.Operation.ADD_VALUE)
		;
		FoodOverhaulXFarmersDelightStatusEffects.RAW_PASTA_FOOD_EFFECT_INSTANCE
				.addAttributeModifier(StaminaAttributes.MAX_STAMINA, FoodOverhaulXFarmersDelight.identifier("effect.raw_pasta_food_effect"), 5.0F, AttributeModifier.Operation.ADD_VALUE)
				.addAttributeModifier(StaminaAttributes.STAMINA_REGENERATION, FoodOverhaulXFarmersDelight.identifier("effect.raw_pasta_food_effect"), 1.0F, AttributeModifier.Operation.ADD_VALUE)
		;
		FoodOverhaulXFarmersDelightStatusEffects.ROAST_CHICKEN_FOOD_EFFECT_INSTANCE
				.addAttributeModifier(StaminaAttributes.MAX_STAMINA, FoodOverhaulXFarmersDelight.identifier("effect.roast_chicken_food_effect"), 5.0F, AttributeModifier.Operation.ADD_VALUE)
				.addAttributeModifier(StaminaAttributes.STAMINA_REGENERATION, FoodOverhaulXFarmersDelight.identifier("effect.roast_chicken_food_effect"), 1.0F, AttributeModifier.Operation.ADD_VALUE)
		;
		FoodOverhaulXFarmersDelightStatusEffects.ROASTED_MUTTON_CHOPS_FOOD_EFFECT_INSTANCE
				.addAttributeModifier(StaminaAttributes.MAX_STAMINA, FoodOverhaulXFarmersDelight.identifier("effect.roasted_mutton_chops_food_effect"), 5.0F, AttributeModifier.Operation.ADD_VALUE)
				.addAttributeModifier(StaminaAttributes.STAMINA_REGENERATION, FoodOverhaulXFarmersDelight.identifier("effect.roasted_mutton_chops_food_effect"), 1.0F, AttributeModifier.Operation.ADD_VALUE)
		;
		FoodOverhaulXFarmersDelightStatusEffects.SALMON_ROLL_FOOD_EFFECT_INSTANCE
				.addAttributeModifier(StaminaAttributes.MAX_STAMINA, FoodOverhaulXFarmersDelight.identifier("effect.salmon_roll_food_effect"), 5.0F, AttributeModifier.Operation.ADD_VALUE)
				.addAttributeModifier(StaminaAttributes.STAMINA_REGENERATION, FoodOverhaulXFarmersDelight.identifier("effect.salmon_roll_food_effect"), 1.0F, AttributeModifier.Operation.ADD_VALUE)
		;
		FoodOverhaulXFarmersDelightStatusEffects.SHEPHERDS_PIE_FOOD_EFFECT_INSTANCE
				.addAttributeModifier(StaminaAttributes.MAX_STAMINA, FoodOverhaulXFarmersDelight.identifier("effect.shepherds_pie_food_effect"), 5.0F, AttributeModifier.Operation.ADD_VALUE)
				.addAttributeModifier(StaminaAttributes.STAMINA_REGENERATION, FoodOverhaulXFarmersDelight.identifier("effect.shepherds_pie_food_effect"), 1.0F, AttributeModifier.Operation.ADD_VALUE)
		;
		FoodOverhaulXFarmersDelightStatusEffects.SMOKED_HAM_FOOD_EFFECT_INSTANCE
				.addAttributeModifier(StaminaAttributes.MAX_STAMINA, FoodOverhaulXFarmersDelight.identifier("effect.smoked_ham_food_effect"), 5.0F, AttributeModifier.Operation.ADD_VALUE)
				.addAttributeModifier(StaminaAttributes.STAMINA_REGENERATION, FoodOverhaulXFarmersDelight.identifier("effect.smoked_ham_food_effect"), 1.0F, AttributeModifier.Operation.ADD_VALUE)
		;
		FoodOverhaulXFarmersDelightStatusEffects.SQUID_INK_PASTA_FOOD_EFFECT_INSTANCE
				.addAttributeModifier(StaminaAttributes.MAX_STAMINA, FoodOverhaulXFarmersDelight.identifier("effect.squid_ink_pasta_food_effect"), 5.0F, AttributeModifier.Operation.ADD_VALUE)
				.addAttributeModifier(StaminaAttributes.STAMINA_REGENERATION, FoodOverhaulXFarmersDelight.identifier("effect.squid_ink_pasta_food_effect"), 1.0F, AttributeModifier.Operation.ADD_VALUE)
		;
		FoodOverhaulXFarmersDelightStatusEffects.STEAK_AND_POTATOES_FOOD_EFFECT_INSTANCE
				.addAttributeModifier(StaminaAttributes.MAX_STAMINA, FoodOverhaulXFarmersDelight.identifier("effect.steak_and_potatoes_food_effect"), 5.0F, AttributeModifier.Operation.ADD_VALUE)
				.addAttributeModifier(StaminaAttributes.STAMINA_REGENERATION, FoodOverhaulXFarmersDelight.identifier("effect.steak_and_potatoes_food_effect"), 1.0F, AttributeModifier.Operation.ADD_VALUE)
		;
		FoodOverhaulXFarmersDelightStatusEffects.STUFFED_POTATO_FOOD_EFFECT_INSTANCE
				.addAttributeModifier(StaminaAttributes.MAX_STAMINA, FoodOverhaulXFarmersDelight.identifier("effect.stuffed_potato_food_effect"), 5.0F, AttributeModifier.Operation.ADD_VALUE)
				.addAttributeModifier(StaminaAttributes.STAMINA_REGENERATION, FoodOverhaulXFarmersDelight.identifier("effect.stuffed_potato_food_effect"), 1.0F, AttributeModifier.Operation.ADD_VALUE)
		;
		FoodOverhaulXFarmersDelightStatusEffects.STUFFED_PUMPKIN_FOOD_EFFECT_INSTANCE
				.addAttributeModifier(StaminaAttributes.MAX_STAMINA, FoodOverhaulXFarmersDelight.identifier("effect.stuffed_pumpkin_food_effect"), 5.0F, AttributeModifier.Operation.ADD_VALUE)
				.addAttributeModifier(StaminaAttributes.STAMINA_REGENERATION, FoodOverhaulXFarmersDelight.identifier("effect.stuffed_pumpkin_food_effect"), 1.0F, AttributeModifier.Operation.ADD_VALUE)
		;
		FoodOverhaulXFarmersDelightStatusEffects.SWEET_BERRY_CHEESECAKE_FOOD_EFFECT_INSTANCE
				.addAttributeModifier(StaminaAttributes.MAX_STAMINA, FoodOverhaulXFarmersDelight.identifier("effect.sweet_berry_cheesecake_food_effect"), 5.0F, AttributeModifier.Operation.ADD_VALUE)
				.addAttributeModifier(StaminaAttributes.STAMINA_REGENERATION, FoodOverhaulXFarmersDelight.identifier("effect.sweet_berry_cheesecake_food_effect"), 1.0F, AttributeModifier.Operation.ADD_VALUE)
		;
		FoodOverhaulXFarmersDelightStatusEffects.SWEET_BERRY_COOKIE_FOOD_EFFECT_INSTANCE
				.addAttributeModifier(StaminaAttributes.MAX_STAMINA, FoodOverhaulXFarmersDelight.identifier("effect.sweet_berry_cookie_food_effect"), 5.0F, AttributeModifier.Operation.ADD_VALUE)
				.addAttributeModifier(StaminaAttributes.STAMINA_REGENERATION, FoodOverhaulXFarmersDelight.identifier("effect.sweet_berry_cookie_food_effect"), 1.0F, AttributeModifier.Operation.ADD_VALUE)
		;
		FoodOverhaulXFarmersDelightStatusEffects.TOMATO_FOOD_EFFECT_INSTANCE
				.addAttributeModifier(StaminaAttributes.MAX_STAMINA, FoodOverhaulXFarmersDelight.identifier("effect.tomato_food_effect"), 5.0F, AttributeModifier.Operation.ADD_VALUE)
				.addAttributeModifier(StaminaAttributes.STAMINA_REGENERATION, FoodOverhaulXFarmersDelight.identifier("effect.tomato_food_effect"), 1.0F, AttributeModifier.Operation.ADD_VALUE)
		;
		FoodOverhaulXFarmersDelightStatusEffects.TOMATO_SAUCE_FOOD_EFFECT_INSTANCE
				.addAttributeModifier(StaminaAttributes.MAX_STAMINA, FoodOverhaulXFarmersDelight.identifier("effect.tomato_sauce_food_effect"), 5.0F, AttributeModifier.Operation.ADD_VALUE)
				.addAttributeModifier(StaminaAttributes.STAMINA_REGENERATION, FoodOverhaulXFarmersDelight.identifier("effect.tomato_sauce_food_effect"), 1.0F, AttributeModifier.Operation.ADD_VALUE)
		;
		FoodOverhaulXFarmersDelightStatusEffects.VEGETABLE_NOODLES_FOOD_EFFECT_INSTANCE
				.addAttributeModifier(StaminaAttributes.MAX_STAMINA, FoodOverhaulXFarmersDelight.identifier("effect.vegetable_noodles_food_effect"), 5.0F, AttributeModifier.Operation.ADD_VALUE)
				.addAttributeModifier(StaminaAttributes.STAMINA_REGENERATION, FoodOverhaulXFarmersDelight.identifier("effect.vegetable_noodles_food_effect"), 1.0F, AttributeModifier.Operation.ADD_VALUE)
		;
		FoodOverhaulXFarmersDelightStatusEffects.VEGETABLE_SOUP_FOOD_EFFECT_INSTANCE
				.addAttributeModifier(StaminaAttributes.MAX_STAMINA, FoodOverhaulXFarmersDelight.identifier("effect.vegetable_soup_food_effect"), 5.0F, AttributeModifier.Operation.ADD_VALUE)
				.addAttributeModifier(StaminaAttributes.STAMINA_REGENERATION, FoodOverhaulXFarmersDelight.identifier("effect.vegetable_soup_food_effect"), 1.0F, AttributeModifier.Operation.ADD_VALUE)
		;
		FoodOverhaulXFarmersDelightStatusEffects.WHEAT_DOUGH_FOOD_EFFECT_INSTANCE
				.addAttributeModifier(StaminaAttributes.MAX_STAMINA, FoodOverhaulXFarmersDelight.identifier("effect.vegetable_soup_food_effect"), 5.0F, AttributeModifier.Operation.ADD_VALUE)
				.addAttributeModifier(StaminaAttributes.STAMINA_REGENERATION, FoodOverhaulXFarmersDelight.identifier("effect.vegetable_soup_food_effect"), 1.0F, AttributeModifier.Operation.ADD_VALUE)
		;
	}
}
