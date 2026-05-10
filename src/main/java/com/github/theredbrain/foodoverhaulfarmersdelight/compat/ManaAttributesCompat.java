package com.github.theredbrain.foodoverhaulfarmersdelight.compat;

import com.github.theredbrain.foodoverhaulfarmersdelight.FoodOverhaulFarmersDelight;
import com.github.theredbrain.foodoverhaulfarmersdelight.registry.FoodOverhaulFarmersDelightStatusEffects;
import com.github.theredbrain.manaattributes.ManaAttributes;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;

public class ManaAttributesCompat {
	public static void addAttributes() {
		FoodOverhaulFarmersDelightStatusEffects.MUSHROOM_RICE_FOOD_EFFECT_INSTANCE
				.addAttributeModifier(ManaAttributes.MAX_MANA, FoodOverhaulFarmersDelight.identifier("effect.mushroom_rice_food_effect"), 10.0F, AttributeModifier.Operation.ADD_VALUE)
				.addAttributeModifier(ManaAttributes.MANA_REGENERATION, FoodOverhaulFarmersDelight.identifier("effect.mushroom_rice_food_effect"), 1.0F, AttributeModifier.Operation.ADD_VALUE)
		;
		FoodOverhaulFarmersDelightStatusEffects.NETHER_SALAD_FOOD_EFFECT_INSTANCE
				.addAttributeModifier(ManaAttributes.MAX_MANA, FoodOverhaulFarmersDelight.identifier("effect.nether_salad_food_effect"), 20.0F, AttributeModifier.Operation.ADD_VALUE)
		;
		FoodOverhaulFarmersDelightStatusEffects.STUFFED_PUMPKIN_FOOD_EFFECT_INSTANCE
				.addAttributeModifier(ManaAttributes.MANA_REGENERATION, FoodOverhaulFarmersDelight.identifier("effect.stuffed_pumpkin_food_effect"), 1.0F, AttributeModifier.Operation.ADD_VALUE)
		;
		FoodOverhaulFarmersDelightStatusEffects.VEGETABLE_NOODLES_FOOD_EFFECT_INSTANCE
				.addAttributeModifier(ManaAttributes.MANA_REGENERATION, FoodOverhaulFarmersDelight.identifier("effect.vegetable_noodles_food_effect"), 1.0F, AttributeModifier.Operation.ADD_VALUE)
		;
	}
}
