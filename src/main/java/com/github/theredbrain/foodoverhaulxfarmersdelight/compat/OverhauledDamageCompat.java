package com.github.theredbrain.foodoverhaulxfarmersdelight.compat;

import com.github.theredbrain.foodoverhaulxfarmersdelight.FoodOverhaulXFarmersDelight;
import com.github.theredbrain.foodoverhaulxfarmersdelight.registry.FoodOverhaulXFarmersDelightStatusEffects;
import com.github.theredbrain.manaattributes.ManaAttributes;
import com.github.theredbrain.overhauleddamage.OverhauledDamage;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;

public class OverhauledDamageCompat {
	public static void addAttributes() {
		FoodOverhaulXFarmersDelightStatusEffects.GLEAMING_SALAD_FOOD_EFFECT_INSTANCE
				.addAttributeModifier(OverhauledDamage.MAX_POISON_BUILD_UP, FoodOverhaulXFarmersDelight.identifier("effect.gleaming_salad_food_effect"), 5.0F, AttributeModifier.Operation.ADD_VALUE)
				.addAttributeModifier(OverhauledDamage.POISON_BUILD_UP_REDUCTION, FoodOverhaulXFarmersDelight.identifier("effect.gleaming_salad_food_effect"), 1.0F, AttributeModifier.Operation.ADD_VALUE)
		;
		FoodOverhaulXFarmersDelightStatusEffects.HAM_FOOD_EFFECT_INSTANCE
				.addAttributeModifier(OverhauledDamage.POISON_BUILD_UP_REDUCTION, FoodOverhaulXFarmersDelight.identifier("effect.ham_food_effect"), -2.0F, AttributeModifier.Operation.ADD_VALUE)
		;
		FoodOverhaulXFarmersDelightStatusEffects.HONEY_COOKIE_FOOD_EFFECT_INSTANCE
				.addAttributeModifier(OverhauledDamage.MAX_POISON_BUILD_UP, FoodOverhaulXFarmersDelight.identifier("effect.honey_cookie_food_effect"), 5.0F, AttributeModifier.Operation.ADD_VALUE)
				.addAttributeModifier(OverhauledDamage.POISON_BUILD_UP_REDUCTION, FoodOverhaulXFarmersDelight.identifier("effect.honey_cookie_food_effect"), 1.0F, AttributeModifier.Operation.ADD_VALUE)
		;
		FoodOverhaulXFarmersDelightStatusEffects.HONEY_GLAZED_HAM_FOOD_EFFECT_INSTANCE
				.addAttributeModifier(OverhauledDamage.MAX_POISON_BUILD_UP, FoodOverhaulXFarmersDelight.identifier("effect.honey_glazed_ham_food_effect"), 5.0F, AttributeModifier.Operation.ADD_VALUE)
				.addAttributeModifier(OverhauledDamage.POISON_BUILD_UP_REDUCTION, FoodOverhaulXFarmersDelight.identifier("effect.honey_glazed_ham_food_effect"), 1.0F, AttributeModifier.Operation.ADD_VALUE)
		;
		FoodOverhaulXFarmersDelightStatusEffects.MELON_POPSICLE_FOOD_EFFECT_INSTANCE
				.addAttributeModifier(OverhauledDamage.MAX_BURN_BUILD_UP, FoodOverhaulXFarmersDelight.identifier("effect.melon_popsicle_food_effect"), 10.0F, AttributeModifier.Operation.ADD_VALUE)
		;
		FoodOverhaulXFarmersDelightStatusEffects.PIE_CRUST_FOOD_EFFECT_INSTANCE
				.addAttributeModifier(OverhauledDamage.POISON_BUILD_UP_REDUCTION, FoodOverhaulXFarmersDelight.identifier("effect.pie_crust_food_effect"), -2.0F, AttributeModifier.Operation.ADD_VALUE)
		;
		FoodOverhaulXFarmersDelightStatusEffects.RAW_PASTA_FOOD_EFFECT_INSTANCE
				.addAttributeModifier(OverhauledDamage.POISON_BUILD_UP_REDUCTION, FoodOverhaulXFarmersDelight.identifier("effect.raw_pasta_food_effect"), -2.0F, AttributeModifier.Operation.ADD_VALUE)
		;
		FoodOverhaulXFarmersDelightStatusEffects.WHEAT_DOUGH_FOOD_EFFECT_INSTANCE
				.addAttributeModifier(OverhauledDamage.POISON_BUILD_UP_REDUCTION, FoodOverhaulXFarmersDelight.identifier("effect.wheat_dough_food_effect"), -2.0F, AttributeModifier.Operation.ADD_VALUE)
		;
	}
}
