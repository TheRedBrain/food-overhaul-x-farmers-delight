package com.github.theredbrain.foodoverhaulfarmersdelight.compat;

import com.github.theredbrain.foodoverhaulfarmersdelight.FoodOverhaulFarmersDelight;
import com.github.theredbrain.foodoverhaulfarmersdelight.registry.FoodOverhaulFarmersDelightStatusEffects;
import com.github.theredbrain.healthregenerationoverhaul.HealthRegenerationOverhaul;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;

public class HealthRegenerationOverhaulCompat {
	public static void addAttributes() {
		FoodOverhaulFarmersDelightStatusEffects.BACON_AND_EGGS_FOOD_EFFECT_INSTANCE
				.addAttributeModifier(HealthRegenerationOverhaul.HEALTH_REGENERATION, FoodOverhaulFarmersDelight.identifier("effect.bacon_and_eggs_food_effect"), 2.0F, AttributeModifier.Operation.ADD_VALUE)
		;
		FoodOverhaulFarmersDelightStatusEffects.BACON_SANDWICH_FOOD_EFFECT_INSTANCE
				.addAttributeModifier(HealthRegenerationOverhaul.HEALTH_REGENERATION, FoodOverhaulFarmersDelight.identifier("effect.bacon_sandwich_food_effect"), 1.0F, AttributeModifier.Operation.ADD_VALUE)
		;
		FoodOverhaulFarmersDelightStatusEffects.BAKED_COD_STEW_FOOD_EFFECT_INSTANCE
				.addAttributeModifier(HealthRegenerationOverhaul.HEALTH_REGENERATION, FoodOverhaulFarmersDelight.identifier("effect.baked_cod_stew_food_effect"), 2.0F, AttributeModifier.Operation.ADD_VALUE)
		;
		FoodOverhaulFarmersDelightStatusEffects.CHICKEN_SANDWICH_FOOD_EFFECT_INSTANCE
				.addAttributeModifier(HealthRegenerationOverhaul.HEALTH_REGENERATION, FoodOverhaulFarmersDelight.identifier("effect.chicken_sandwich_food_effect"), 1.0F, AttributeModifier.Operation.ADD_VALUE)
		;
		FoodOverhaulFarmersDelightStatusEffects.CHOCOLATE_PIE_FOOD_EFFECT_INSTANCE
				.addAttributeModifier(HealthRegenerationOverhaul.HEALTH_REGENERATION, FoodOverhaulFarmersDelight.identifier("effect.chocolate_pie_food_effect"), 4.0F, AttributeModifier.Operation.ADD_VALUE)
		;
		FoodOverhaulFarmersDelightStatusEffects.COD_ROLL_FOOD_EFFECT_INSTANCE
				.addAttributeModifier(HealthRegenerationOverhaul.HEALTH_REGENERATION, FoodOverhaulFarmersDelight.identifier("effect.cod_roll_food_effect"), 2.0F, AttributeModifier.Operation.ADD_VALUE)
		;
		FoodOverhaulFarmersDelightStatusEffects.DUMPLINGS_FOOD_EFFECT_INSTANCE
				.addAttributeModifier(HealthRegenerationOverhaul.HEALTH_REGENERATION, FoodOverhaulFarmersDelight.identifier("effect.dumplings_food_effect"), 1.0F, AttributeModifier.Operation.ADD_VALUE)
		;
		FoodOverhaulFarmersDelightStatusEffects.EGG_SANDWICH_FOOD_EFFECT_INSTANCE
				.addAttributeModifier(HealthRegenerationOverhaul.HEALTH_REGENERATION, FoodOverhaulFarmersDelight.identifier("effect.egg_sandwich_food_effect"), 3.0F, AttributeModifier.Operation.ADD_VALUE)
		;
		FoodOverhaulFarmersDelightStatusEffects.FISH_STEW_FOOD_EFFECT_INSTANCE
				.addAttributeModifier(HealthRegenerationOverhaul.HEALTH_REGENERATION, FoodOverhaulFarmersDelight.identifier("effect.fish_stew_food_effect"), 1.0F, AttributeModifier.Operation.ADD_VALUE)
		;
		FoodOverhaulFarmersDelightStatusEffects.FRIED_EGG_FOOD_EFFECT_INSTANCE
				.addAttributeModifier(HealthRegenerationOverhaul.HEALTH_REGENERATION, FoodOverhaulFarmersDelight.identifier("effect.fried_egg_food_effect"), 1.0F, AttributeModifier.Operation.ADD_VALUE)
		;
		FoodOverhaulFarmersDelightStatusEffects.FRIED_RICE_FOOD_EFFECT_INSTANCE
				.addAttributeModifier(HealthRegenerationOverhaul.HEALTH_REGENERATION, FoodOverhaulFarmersDelight.identifier("effect.fried_rice_food_effect"), 1.0F, AttributeModifier.Operation.ADD_VALUE)
		;
		FoodOverhaulFarmersDelightStatusEffects.GLOW_BERRY_CUSTARD_FOOD_EFFECT_INSTANCE
				.addAttributeModifier(HealthRegenerationOverhaul.HEALTH_REGENERATION, FoodOverhaulFarmersDelight.identifier("effect.glow_berry_custard_food_effect"), 2.0F, AttributeModifier.Operation.ADD_VALUE)
		;
		FoodOverhaulFarmersDelightStatusEffects.GRILLED_SALMON_FOOD_EFFECT_INSTANCE
				.addAttributeModifier(HealthRegenerationOverhaul.HEALTH_REGENERATION, FoodOverhaulFarmersDelight.identifier("effect.grilled_salmon_food_effect"), 1.0F, AttributeModifier.Operation.ADD_VALUE)
		;
		FoodOverhaulFarmersDelightStatusEffects.HAMBURGER_FOOD_EFFECT_INSTANCE
				.addAttributeModifier(HealthRegenerationOverhaul.HEALTH_REGENERATION, FoodOverhaulFarmersDelight.identifier("effect.hamburger_food_effect"), 1.0F, AttributeModifier.Operation.ADD_VALUE)
		;
		FoodOverhaulFarmersDelightStatusEffects.HOT_COCOA_FOOD_EFFECT_INSTANCE
				.addAttributeModifier(HealthRegenerationOverhaul.HEALTH_REGENERATION, FoodOverhaulFarmersDelight.identifier("effect.hot_cocoa_food_effect"), 1.0F, AttributeModifier.Operation.ADD_VALUE)
		;
		FoodOverhaulFarmersDelightStatusEffects.MUTTON_WRAP_FOOD_EFFECT_INSTANCE
				.addAttributeModifier(HealthRegenerationOverhaul.HEALTH_REGENERATION, FoodOverhaulFarmersDelight.identifier("effect.mutton_wrap_food_effect"), 1.0F, AttributeModifier.Operation.ADD_VALUE)
		;
//		FoodOverhaulXFarmersDelightStatusEffects.NETHER_SALAD_FOOD_EFFECT_INSTANCE // TODO Minecrawl
//				.addAttributeModifier(HealthRegenerationOverhaul.HEALTH_TICK_THRESHOLD, FoodOverhaulXFarmersDelight.identifier("effect.nether_salad_food_effect"), 0.5F, AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL)
//		;
		FoodOverhaulFarmersDelightStatusEffects.NOODLE_SOUP_FOOD_EFFECT_INSTANCE
				.addAttributeModifier(HealthRegenerationOverhaul.HEALTH_REGENERATION, FoodOverhaulFarmersDelight.identifier("effect.noodle_soup_food_effect"), 2.0F, AttributeModifier.Operation.ADD_VALUE)
		;
		FoodOverhaulFarmersDelightStatusEffects.ONION_SOUP_FOOD_EFFECT_INSTANCE
				.addAttributeModifier(HealthRegenerationOverhaul.HEALTH_REGENERATION, FoodOverhaulFarmersDelight.identifier("effect.onion_soup_food_effect"), 2.0F, AttributeModifier.Operation.ADD_VALUE)
		;
		FoodOverhaulFarmersDelightStatusEffects.PASTA_WITH_MEATBALLS_FOOD_EFFECT_INSTANCE
				.addAttributeModifier(HealthRegenerationOverhaul.HEALTH_REGENERATION, FoodOverhaulFarmersDelight.identifier("effect.pasta_with_meatballs_food_effect"), 1.0F, AttributeModifier.Operation.ADD_VALUE)
		;
		FoodOverhaulFarmersDelightStatusEffects.PASTA_WITH_MUTTON_CHOP_FOOD_EFFECT_INSTANCE
				.addAttributeModifier(HealthRegenerationOverhaul.HEALTH_REGENERATION, FoodOverhaulFarmersDelight.identifier("effect.pasta_with_mutton_chop_food_effect"), 1.0F, AttributeModifier.Operation.ADD_VALUE)
		;
		FoodOverhaulFarmersDelightStatusEffects.PUMPKIN_SOUP_FOOD_EFFECT_INSTANCE
				.addAttributeModifier(HealthRegenerationOverhaul.HEALTH_REGENERATION, FoodOverhaulFarmersDelight.identifier("effect.pumpkin_soup_food_effect"), 1.0F, AttributeModifier.Operation.ADD_VALUE)
		;
		FoodOverhaulFarmersDelightStatusEffects.ROAST_CHICKEN_FOOD_EFFECT_INSTANCE
				.addAttributeModifier(HealthRegenerationOverhaul.HEALTH_REGENERATION, FoodOverhaulFarmersDelight.identifier("effect.roast_chicken_food_effect"), 2.0F, AttributeModifier.Operation.ADD_VALUE)
		;
		FoodOverhaulFarmersDelightStatusEffects.SALMON_ROLL_FOOD_EFFECT_INSTANCE
				.addAttributeModifier(HealthRegenerationOverhaul.HEALTH_REGENERATION, FoodOverhaulFarmersDelight.identifier("effect.salmon_roll_food_effect"), 2.0F, AttributeModifier.Operation.ADD_VALUE)
		;
		FoodOverhaulFarmersDelightStatusEffects.SHEPHERDS_PIE_FOOD_EFFECT_INSTANCE
				.addAttributeModifier(HealthRegenerationOverhaul.HEALTH_REGENERATION, FoodOverhaulFarmersDelight.identifier("effect.shepherds_pie_food_effect"), 1.0F, AttributeModifier.Operation.ADD_VALUE)
		;
		FoodOverhaulFarmersDelightStatusEffects.SQUID_INK_PASTA_FOOD_EFFECT_INSTANCE
				.addAttributeModifier(HealthRegenerationOverhaul.HEALTH_REGENERATION, FoodOverhaulFarmersDelight.identifier("effect.squid_ink_pasta_food_effect"), 1.0F, AttributeModifier.Operation.ADD_VALUE)
		;
		FoodOverhaulFarmersDelightStatusEffects.STUFFED_POTATO_FOOD_EFFECT_INSTANCE
				.addAttributeModifier(HealthRegenerationOverhaul.HEALTH_REGENERATION, FoodOverhaulFarmersDelight.identifier("effect.stuffed_potato_food_effect"), 1.0F, AttributeModifier.Operation.ADD_VALUE)
		;
		FoodOverhaulFarmersDelightStatusEffects.SWEET_BERRY_CHEESECAKE_FOOD_EFFECT_INSTANCE
				.addAttributeModifier(HealthRegenerationOverhaul.HEALTH_REGENERATION, FoodOverhaulFarmersDelight.identifier("effect.sweet_berry_cheesecake_food_effect"), 3.0F, AttributeModifier.Operation.ADD_VALUE)
		;
		FoodOverhaulFarmersDelightStatusEffects.VEGETABLE_NOODLES_FOOD_EFFECT_INSTANCE
				.addAttributeModifier(HealthRegenerationOverhaul.HEALTH_REGENERATION, FoodOverhaulFarmersDelight.identifier("effect.vegetable_noodles_food_effect"), 1.0F, AttributeModifier.Operation.ADD_VALUE)
		;
	}
}
