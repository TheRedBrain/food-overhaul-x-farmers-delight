package com.github.theredbrain.foodoverhaulxfarmersdelight.compat;

import com.github.theredbrain.foodoverhaulxfarmersdelight.FoodOverhaulXFarmersDelight;
import com.github.theredbrain.foodoverhaulxfarmersdelight.registry.FoodOverhaulXFarmersDelightStatusEffects;
import com.github.theredbrain.healthregenerationoverhaul.HealthRegenerationOverhaul;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;

public class HealthRegenerationOverhaulCompat {
	public static void addAttributes() {
		FoodOverhaulXFarmersDelightStatusEffects.BACON_AND_EGGS_FOOD_EFFECT_INSTANCE
				.addAttributeModifier(HealthRegenerationOverhaul.HEALTH_REGENERATION, FoodOverhaulXFarmersDelight.identifier("effect.bacon_and_eggs_food_effect"), 2.0F, AttributeModifier.Operation.ADD_VALUE)
		;
		FoodOverhaulXFarmersDelightStatusEffects.BACON_SANDWICH_FOOD_EFFECT_INSTANCE
				.addAttributeModifier(HealthRegenerationOverhaul.HEALTH_REGENERATION, FoodOverhaulXFarmersDelight.identifier("effect.bacon_sandwich_food_effect"), 1.0F, AttributeModifier.Operation.ADD_VALUE)
		;
		FoodOverhaulXFarmersDelightStatusEffects.BAKED_COD_STEW_FOOD_EFFECT_INSTANCE
				.addAttributeModifier(HealthRegenerationOverhaul.HEALTH_REGENERATION, FoodOverhaulXFarmersDelight.identifier("effect.baked_cod_stew_food_effect"), 2.0F, AttributeModifier.Operation.ADD_VALUE)
		;
		FoodOverhaulXFarmersDelightStatusEffects.CHICKEN_SANDWICH_FOOD_EFFECT_INSTANCE
				.addAttributeModifier(HealthRegenerationOverhaul.HEALTH_REGENERATION, FoodOverhaulXFarmersDelight.identifier("effect.chicken_sandwich_food_effect"), 1.0F, AttributeModifier.Operation.ADD_VALUE)
		;
		FoodOverhaulXFarmersDelightStatusEffects.CHOCOLATE_PIE_FOOD_EFFECT_INSTANCE
				.addAttributeModifier(HealthRegenerationOverhaul.HEALTH_REGENERATION, FoodOverhaulXFarmersDelight.identifier("effect.chocolate_pie_food_effect"), 4.0F, AttributeModifier.Operation.ADD_VALUE)
		;
		FoodOverhaulXFarmersDelightStatusEffects.COD_ROLL_FOOD_EFFECT_INSTANCE
				.addAttributeModifier(HealthRegenerationOverhaul.HEALTH_REGENERATION, FoodOverhaulXFarmersDelight.identifier("effect.cod_roll_food_effect"), 2.0F, AttributeModifier.Operation.ADD_VALUE)
		;
		FoodOverhaulXFarmersDelightStatusEffects.DUMPLINGS_FOOD_EFFECT_INSTANCE
				.addAttributeModifier(HealthRegenerationOverhaul.HEALTH_REGENERATION, FoodOverhaulXFarmersDelight.identifier("effect.dumplings_food_effect"), 1.0F, AttributeModifier.Operation.ADD_VALUE)
		;
		FoodOverhaulXFarmersDelightStatusEffects.EGG_SANDWICH_FOOD_EFFECT_INSTANCE
				.addAttributeModifier(HealthRegenerationOverhaul.HEALTH_REGENERATION, FoodOverhaulXFarmersDelight.identifier("effect.egg_sandwich_food_effect"), 3.0F, AttributeModifier.Operation.ADD_VALUE)
		;
		FoodOverhaulXFarmersDelightStatusEffects.FISH_STEW_FOOD_EFFECT_INSTANCE
				.addAttributeModifier(HealthRegenerationOverhaul.HEALTH_REGENERATION, FoodOverhaulXFarmersDelight.identifier("effect.fish_stew_food_effect"), 1.0F, AttributeModifier.Operation.ADD_VALUE)
		;
		FoodOverhaulXFarmersDelightStatusEffects.FRIED_EGG_FOOD_EFFECT_INSTANCE
				.addAttributeModifier(HealthRegenerationOverhaul.HEALTH_REGENERATION, FoodOverhaulXFarmersDelight.identifier("effect.fried_egg_food_effect"), 1.0F, AttributeModifier.Operation.ADD_VALUE)
		;
		FoodOverhaulXFarmersDelightStatusEffects.FRIED_RICE_FOOD_EFFECT_INSTANCE
				.addAttributeModifier(HealthRegenerationOverhaul.HEALTH_REGENERATION, FoodOverhaulXFarmersDelight.identifier("effect.fried_rice_food_effect"), 1.0F, AttributeModifier.Operation.ADD_VALUE)
		;
		FoodOverhaulXFarmersDelightStatusEffects.GLOW_BERRY_CUSTARD_FOOD_EFFECT_INSTANCE
				.addAttributeModifier(HealthRegenerationOverhaul.HEALTH_REGENERATION, FoodOverhaulXFarmersDelight.identifier("effect.glow_berry_custard_food_effect"), 2.0F, AttributeModifier.Operation.ADD_VALUE)
		;
		FoodOverhaulXFarmersDelightStatusEffects.GRILLED_SALMON_FOOD_EFFECT_INSTANCE
				.addAttributeModifier(HealthRegenerationOverhaul.HEALTH_REGENERATION, FoodOverhaulXFarmersDelight.identifier("effect.grilled_salmon_food_effect"), 1.0F, AttributeModifier.Operation.ADD_VALUE)
		;
		FoodOverhaulXFarmersDelightStatusEffects.HAMBURGER_FOOD_EFFECT_INSTANCE
				.addAttributeModifier(HealthRegenerationOverhaul.HEALTH_REGENERATION, FoodOverhaulXFarmersDelight.identifier("effect.hamburger_food_effect"), 1.0F, AttributeModifier.Operation.ADD_VALUE)
		;
		FoodOverhaulXFarmersDelightStatusEffects.HOT_COCOA_FOOD_EFFECT_INSTANCE
				.addAttributeModifier(HealthRegenerationOverhaul.HEALTH_REGENERATION, FoodOverhaulXFarmersDelight.identifier("effect.hot_cocoa_food_effect"), 1.0F, AttributeModifier.Operation.ADD_VALUE)
		;
		FoodOverhaulXFarmersDelightStatusEffects.MUTTON_WRAP_FOOD_EFFECT_INSTANCE
				.addAttributeModifier(HealthRegenerationOverhaul.HEALTH_REGENERATION, FoodOverhaulXFarmersDelight.identifier("effect.mutton_wrap_food_effect"), 1.0F, AttributeModifier.Operation.ADD_VALUE)
		;
//		FoodOverhaulXFarmersDelightStatusEffects.NETHER_SALAD_FOOD_EFFECT_INSTANCE // TODO Minecrawl
//				.addAttributeModifier(HealthRegenerationOverhaul.HEALTH_TICK_THRESHOLD, FoodOverhaulXFarmersDelight.identifier("effect.nether_salad_food_effect"), 0.5F, AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL)
//		;
		FoodOverhaulXFarmersDelightStatusEffects.NOODLE_SOUP_FOOD_EFFECT_INSTANCE
				.addAttributeModifier(HealthRegenerationOverhaul.HEALTH_REGENERATION, FoodOverhaulXFarmersDelight.identifier("effect.noodle_soup_food_effect"), 2.0F, AttributeModifier.Operation.ADD_VALUE)
		;
		FoodOverhaulXFarmersDelightStatusEffects.ONION_SOUP_FOOD_EFFECT_INSTANCE
				.addAttributeModifier(HealthRegenerationOverhaul.HEALTH_REGENERATION, FoodOverhaulXFarmersDelight.identifier("effect.onion_soup_food_effect"), 2.0F, AttributeModifier.Operation.ADD_VALUE)
		;
		FoodOverhaulXFarmersDelightStatusEffects.PASTA_WITH_MEATBALLS_FOOD_EFFECT_INSTANCE
				.addAttributeModifier(HealthRegenerationOverhaul.HEALTH_REGENERATION, FoodOverhaulXFarmersDelight.identifier("effect.pasta_with_meatballs_food_effect"), 1.0F, AttributeModifier.Operation.ADD_VALUE)
		;
		FoodOverhaulXFarmersDelightStatusEffects.PASTA_WITH_MUTTON_CHOP_FOOD_EFFECT_INSTANCE
				.addAttributeModifier(HealthRegenerationOverhaul.HEALTH_REGENERATION, FoodOverhaulXFarmersDelight.identifier("effect.pasta_with_mutton_chop_food_effect"), 1.0F, AttributeModifier.Operation.ADD_VALUE)
		;
		FoodOverhaulXFarmersDelightStatusEffects.PUMPKIN_SOUP_FOOD_EFFECT_INSTANCE
				.addAttributeModifier(HealthRegenerationOverhaul.HEALTH_REGENERATION, FoodOverhaulXFarmersDelight.identifier("effect.pumpkin_soup_food_effect"), 1.0F, AttributeModifier.Operation.ADD_VALUE)
		;
		FoodOverhaulXFarmersDelightStatusEffects.ROAST_CHICKEN_FOOD_EFFECT_INSTANCE
				.addAttributeModifier(HealthRegenerationOverhaul.HEALTH_REGENERATION, FoodOverhaulXFarmersDelight.identifier("effect.roast_chicken_food_effect"), 2.0F, AttributeModifier.Operation.ADD_VALUE)
		;
		FoodOverhaulXFarmersDelightStatusEffects.SALMON_ROLL_FOOD_EFFECT_INSTANCE
				.addAttributeModifier(HealthRegenerationOverhaul.HEALTH_REGENERATION, FoodOverhaulXFarmersDelight.identifier("effect.salmon_roll_food_effect"), 2.0F, AttributeModifier.Operation.ADD_VALUE)
		;
		FoodOverhaulXFarmersDelightStatusEffects.SHEPHERDS_PIE_FOOD_EFFECT_INSTANCE
				.addAttributeModifier(HealthRegenerationOverhaul.HEALTH_REGENERATION, FoodOverhaulXFarmersDelight.identifier("effect.shepherds_pie_food_effect"), 1.0F, AttributeModifier.Operation.ADD_VALUE)
		;
		FoodOverhaulXFarmersDelightStatusEffects.SQUID_INK_PASTA_FOOD_EFFECT_INSTANCE
				.addAttributeModifier(HealthRegenerationOverhaul.HEALTH_REGENERATION, FoodOverhaulXFarmersDelight.identifier("effect.squid_ink_pasta_food_effect"), 1.0F, AttributeModifier.Operation.ADD_VALUE)
		;
		FoodOverhaulXFarmersDelightStatusEffects.STUFFED_POTATO_FOOD_EFFECT_INSTANCE
				.addAttributeModifier(HealthRegenerationOverhaul.HEALTH_REGENERATION, FoodOverhaulXFarmersDelight.identifier("effect.stuffed_potato_food_effect"), 1.0F, AttributeModifier.Operation.ADD_VALUE)
		;
		FoodOverhaulXFarmersDelightStatusEffects.SWEET_BERRY_CHEESECAKE_FOOD_EFFECT_INSTANCE
				.addAttributeModifier(HealthRegenerationOverhaul.HEALTH_REGENERATION, FoodOverhaulXFarmersDelight.identifier("effect.sweet_berry_cheesecake_food_effect"), 3.0F, AttributeModifier.Operation.ADD_VALUE)
		;
		FoodOverhaulXFarmersDelightStatusEffects.VEGETABLE_NOODLES_FOOD_EFFECT_INSTANCE
				.addAttributeModifier(HealthRegenerationOverhaul.HEALTH_REGENERATION, FoodOverhaulXFarmersDelight.identifier("effect.vegetable_noodles_food_effect"), 1.0F, AttributeModifier.Operation.ADD_VALUE)
		;
	}
}
