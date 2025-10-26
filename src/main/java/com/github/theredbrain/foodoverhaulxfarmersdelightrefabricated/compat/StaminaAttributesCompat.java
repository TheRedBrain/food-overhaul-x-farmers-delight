package com.github.theredbrain.foodoverhaulxfarmersdelightrefabricated.compat;

import com.github.theredbrain.foodoverhaulxfarmersdelightrefabricated.FoodOverhaulXFarmersDelightRefabricated;
import com.github.theredbrain.foodoverhaulxfarmersdelightrefabricated.registry.StatusEffectsRegistry;
import com.github.theredbrain.staminaattributes.StaminaAttributes;
import net.minecraft.entity.attribute.EntityAttributeModifier;

public class StaminaAttributesCompat {
	public static void addAttributes() {
		StatusEffectsRegistry.APPLE_CIDER_FOOD_EFFECT
				.addAttributeModifier(StaminaAttributes.MAX_STAMINA, FoodOverhaulXFarmersDelightRefabricated.identifier("effect.apple_cider_food_effect"), 5.0F, EntityAttributeModifier.Operation.ADD_VALUE)
				.addAttributeModifier(StaminaAttributes.STAMINA_REGENERATION, FoodOverhaulXFarmersDelightRefabricated.identifier("effect.apple_cider_food_effect"), 1.0F, EntityAttributeModifier.Operation.ADD_VALUE)
		;
		StatusEffectsRegistry.APPLE_PIE_FOOD_EFFECT
				.addAttributeModifier(StaminaAttributes.MAX_STAMINA, FoodOverhaulXFarmersDelightRefabricated.identifier("effect.apple_pie_food_effect"), 7.0F, EntityAttributeModifier.Operation.ADD_VALUE)
				.addAttributeModifier(StaminaAttributes.STAMINA_REGENERATION, FoodOverhaulXFarmersDelightRefabricated.identifier("effect.apple_pie_food_effect"), 1.0F, EntityAttributeModifier.Operation.ADD_VALUE)
		;
		StatusEffectsRegistry.BEACON_AND_EGGS_FOOD_EFFECT
				.addAttributeModifier(StaminaAttributes.MAX_STAMINA, FoodOverhaulXFarmersDelightRefabricated.identifier("effect.bacon_and_eggs_food_effect"), 2.0F, EntityAttributeModifier.Operation.ADD_VALUE)
				.addAttributeModifier(StaminaAttributes.STAMINA_REGENERATION, FoodOverhaulXFarmersDelightRefabricated.identifier("effect.bacon_and_eggs_food_effect"), 2.0F, EntityAttributeModifier.Operation.ADD_VALUE)
		;
		StatusEffectsRegistry.BEACON_SANDWICH_FOOD_EFFECT
				.addAttributeModifier(StaminaAttributes.MAX_STAMINA, FoodOverhaulXFarmersDelightRefabricated.identifier("effect.bacon_sandwich_food_effect"), 5.0F, EntityAttributeModifier.Operation.ADD_VALUE)
				.addAttributeModifier(StaminaAttributes.STAMINA_REGENERATION, FoodOverhaulXFarmersDelightRefabricated.identifier("effect.bacon_sandwich_food_effect"), 2.0F, EntityAttributeModifier.Operation.ADD_VALUE)
		;
		StatusEffectsRegistry.BAKED_COD_STEW_FOOD_EFFECT
				.addAttributeModifier(StaminaAttributes.MAX_STAMINA, FoodOverhaulXFarmersDelightRefabricated.identifier("effect.baked_cod_stew_food_effect"), 10.0F, EntityAttributeModifier.Operation.ADD_VALUE)
				.addAttributeModifier(StaminaAttributes.STAMINA_REGENERATION, FoodOverhaulXFarmersDelightRefabricated.identifier("effect.baked_cod_stew_food_effect"), 2.0F, EntityAttributeModifier.Operation.ADD_VALUE)
		;
		StatusEffectsRegistry.BARBECUE_STICK_FOOD_EFFECT
				.addAttributeModifier(StaminaAttributes.MAX_STAMINA, FoodOverhaulXFarmersDelightRefabricated.identifier("effect.barbecue_stick_food_effect"), 10.0F, EntityAttributeModifier.Operation.ADD_VALUE)
				.addAttributeModifier(StaminaAttributes.STAMINA_REGENERATION, FoodOverhaulXFarmersDelightRefabricated.identifier("effect.barbecue_stick_food_effect"), 2.0F, EntityAttributeModifier.Operation.ADD_VALUE)
		;
		StatusEffectsRegistry.BEEF_STEW_FOOD_EFFECT
				.addAttributeModifier(StaminaAttributes.MAX_STAMINA, FoodOverhaulXFarmersDelightRefabricated.identifier("effect.beef_stew_food_effect"), 3.0F, EntityAttributeModifier.Operation.ADD_VALUE)
				.addAttributeModifier(StaminaAttributes.STAMINA_REGENERATION, FoodOverhaulXFarmersDelightRefabricated.identifier("effect.beef_stew_food_effect"), 2.0F, EntityAttributeModifier.Operation.ADD_VALUE)
		;
		StatusEffectsRegistry.BONE_BROTH_FOOD_EFFECT
				.addAttributeModifier(StaminaAttributes.MAX_STAMINA, FoodOverhaulXFarmersDelightRefabricated.identifier("effect.bone_broth_food_effect"), 25.0F, EntityAttributeModifier.Operation.ADD_VALUE)
				.addAttributeModifier(StaminaAttributes.STAMINA_REGENERATION, FoodOverhaulXFarmersDelightRefabricated.identifier("effect.bone_broth_food_effect"), 1.0F, EntityAttributeModifier.Operation.ADD_VALUE)
		;
		StatusEffectsRegistry.CABBAGE_FOOD_EFFECT
				.addAttributeModifier(StaminaAttributes.MAX_STAMINA, FoodOverhaulXFarmersDelightRefabricated.identifier("effect.cabbage_food_effect"), 5.0F, EntityAttributeModifier.Operation.ADD_VALUE)
				.addAttributeModifier(StaminaAttributes.STAMINA_REGENERATION, FoodOverhaulXFarmersDelightRefabricated.identifier("effect.cabbage_food_effect"), 1.0F, EntityAttributeModifier.Operation.ADD_VALUE)
		;
		StatusEffectsRegistry.CABBAGE_ROLLS_FOOD_EFFECT
				.addAttributeModifier(StaminaAttributes.STAMINA_REGENERATION, FoodOverhaulXFarmersDelightRefabricated.identifier("effect.cabbage_rolls_food_effect"), 2.0F, EntityAttributeModifier.Operation.ADD_VALUE)
		;
		StatusEffectsRegistry.CHICKEN_SANDWICH_FOOD_EFFECT
				.addAttributeModifier(StaminaAttributes.MAX_STAMINA, FoodOverhaulXFarmersDelightRefabricated.identifier("effect.chicken_sandwich_food_effect"), 2.0F, EntityAttributeModifier.Operation.ADD_VALUE)
				.addAttributeModifier(StaminaAttributes.STAMINA_REGENERATION, FoodOverhaulXFarmersDelightRefabricated.identifier("effect.chicken_sandwich_food_effect"), 2.0F, EntityAttributeModifier.Operation.ADD_VALUE)
		;
		StatusEffectsRegistry.CHICKEN_SOUP_FOOD_EFFECT
				.addAttributeModifier(StaminaAttributes.MAX_STAMINA, FoodOverhaulXFarmersDelightRefabricated.identifier("effect.chicken_soup_food_effect"), 3.0F, EntityAttributeModifier.Operation.ADD_VALUE)
				.addAttributeModifier(StaminaAttributes.STAMINA_REGENERATION, FoodOverhaulXFarmersDelightRefabricated.identifier("effect.chicken_soup_food_effect"), 1.0F, EntityAttributeModifier.Operation.ADD_VALUE)
		;
		StatusEffectsRegistry.CHOCOLATE_PIE_FOOD_EFFECT
				.addAttributeModifier(StaminaAttributes.MAX_STAMINA, FoodOverhaulXFarmersDelightRefabricated.identifier("effect.chocolate_pie_food_effect"), 2.0F, EntityAttributeModifier.Operation.ADD_VALUE)
				.addAttributeModifier(StaminaAttributes.STAMINA_REGENERATION, FoodOverhaulXFarmersDelightRefabricated.identifier("effect.chocolate_pie_food_effect"), 2.0F, EntityAttributeModifier.Operation.ADD_VALUE)
		;
		StatusEffectsRegistry.COD_ROLL_FOOD_EFFECT
				.addAttributeModifier(StaminaAttributes.MAX_STAMINA, FoodOverhaulXFarmersDelightRefabricated.identifier("effect.cod_roll_food_effect"), 5.0F, EntityAttributeModifier.Operation.ADD_VALUE)
				.addAttributeModifier(StaminaAttributes.STAMINA_REGENERATION, FoodOverhaulXFarmersDelightRefabricated.identifier("effect.cod_roll_food_effect"), 2.0F, EntityAttributeModifier.Operation.ADD_VALUE)
		;
		StatusEffectsRegistry.COOKED_RICE_FOOD_EFFECT
				.addAttributeModifier(StaminaAttributes.MAX_STAMINA, FoodOverhaulXFarmersDelightRefabricated.identifier("effect.cooked_rice_food_effect"), 5.0F, EntityAttributeModifier.Operation.ADD_VALUE)
				.addAttributeModifier(StaminaAttributes.STAMINA_REGENERATION, FoodOverhaulXFarmersDelightRefabricated.identifier("effect.cooked_rice_food_effect"), 3.0F, EntityAttributeModifier.Operation.ADD_VALUE)
		;
		StatusEffectsRegistry.DUMPLINGS_FOOD_EFFECT
				.addAttributeModifier(StaminaAttributes.MAX_STAMINA, FoodOverhaulXFarmersDelightRefabricated.identifier("effect.dumplings_food_effect"), 5.0F, EntityAttributeModifier.Operation.ADD_VALUE)
				.addAttributeModifier(StaminaAttributes.STAMINA_REGENERATION, FoodOverhaulXFarmersDelightRefabricated.identifier("effect.dumplings_food_effect"), 3.0F, EntityAttributeModifier.Operation.ADD_VALUE)
		;
		StatusEffectsRegistry.EGG_SANDWICH_FOOD_EFFECT
				.addAttributeModifier(StaminaAttributes.MAX_STAMINA, FoodOverhaulXFarmersDelightRefabricated.identifier("effect.egg_sandwich_food_effect"), 5.0F, EntityAttributeModifier.Operation.ADD_VALUE)
				.addAttributeModifier(StaminaAttributes.STAMINA_REGENERATION, FoodOverhaulXFarmersDelightRefabricated.identifier("effect.egg_sandwich_food_effect"), 3.0F, EntityAttributeModifier.Operation.ADD_VALUE)
		;
		StatusEffectsRegistry.FISH_STEW_FOOD_EFFECT
				.addAttributeModifier(StaminaAttributes.MAX_STAMINA, FoodOverhaulXFarmersDelightRefabricated.identifier("effect.fish_stew_food_effect"), 5.0F, EntityAttributeModifier.Operation.ADD_VALUE)
				.addAttributeModifier(StaminaAttributes.STAMINA_REGENERATION, FoodOverhaulXFarmersDelightRefabricated.identifier("effect.fish_stew_food_effect"), 3.0F, EntityAttributeModifier.Operation.ADD_VALUE)
		;
		StatusEffectsRegistry.FRIED_EGG_FOOD_EFFECT
				.addAttributeModifier(StaminaAttributes.MAX_STAMINA, FoodOverhaulXFarmersDelightRefabricated.identifier("effect.fried_egg_food_effect"), 5.0F, EntityAttributeModifier.Operation.ADD_VALUE)
				.addAttributeModifier(StaminaAttributes.STAMINA_REGENERATION, FoodOverhaulXFarmersDelightRefabricated.identifier("effect.fried_egg_food_effect"), 3.0F, EntityAttributeModifier.Operation.ADD_VALUE)
		;
		StatusEffectsRegistry.FRIED_RICE_FOOD_EFFECT
				.addAttributeModifier(StaminaAttributes.MAX_STAMINA, FoodOverhaulXFarmersDelightRefabricated.identifier("effect.fried_rice_food_effect"), 5.0F, EntityAttributeModifier.Operation.ADD_VALUE)
				.addAttributeModifier(StaminaAttributes.STAMINA_REGENERATION, FoodOverhaulXFarmersDelightRefabricated.identifier("effect.fried_rice_food_effect"), 3.0F, EntityAttributeModifier.Operation.ADD_VALUE)
		;
		StatusEffectsRegistry.FRUIT_SALAD_FOOD_EFFECT
				.addAttributeModifier(StaminaAttributes.MAX_STAMINA, FoodOverhaulXFarmersDelightRefabricated.identifier("effect.fruit_salad_food_effect"), 10.0F, EntityAttributeModifier.Operation.ADD_VALUE)
				.addAttributeModifier(StaminaAttributes.STAMINA_REGENERATION, FoodOverhaulXFarmersDelightRefabricated.identifier("effect.fruit_salad_food_effect"), 3.0F, EntityAttributeModifier.Operation.ADD_VALUE)
		;
		StatusEffectsRegistry.GLOW_BERRY_CUSTARD_FOOD_EFFECT
				.addAttributeModifier(StaminaAttributes.STAMINA_REGENERATION_DELAY_THRESHOLD, FoodOverhaulXFarmersDelightRefabricated.identifier("effect.glow_berry_custard_food_effect"), -30.0F, EntityAttributeModifier.Operation.ADD_VALUE)
				.addAttributeModifier(StaminaAttributes.STAMINA_TICK_THRESHOLD, FoodOverhaulXFarmersDelightRefabricated.identifier("effect.glow_berry_custard_food_effect"), -10.0F, EntityAttributeModifier.Operation.ADD_VALUE)
		;
		StatusEffectsRegistry.GRILLED_SALMON_FOOD_EFFECT
				.addAttributeModifier(StaminaAttributes.MAX_STAMINA, FoodOverhaulXFarmersDelightRefabricated.identifier("effect.grilled_salmon_food_effect"), 30.0F, EntityAttributeModifier.Operation.ADD_VALUE)
				.addAttributeModifier(StaminaAttributes.STAMINA_REGENERATION, FoodOverhaulXFarmersDelightRefabricated.identifier("effect.grilled_salmon_food_effect"), 3.0F, EntityAttributeModifier.Operation.ADD_VALUE)
		;
		StatusEffectsRegistry.HAM_FOOD_EFFECT
				.addAttributeModifier(StaminaAttributes.MAX_STAMINA, FoodOverhaulXFarmersDelightRefabricated.identifier("effect.ham_food_effect"), 5.0F, EntityAttributeModifier.Operation.ADD_VALUE)
				.addAttributeModifier(StaminaAttributes.STAMINA_REGENERATION, FoodOverhaulXFarmersDelightRefabricated.identifier("effect.ham_food_effect"), 1.0F, EntityAttributeModifier.Operation.ADD_VALUE)
		;
		StatusEffectsRegistry.HAMBURGER_FOOD_EFFECT
				.addAttributeModifier(StaminaAttributes.MAX_STAMINA, FoodOverhaulXFarmersDelightRefabricated.identifier("effect.hamburger_food_effect"), 50.0F, EntityAttributeModifier.Operation.ADD_VALUE)
				.addAttributeModifier(StaminaAttributes.STAMINA_REGENERATION, FoodOverhaulXFarmersDelightRefabricated.identifier("effect.hamburger_food_effect"), 3.0F, EntityAttributeModifier.Operation.ADD_VALUE)
		;
		StatusEffectsRegistry.HONEY_COOKIE_FOOD_EFFECT
				.addAttributeModifier(StaminaAttributes.MAX_STAMINA, FoodOverhaulXFarmersDelightRefabricated.identifier("effect.honey_cookie_food_effect"), 50.0F, EntityAttributeModifier.Operation.ADD_VALUE)
				.addAttributeModifier(StaminaAttributes.STAMINA_REGENERATION, FoodOverhaulXFarmersDelightRefabricated.identifier("effect.honey_cookie_food_effect"), 3.0F, EntityAttributeModifier.Operation.ADD_VALUE)
		;
		StatusEffectsRegistry.HONEY_GLAZED_HAM_FOOD_EFFECT
				.addAttributeModifier(StaminaAttributes.MAX_STAMINA, FoodOverhaulXFarmersDelightRefabricated.identifier("effect.honey_glazed_ham_food_effect"), 3.0F, EntityAttributeModifier.Operation.ADD_VALUE)
				.addAttributeModifier(StaminaAttributes.STAMINA_REGENERATION, FoodOverhaulXFarmersDelightRefabricated.identifier("effect.honey_glazed_ham_food_effect"), 3.0F, EntityAttributeModifier.Operation.ADD_VALUE)
		;
		StatusEffectsRegistry.HOT_COCOA_FOOD_EFFECT
				.addAttributeModifier(StaminaAttributes.MAX_STAMINA, FoodOverhaulXFarmersDelightRefabricated.identifier("effect.hot_cocoa_food_effect"), 15.0F, EntityAttributeModifier.Operation.ADD_VALUE)
				.addAttributeModifier(StaminaAttributes.STAMINA_REGENERATION, FoodOverhaulXFarmersDelightRefabricated.identifier("effect.hot_cocoa_food_effect"), 3.0F, EntityAttributeModifier.Operation.ADD_VALUE)
		;
		StatusEffectsRegistry.KELP_ROLL_FOOD_EFFECT
				.addAttributeModifier(StaminaAttributes.MAX_STAMINA, FoodOverhaulXFarmersDelightRefabricated.identifier("effect.kelp_roll_food_effect"), 5.0F, EntityAttributeModifier.Operation.ADD_VALUE)
				.addAttributeModifier(StaminaAttributes.STAMINA_REGENERATION, FoodOverhaulXFarmersDelightRefabricated.identifier("effect.kelp_roll_food_effect"), 3.0F, EntityAttributeModifier.Operation.ADD_VALUE)
		;
		StatusEffectsRegistry.MELON_JUICE_FOOD_EFFECT
				.addAttributeModifier(StaminaAttributes.MAX_STAMINA, FoodOverhaulXFarmersDelightRefabricated.identifier("effect.melon_juice_food_effect"), 5.0F, EntityAttributeModifier.Operation.ADD_VALUE)
				.addAttributeModifier(StaminaAttributes.STAMINA_REGENERATION, FoodOverhaulXFarmersDelightRefabricated.identifier("effect.melon_juice_food_effect"), 3.0F, EntityAttributeModifier.Operation.ADD_VALUE)
		;
		StatusEffectsRegistry.MELON_POPSICLE_FOOD_EFFECT
				.addAttributeModifier(StaminaAttributes.MAX_STAMINA, FoodOverhaulXFarmersDelightRefabricated.identifier("effect.melon_popsicle_food_effect"), 15.0F, EntityAttributeModifier.Operation.ADD_VALUE)
				.addAttributeModifier(StaminaAttributes.STAMINA_REGENERATION, FoodOverhaulXFarmersDelightRefabricated.identifier("effect.melon_popsicle_food_effect"), 3.0F, EntityAttributeModifier.Operation.ADD_VALUE)
		;
		StatusEffectsRegistry.MIXED_SALAD_FOOD_EFFECT
				.addAttributeModifier(StaminaAttributes.MAX_STAMINA, FoodOverhaulXFarmersDelightRefabricated.identifier("effect.mixed_salad_food_effect"), 20.0F, EntityAttributeModifier.Operation.ADD_VALUE)
				.addAttributeModifier(StaminaAttributes.STAMINA_REGENERATION, FoodOverhaulXFarmersDelightRefabricated.identifier("effect.mixed_salad_food_effect"), 3.0F, EntityAttributeModifier.Operation.ADD_VALUE)
		;
		StatusEffectsRegistry.MUSHROOM_RICE_FOOD_EFFECT
				.addAttributeModifier(StaminaAttributes.MAX_STAMINA, FoodOverhaulXFarmersDelightRefabricated.identifier("effect.mushroom_rice_food_effect"), 7.0F, EntityAttributeModifier.Operation.ADD_VALUE)
				.addAttributeModifier(StaminaAttributes.STAMINA_REGENERATION, FoodOverhaulXFarmersDelightRefabricated.identifier("effect.mushroom_rice_food_effect"), 1.0F, EntityAttributeModifier.Operation.ADD_VALUE)
		;
		StatusEffectsRegistry.MUTTON_WRAP_FOOD_EFFECT
				.addAttributeModifier(StaminaAttributes.MAX_STAMINA, FoodOverhaulXFarmersDelightRefabricated.identifier("effect.mutton_wrap_food_effect"), 25.0F, EntityAttributeModifier.Operation.ADD_VALUE)
				.addAttributeModifier(StaminaAttributes.STAMINA_REGENERATION, FoodOverhaulXFarmersDelightRefabricated.identifier("effect.mutton_wrap_food_effect"), 4.0F, EntityAttributeModifier.Operation.ADD_VALUE)
		;
		StatusEffectsRegistry.NETHER_SALAD_FOOD_EFFECT
				.addAttributeModifier(StaminaAttributes.MAX_STAMINA, FoodOverhaulXFarmersDelightRefabricated.identifier("effect.nether_salad_food_effect"), 5.0F, EntityAttributeModifier.Operation.ADD_VALUE)
		;
		StatusEffectsRegistry.NOODLE_SOUP_FOOD_EFFECT
				.addAttributeModifier(StaminaAttributes.MAX_STAMINA, FoodOverhaulXFarmersDelightRefabricated.identifier("effect.noodle_soup_food_effect"), 5.0F, EntityAttributeModifier.Operation.ADD_VALUE)
				.addAttributeModifier(StaminaAttributes.STAMINA_REGENERATION, FoodOverhaulXFarmersDelightRefabricated.identifier("effect.noodle_soup_food_effect"), 1.0F, EntityAttributeModifier.Operation.ADD_VALUE)
		;
		StatusEffectsRegistry.ONION_FOOD_EFFECT
				.addAttributeModifier(StaminaAttributes.MAX_STAMINA, FoodOverhaulXFarmersDelightRefabricated.identifier("effect.onion_food_effect"), 5.0F, EntityAttributeModifier.Operation.ADD_VALUE)
				.addAttributeModifier(StaminaAttributes.STAMINA_REGENERATION, FoodOverhaulXFarmersDelightRefabricated.identifier("effect.onion_food_effect"), 1.0F, EntityAttributeModifier.Operation.ADD_VALUE)
		;
		StatusEffectsRegistry.PASTA_WITH_MEATBALLS_FOOD_EFFECT
				.addAttributeModifier(StaminaAttributes.MAX_STAMINA, FoodOverhaulXFarmersDelightRefabricated.identifier("effect.pasta_with_meatballs_food_effect"), 5.0F, EntityAttributeModifier.Operation.ADD_VALUE)
				.addAttributeModifier(StaminaAttributes.STAMINA_REGENERATION, FoodOverhaulXFarmersDelightRefabricated.identifier("effect.pasta_with_meatballs_food_effect"), 1.0F, EntityAttributeModifier.Operation.ADD_VALUE)
		;
		StatusEffectsRegistry.PASTA_WITH_MUTTON_CHOP_FOOD_EFFECT
				.addAttributeModifier(StaminaAttributes.MAX_STAMINA, FoodOverhaulXFarmersDelightRefabricated.identifier("effect.pasta_with_mutton_chop_food_effect"), 5.0F, EntityAttributeModifier.Operation.ADD_VALUE)
				.addAttributeModifier(StaminaAttributes.STAMINA_REGENERATION, FoodOverhaulXFarmersDelightRefabricated.identifier("effect.pasta_with_mutton_chop_food_effect"), 1.0F, EntityAttributeModifier.Operation.ADD_VALUE)
		;
		StatusEffectsRegistry.PUMPKIN_SLICE_FOOD_EFFECT
				.addAttributeModifier(StaminaAttributes.MAX_STAMINA, FoodOverhaulXFarmersDelightRefabricated.identifier("effect.pumpkin_slice_food_effect"), 5.0F, EntityAttributeModifier.Operation.ADD_VALUE)
				.addAttributeModifier(StaminaAttributes.STAMINA_REGENERATION, FoodOverhaulXFarmersDelightRefabricated.identifier("effect.pumpkin_slice_food_effect"), 1.0F, EntityAttributeModifier.Operation.ADD_VALUE)
		;
		StatusEffectsRegistry.PUMPKIN_SOUP_FOOD_EFFECT
				.addAttributeModifier(StaminaAttributes.MAX_STAMINA, FoodOverhaulXFarmersDelightRefabricated.identifier("effect.pumpkin_soup_food_effect"), 5.0F, EntityAttributeModifier.Operation.ADD_VALUE)
				.addAttributeModifier(StaminaAttributes.STAMINA_REGENERATION, FoodOverhaulXFarmersDelightRefabricated.identifier("effect.pumpkin_soup_food_effect"), 1.0F, EntityAttributeModifier.Operation.ADD_VALUE)
		;
		StatusEffectsRegistry.RATATOUILLE_FOOD_EFFECT
				.addAttributeModifier(StaminaAttributes.MAX_STAMINA, FoodOverhaulXFarmersDelightRefabricated.identifier("effect.ratatouille_food_effect"), 5.0F, EntityAttributeModifier.Operation.ADD_VALUE)
				.addAttributeModifier(StaminaAttributes.STAMINA_REGENERATION, FoodOverhaulXFarmersDelightRefabricated.identifier("effect.ratatouille_food_effect"), 1.0F, EntityAttributeModifier.Operation.ADD_VALUE)
		;
		StatusEffectsRegistry.RAW_PASTA_FOOD_EFFECT
				.addAttributeModifier(StaminaAttributes.MAX_STAMINA, FoodOverhaulXFarmersDelightRefabricated.identifier("effect.raw_pasta_food_effect"), 5.0F, EntityAttributeModifier.Operation.ADD_VALUE)
				.addAttributeModifier(StaminaAttributes.STAMINA_REGENERATION, FoodOverhaulXFarmersDelightRefabricated.identifier("effect.raw_pasta_food_effect"), 1.0F, EntityAttributeModifier.Operation.ADD_VALUE)
		;
		StatusEffectsRegistry.ROAST_CHICKEN_FOOD_EFFECT
				.addAttributeModifier(StaminaAttributes.MAX_STAMINA, FoodOverhaulXFarmersDelightRefabricated.identifier("effect.roast_chicken_food_effect"), 5.0F, EntityAttributeModifier.Operation.ADD_VALUE)
				.addAttributeModifier(StaminaAttributes.STAMINA_REGENERATION, FoodOverhaulXFarmersDelightRefabricated.identifier("effect.roast_chicken_food_effect"), 1.0F, EntityAttributeModifier.Operation.ADD_VALUE)
		;
		StatusEffectsRegistry.ROASTED_MUTTON_CHOPS_FOOD_EFFECT
				.addAttributeModifier(StaminaAttributes.MAX_STAMINA, FoodOverhaulXFarmersDelightRefabricated.identifier("effect.roasted_mutton_chops_food_effect"), 5.0F, EntityAttributeModifier.Operation.ADD_VALUE)
				.addAttributeModifier(StaminaAttributes.STAMINA_REGENERATION, FoodOverhaulXFarmersDelightRefabricated.identifier("effect.roasted_mutton_chops_food_effect"), 1.0F, EntityAttributeModifier.Operation.ADD_VALUE)
		;
		StatusEffectsRegistry.SALMON_ROLL_FOOD_EFFECT
				.addAttributeModifier(StaminaAttributes.MAX_STAMINA, FoodOverhaulXFarmersDelightRefabricated.identifier("effect.salmon_roll_food_effect"), 5.0F, EntityAttributeModifier.Operation.ADD_VALUE)
				.addAttributeModifier(StaminaAttributes.STAMINA_REGENERATION, FoodOverhaulXFarmersDelightRefabricated.identifier("effect.salmon_roll_food_effect"), 1.0F, EntityAttributeModifier.Operation.ADD_VALUE)
		;
		StatusEffectsRegistry.SHEPHERDS_PIE_FOOD_EFFECT
				.addAttributeModifier(StaminaAttributes.MAX_STAMINA, FoodOverhaulXFarmersDelightRefabricated.identifier("effect.shepherds_pie_food_effect"), 5.0F, EntityAttributeModifier.Operation.ADD_VALUE)
				.addAttributeModifier(StaminaAttributes.STAMINA_REGENERATION, FoodOverhaulXFarmersDelightRefabricated.identifier("effect.shepherds_pie_food_effect"), 1.0F, EntityAttributeModifier.Operation.ADD_VALUE)
		;
		StatusEffectsRegistry.SMOKED_HAM_FOOD_EFFECT
				.addAttributeModifier(StaminaAttributes.MAX_STAMINA, FoodOverhaulXFarmersDelightRefabricated.identifier("effect.smoked_ham_food_effect"), 5.0F, EntityAttributeModifier.Operation.ADD_VALUE)
				.addAttributeModifier(StaminaAttributes.STAMINA_REGENERATION, FoodOverhaulXFarmersDelightRefabricated.identifier("effect.smoked_ham_food_effect"), 1.0F, EntityAttributeModifier.Operation.ADD_VALUE)
		;
		StatusEffectsRegistry.SQUID_INK_PASTA_FOOD_EFFECT
				.addAttributeModifier(StaminaAttributes.MAX_STAMINA, FoodOverhaulXFarmersDelightRefabricated.identifier("effect.squid_ink_pasta_food_effect"), 5.0F, EntityAttributeModifier.Operation.ADD_VALUE)
				.addAttributeModifier(StaminaAttributes.STAMINA_REGENERATION, FoodOverhaulXFarmersDelightRefabricated.identifier("effect.squid_ink_pasta_food_effect"), 1.0F, EntityAttributeModifier.Operation.ADD_VALUE)
		;
		StatusEffectsRegistry.STEAK_AND_POTATOES_FOOD_EFFECT
				.addAttributeModifier(StaminaAttributes.MAX_STAMINA, FoodOverhaulXFarmersDelightRefabricated.identifier("effect.steak_and_potatoes_food_effect"), 5.0F, EntityAttributeModifier.Operation.ADD_VALUE)
				.addAttributeModifier(StaminaAttributes.STAMINA_REGENERATION, FoodOverhaulXFarmersDelightRefabricated.identifier("effect.steak_and_potatoes_food_effect"), 1.0F, EntityAttributeModifier.Operation.ADD_VALUE)
		;
		StatusEffectsRegistry.STUFFED_POTATO_FOOD_EFFECT
				.addAttributeModifier(StaminaAttributes.MAX_STAMINA, FoodOverhaulXFarmersDelightRefabricated.identifier("effect.stuffed_potato_food_effect"), 5.0F, EntityAttributeModifier.Operation.ADD_VALUE)
				.addAttributeModifier(StaminaAttributes.STAMINA_REGENERATION, FoodOverhaulXFarmersDelightRefabricated.identifier("effect.stuffed_potato_food_effect"), 1.0F, EntityAttributeModifier.Operation.ADD_VALUE)
		;
		StatusEffectsRegistry.STUFFED_PUMPKIN_FOOD_EFFECT
				.addAttributeModifier(StaminaAttributes.MAX_STAMINA, FoodOverhaulXFarmersDelightRefabricated.identifier("effect.stuffed_pumpkin_food_effect"), 5.0F, EntityAttributeModifier.Operation.ADD_VALUE)
				.addAttributeModifier(StaminaAttributes.STAMINA_REGENERATION, FoodOverhaulXFarmersDelightRefabricated.identifier("effect.stuffed_pumpkin_food_effect"), 1.0F, EntityAttributeModifier.Operation.ADD_VALUE)
		;
		StatusEffectsRegistry.SWEET_BERRY_CHEESECAKE_FOOD_EFFECT
				.addAttributeModifier(StaminaAttributes.MAX_STAMINA, FoodOverhaulXFarmersDelightRefabricated.identifier("effect.sweet_berry_cheesecake_food_effect"), 5.0F, EntityAttributeModifier.Operation.ADD_VALUE)
				.addAttributeModifier(StaminaAttributes.STAMINA_REGENERATION, FoodOverhaulXFarmersDelightRefabricated.identifier("effect.sweet_berry_cheesecake_food_effect"), 1.0F, EntityAttributeModifier.Operation.ADD_VALUE)
		;
		StatusEffectsRegistry.SWEET_BERRY_COOKIE_FOOD_EFFECT
				.addAttributeModifier(StaminaAttributes.MAX_STAMINA, FoodOverhaulXFarmersDelightRefabricated.identifier("effect.sweet_berry_cookie_food_effect"), 5.0F, EntityAttributeModifier.Operation.ADD_VALUE)
				.addAttributeModifier(StaminaAttributes.STAMINA_REGENERATION, FoodOverhaulXFarmersDelightRefabricated.identifier("effect.sweet_berry_cookie_food_effect"), 1.0F, EntityAttributeModifier.Operation.ADD_VALUE)
		;
		StatusEffectsRegistry.TOMATO_FOOD_EFFECT
				.addAttributeModifier(StaminaAttributes.MAX_STAMINA, FoodOverhaulXFarmersDelightRefabricated.identifier("effect.tomato_food_effect"), 5.0F, EntityAttributeModifier.Operation.ADD_VALUE)
				.addAttributeModifier(StaminaAttributes.STAMINA_REGENERATION, FoodOverhaulXFarmersDelightRefabricated.identifier("effect.tomato_food_effect"), 1.0F, EntityAttributeModifier.Operation.ADD_VALUE)
		;
		StatusEffectsRegistry.TOMATO_SAUCE_FOOD_EFFECT
				.addAttributeModifier(StaminaAttributes.MAX_STAMINA, FoodOverhaulXFarmersDelightRefabricated.identifier("effect.tomato_sauce_food_effect"), 5.0F, EntityAttributeModifier.Operation.ADD_VALUE)
				.addAttributeModifier(StaminaAttributes.STAMINA_REGENERATION, FoodOverhaulXFarmersDelightRefabricated.identifier("effect.tomato_sauce_food_effect"), 1.0F, EntityAttributeModifier.Operation.ADD_VALUE)
		;
		StatusEffectsRegistry.VEGETABLE_NOODLES_FOOD_EFFECT
				.addAttributeModifier(StaminaAttributes.MAX_STAMINA, FoodOverhaulXFarmersDelightRefabricated.identifier("effect.vegetable_noodles_food_effect"), 5.0F, EntityAttributeModifier.Operation.ADD_VALUE)
				.addAttributeModifier(StaminaAttributes.STAMINA_REGENERATION, FoodOverhaulXFarmersDelightRefabricated.identifier("effect.vegetable_noodles_food_effect"), 1.0F, EntityAttributeModifier.Operation.ADD_VALUE)
		;
		StatusEffectsRegistry.VEGETABLE_SOUP_FOOD_EFFECT
				.addAttributeModifier(StaminaAttributes.MAX_STAMINA, FoodOverhaulXFarmersDelightRefabricated.identifier("effect.vegetable_soup_food_effect"), 5.0F, EntityAttributeModifier.Operation.ADD_VALUE)
				.addAttributeModifier(StaminaAttributes.STAMINA_REGENERATION, FoodOverhaulXFarmersDelightRefabricated.identifier("effect.vegetable_soup_food_effect"), 1.0F, EntityAttributeModifier.Operation.ADD_VALUE)
		;
	}
}
