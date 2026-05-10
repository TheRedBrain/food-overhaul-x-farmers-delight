package com.github.theredbrain.foodoverhaulfarmersdelight.compat;

import com.github.theredbrain.foodoverhaulfarmersdelight.FoodOverhaulFarmersDelight;
import com.github.theredbrain.foodoverhaulfarmersdelight.registry.FoodOverhaulFarmersDelightStatusEffects;
import com.github.theredbrain.overhauleddamage.OverhauledDamage;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;

public class OverhauledDamageCompat {
	public static void addAttributes() {
		FoodOverhaulFarmersDelightStatusEffects.GLEAMING_SALAD_FOOD_EFFECT_INSTANCE
				.addAttributeModifier(OverhauledDamage.MAX_POISON_BUILD_UP, FoodOverhaulFarmersDelight.identifier("effect.gleaming_salad_food_effect"), 5.0F, AttributeModifier.Operation.ADD_VALUE)
				.addAttributeModifier(OverhauledDamage.POISON_BUILD_UP_REDUCTION, FoodOverhaulFarmersDelight.identifier("effect.gleaming_salad_food_effect"), 1.0F, AttributeModifier.Operation.ADD_VALUE)
		;
		FoodOverhaulFarmersDelightStatusEffects.HAM_FOOD_EFFECT_INSTANCE
				.addAttributeModifier(OverhauledDamage.POISON_BUILD_UP_REDUCTION, FoodOverhaulFarmersDelight.identifier("effect.ham_food_effect"), -2.0F, AttributeModifier.Operation.ADD_VALUE)
		;
		FoodOverhaulFarmersDelightStatusEffects.HONEY_COOKIE_FOOD_EFFECT_INSTANCE
				.addAttributeModifier(OverhauledDamage.MAX_POISON_BUILD_UP, FoodOverhaulFarmersDelight.identifier("effect.honey_cookie_food_effect"), 5.0F, AttributeModifier.Operation.ADD_VALUE)
				.addAttributeModifier(OverhauledDamage.POISON_BUILD_UP_REDUCTION, FoodOverhaulFarmersDelight.identifier("effect.honey_cookie_food_effect"), 1.0F, AttributeModifier.Operation.ADD_VALUE)
		;
		FoodOverhaulFarmersDelightStatusEffects.HONEY_GLAZED_HAM_FOOD_EFFECT_INSTANCE
				.addAttributeModifier(OverhauledDamage.MAX_POISON_BUILD_UP, FoodOverhaulFarmersDelight.identifier("effect.honey_glazed_ham_food_effect"), 5.0F, AttributeModifier.Operation.ADD_VALUE)
				.addAttributeModifier(OverhauledDamage.POISON_BUILD_UP_REDUCTION, FoodOverhaulFarmersDelight.identifier("effect.honey_glazed_ham_food_effect"), 1.0F, AttributeModifier.Operation.ADD_VALUE)
		;
		FoodOverhaulFarmersDelightStatusEffects.MELON_POPSICLE_FOOD_EFFECT_INSTANCE
				.addAttributeModifier(OverhauledDamage.MAX_BURN_BUILD_UP, FoodOverhaulFarmersDelight.identifier("effect.melon_popsicle_food_effect"), 10.0F, AttributeModifier.Operation.ADD_VALUE)
		;
		FoodOverhaulFarmersDelightStatusEffects.PIE_CRUST_FOOD_EFFECT_INSTANCE
				.addAttributeModifier(OverhauledDamage.POISON_BUILD_UP_REDUCTION, FoodOverhaulFarmersDelight.identifier("effect.pie_crust_food_effect"), -2.0F, AttributeModifier.Operation.ADD_VALUE)
		;
		FoodOverhaulFarmersDelightStatusEffects.RAW_PASTA_FOOD_EFFECT_INSTANCE
				.addAttributeModifier(OverhauledDamage.POISON_BUILD_UP_REDUCTION, FoodOverhaulFarmersDelight.identifier("effect.raw_pasta_food_effect"), -2.0F, AttributeModifier.Operation.ADD_VALUE)
		;
		FoodOverhaulFarmersDelightStatusEffects.WHEAT_DOUGH_FOOD_EFFECT_INSTANCE
				.addAttributeModifier(OverhauledDamage.POISON_BUILD_UP_REDUCTION, FoodOverhaulFarmersDelight.identifier("effect.wheat_dough_food_effect"), -2.0F, AttributeModifier.Operation.ADD_VALUE)
		;
	}
}
