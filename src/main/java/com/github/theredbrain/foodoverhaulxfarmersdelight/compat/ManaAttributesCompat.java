package com.github.theredbrain.foodoverhaulxfarmersdelight.compat;

import com.github.theredbrain.foodoverhaulxfarmersdelight.FoodOverhaulXFarmersDelight;
import com.github.theredbrain.foodoverhaulxfarmersdelight.registry.FoodOverhaulXFarmersDelightStatusEffects;
import com.github.theredbrain.manaattributes.ManaAttributes;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;

public class ManaAttributesCompat {
	public static void addAttributes() {
		FoodOverhaulXFarmersDelightStatusEffects.MUSHROOM_RICE_FOOD_EFFECT_INSTANCE
				.addAttributeModifier(ManaAttributes.MAX_MANA, FoodOverhaulXFarmersDelight.identifier("effect.mushroom_rice_food_effect"), 10.0F, AttributeModifier.Operation.ADD_VALUE)
				.addAttributeModifier(ManaAttributes.MANA_REGENERATION, FoodOverhaulXFarmersDelight.identifier("effect.mushroom_rice_food_effect"), 1.0F, AttributeModifier.Operation.ADD_VALUE)
		;
		FoodOverhaulXFarmersDelightStatusEffects.NETHER_SALAD_FOOD_EFFECT_INSTANCE
				.addAttributeModifier(ManaAttributes.MAX_MANA, FoodOverhaulXFarmersDelight.identifier("effect.nether_salad_food_effect"), 20.0F, AttributeModifier.Operation.ADD_VALUE)
		;
		FoodOverhaulXFarmersDelightStatusEffects.STUFFED_PUMPKIN_FOOD_EFFECT_INSTANCE
				.addAttributeModifier(ManaAttributes.MANA_REGENERATION, FoodOverhaulXFarmersDelight.identifier("effect.stuffed_pumpkin_food_effect"), 1.0F, AttributeModifier.Operation.ADD_VALUE)
		;
		FoodOverhaulXFarmersDelightStatusEffects.VEGETABLE_NOODLES_FOOD_EFFECT_INSTANCE
				.addAttributeModifier(ManaAttributes.MANA_REGENERATION, FoodOverhaulXFarmersDelight.identifier("effect.vegetable_noodles_food_effect"), 1.0F, AttributeModifier.Operation.ADD_VALUE)
		;
	}
}
