package com.github.theredbrain.foodoverhaulxfarmersdelight.registry;

import com.github.theredbrain.foodoverhaulvanillafoods.FoodOverhaulVanillaFoods;
import com.github.theredbrain.foodoverhaulxfarmersdelight.FoodOverhaulXFarmersDelight;
import net.fabricmc.fabric.api.item.v1.DefaultItemComponentEvents;
import net.minecraft.core.component.DataComponents;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemUseAnimation;
import net.minecraft.world.item.component.Consumable;
import net.minecraft.world.item.component.UseCooldown;
import net.minecraft.world.item.consume_effects.ApplyStatusEffectsConsumeEffect;
import vectorwing.farmersdelight.common.registry.ModItems;

import java.util.List;

public class ModifyDataComponentHelper {

	public static void init() {

		boolean applyAdditionalFoodEffects = false;
		DefaultItemComponentEvents.MODIFY.register(context -> {

			context.modify(ModItems.APPLE_CIDER.get(), builder -> {
				builder.set(DataComponents.FOOD, null);
				builder.set(DataComponents.USE_COOLDOWN, new UseCooldown(0.5F));
				builder.set(DataComponents.CONSUMABLE, Consumable.builder()
						.consumeSeconds(1.6F)
						.animation(ItemUseAnimation.DRINK)
						.sound(SoundEvents.GENERIC_DRINK)
						.hasConsumeParticles(true)
						.onConsume(
								applyAdditionalFoodEffects ? new ApplyStatusEffectsConsumeEffect(List.of(
										new MobEffectInstance(
												FoodOverhaulXFarmersDelight.APPLE_CIDER_FOOD_EFFECT,
												30000,
												0,
												false,
												false,
												true
										),
										new MobEffectInstance(
												MobEffects.ABSORPTION,
												30000,
												0,
												false,
												false,
												true
										))) :
										new ApplyStatusEffectsConsumeEffect(List.of(
										new MobEffectInstance(
												FoodOverhaulXFarmersDelight.APPLE_CIDER_FOOD_EFFECT,
												30000,
												0,
												false,
												false,
												true
										)))

						).build());
			});
			context.modify(ModItems.APPLE_PIE_SLICE.get(), builder -> {
				builder.set(DataComponents.FOOD, null);
				builder.set(DataComponents.USE_COOLDOWN, new UseCooldown(0.5F));
				builder.set(DataComponents.CONSUMABLE, Consumable.builder()
						.consumeSeconds(1.6F)
						.animation(ItemUseAnimation.EAT)
						.sound(SoundEvents.GENERIC_EAT)
						.hasConsumeParticles(true)
						.onConsume(
								applyAdditionalFoodEffects ? new ApplyStatusEffectsConsumeEffect(List.of(
										new MobEffectInstance(
												FoodOverhaulXFarmersDelight.APPLE_PIE_FOOD_EFFECT,
												30000,
												0,
												false,
												false,
												true
										),
										new MobEffectInstance(
												MobEffects.SPEED,
												30000,
												0,
												false,
												false,
												true
										))) :
										new ApplyStatusEffectsConsumeEffect(List.of(
												new MobEffectInstance(
														FoodOverhaulXFarmersDelight.APPLE_PIE_FOOD_EFFECT,
														30000,
														0,
														false,
														false,
														true
												)))

						).build());
			});
			applyDefaultOverhauledFoodComponents(context, new MobEffectInstance(
					FoodOverhaulVanillaFoods.PORKCHOP_FOOD_EFFECT,
					24000,
					0,
					false,
					false,
					true
			), ModItems.BACON.get());
			applyDefaultOverhauledFoodComponents(context, new MobEffectInstance(
					FoodOverhaulXFarmersDelight.BACON_AND_EGGS_FOOD_EFFECT,
					6000,
					0,
					false,
					false,
					true
			), ModItems.BACON_AND_EGGS.get());
			applyDefaultOverhauledFoodComponents(context, new MobEffectInstance(
					FoodOverhaulXFarmersDelight.BACON_SANDWICH_FOOD_EFFECT,
					12000,
					0,
					false,
					false,
					true
			), ModItems.BACON_SANDWICH.get());
			applyDefaultOverhauledFoodComponents(context, new MobEffectInstance(
					FoodOverhaulXFarmersDelight.BAKED_COD_STEW_FOOD_EFFECT,
					12000,
					0,
					false,
					false,
					true
			), ModItems.BAKED_COD_STEW.get());
			applyDefaultOverhauledFoodComponents(context, new MobEffectInstance(
					FoodOverhaulXFarmersDelight.BARBECUE_STICK_FOOD_EFFECT,
					30000,
					0,
					false,
					false,
					true
			), ModItems.BARBECUE_STICK.get());
			applyDefaultOverhauledFoodComponents(context, new MobEffectInstance(
					FoodOverhaulVanillaFoods.COOKED_BEEF_FOOD_EFFECT,
					24000,
					0,
					false,
					false,
					true
			), ModItems.BEEF_PATTY.get());
			applyDefaultOverhauledFoodComponents(context, new MobEffectInstance(
					FoodOverhaulXFarmersDelight.BEEF_STEW_FOOD_EFFECT,
					30000,
					0,
					false,
					false,
					true
			), ModItems.BEEF_STEW.get());
			applyDrinkOverhauledFoodComponents(context, new MobEffectInstance(
					FoodOverhaulXFarmersDelight.BONE_BROTH_FOOD_EFFECT,
					30000,
					0,
					false,
					false,
					true
			), ModItems.BONE_BROTH.get());
			applyDefaultOverhauledFoodComponents(context, new MobEffectInstance(
					FoodOverhaulXFarmersDelight.CABBAGE_FOOD_EFFECT,
					12000,
					0,
					false,
					false,
					true
			), ModItems.CABBAGE.get());
			applyDefaultOverhauledFoodComponents(context, new MobEffectInstance(
					FoodOverhaulXFarmersDelight.CABBAGE_FOOD_EFFECT,
					18000,
					0,
					false,
					false,
					true
			), ModItems.CABBAGE_LEAF.get());
			applyDefaultOverhauledFoodComponents(context, new MobEffectInstance(
					FoodOverhaulXFarmersDelight.CABBAGE_ROLLS_FOOD_EFFECT,
					12000,
					0,
					false,
					false,
					true
			), ModItems.CABBAGE_ROLLS.get());
			applyDefaultOverhauledFoodComponents(context, new MobEffectInstance(
					FoodOverhaulVanillaFoods.CAKE_FOOD_EFFECT,
					12000,
					0,
					false,
					false,
					true
			), ModItems.CAKE_SLICE.get());
			applyDefaultOverhauledFoodComponents(context, new MobEffectInstance(
					FoodOverhaulVanillaFoods.CHICKEN_FOOD_EFFECT,
					24000,
					0,
					false,
					false,
					true
			), ModItems.CHICKEN_CUTS.get());
			applyDefaultOverhauledFoodComponents(context, new MobEffectInstance(
					FoodOverhaulXFarmersDelight.CHICKEN_SOUP_FOOD_EFFECT,
					12000,
					0,
					false,
					false,
					true
			), ModItems.CHICKEN_SOUP.get());
			applyDefaultOverhauledFoodComponents(context, new MobEffectInstance(
					FoodOverhaulXFarmersDelight.CHOCOLATE_PIE_FOOD_EFFECT,
					30000,
					0,
					false,
					false,
					true
			), ModItems.CHOCOLATE_PIE_SLICE.get());
			applyDefaultOverhauledFoodComponents(context, new MobEffectInstance(
					FoodOverhaulXFarmersDelight.COD_ROLL_FOOD_EFFECT,
					30000,
					0,
					false,
					false,
					true
			), ModItems.COD_ROLL.get());
			applyDefaultOverhauledFoodComponents(context, new MobEffectInstance(
					FoodOverhaulVanillaFoods.COD_FOOD_EFFECT,
					24000,
					0,
					false,
					false,
					true
			), ModItems.COD_SLICE.get());
			applyDefaultOverhauledFoodComponents(context, new MobEffectInstance(
					FoodOverhaulVanillaFoods.COOKED_PORKCHOP_FOOD_EFFECT,
					24000,
					0,
					false,
					false,
					true
			), ModItems.COOKED_BACON.get());
			applyDefaultOverhauledFoodComponents(context, new MobEffectInstance(
					FoodOverhaulVanillaFoods.COOKED_CHICKEN_FOOD_EFFECT,
					24000,
					0,
					false,
					false,
					true
			), ModItems.COOKED_CHICKEN_CUTS.get());
			applyDefaultOverhauledFoodComponents(context, new MobEffectInstance(
					FoodOverhaulVanillaFoods.COOKED_COD_FOOD_EFFECT,
					24000,
					0,
					false,
					false,
					true
			), ModItems.COOKED_COD_SLICE.get());
			applyDefaultOverhauledFoodComponents(context, new MobEffectInstance(
					FoodOverhaulVanillaFoods.COOKED_MUTTON_FOOD_EFFECT,
					24000,
					0,
					false,
					false,
					true
			), ModItems.COOKED_MUTTON_CHOPS.get());
			applyDefaultOverhauledFoodComponents(context, new MobEffectInstance(
					FoodOverhaulXFarmersDelight.COOKED_RICE_FOOD_EFFECT,
					30000,
					0,
					false,
					false,
					true
			), ModItems.COOKED_RICE.get());
			applyDefaultOverhauledFoodComponents(context, new MobEffectInstance(
					FoodOverhaulVanillaFoods.COOKED_SALMON_FOOD_EFFECT,
					24000,
					0,
					false,
					false,
					true
			), ModItems.COOKED_SALMON_SLICE.get());
			applyDefaultOverhauledFoodComponents(context, new MobEffectInstance(
					FoodOverhaulXFarmersDelight.DUMPLINGS_FOOD_EFFECT,
					30000,
					0,
					false,
					false,
					true
			), ModItems.DUMPLINGS.get());
			applyDefaultOverhauledFoodComponents(context, new MobEffectInstance(
					FoodOverhaulXFarmersDelight.EGG_SANDWICH_FOOD_EFFECT,
					12000,
					0,
					false,
					false,
					true
			), ModItems.EGG_SANDWICH.get());
			applyDefaultOverhauledFoodComponents(context, new MobEffectInstance(
					FoodOverhaulXFarmersDelight.FISH_STEW_FOOD_EFFECT,
					12000,
					0,
					false,
					false,
					true
			), ModItems.FISH_STEW.get());
			applyDefaultOverhauledFoodComponents(context, new MobEffectInstance(
					FoodOverhaulXFarmersDelight.FRIED_EGG_FOOD_EFFECT,
					12000,
					0,
					false,
					false,
					true
			), ModItems.FRIED_EGG.get());
			applyDefaultOverhauledFoodComponents(context, new MobEffectInstance(
					FoodOverhaulXFarmersDelight.FRIED_RICE_FOOD_EFFECT,
					30000,
					0,
					false,
					false,
					true
			), ModItems.FRIED_RICE.get());
			applyDefaultOverhauledFoodComponents(context, new MobEffectInstance(
					FoodOverhaulXFarmersDelight.FRUIT_SALAD_FOOD_EFFECT,
					12000,
					0,
					false,
					false,
					true
			), ModItems.FRUIT_SALAD.get());
			context.modify(ModItems.GLOW_BERRY_CUSTARD.get(), builder -> {
				builder.set(DataComponents.FOOD, null);
				builder.set(DataComponents.USE_COOLDOWN, new UseCooldown(0.5F));
				builder.set(DataComponents.CONSUMABLE, Consumable.builder()
						.consumeSeconds(1.6F)
						.animation(ItemUseAnimation.EAT)
						.sound(SoundEvents.GENERIC_EAT)
						.hasConsumeParticles(true)
						.onConsume(
								applyAdditionalFoodEffects ? new ApplyStatusEffectsConsumeEffect(List.of(
										new MobEffectInstance(
												FoodOverhaulXFarmersDelight.GLOW_BERRY_CUSTARD_FOOD_EFFECT,
												12000,
												0,
												false,
												false,
												true
										),
										new MobEffectInstance(
												MobEffects.GLOWING,
												12000,
												0,
												false,
												false,
												true
										))) :
										new ApplyStatusEffectsConsumeEffect(List.of(
												new MobEffectInstance(
														FoodOverhaulXFarmersDelight.GLOW_BERRY_CUSTARD_FOOD_EFFECT,
														12000,
														0,
														false,
														false,
														true
												)))

						).build());
			});
			applyDefaultOverhauledFoodComponents(context, new MobEffectInstance(
					FoodOverhaulXFarmersDelight.GRILLED_SALMON_FOOD_EFFECT,
					24000,
					0,
					false,
					false,
					true
			), ModItems.GRILLED_SALMON.get());
			applyDefaultOverhauledFoodComponents(context, new MobEffectInstance(
					FoodOverhaulXFarmersDelight.HAM_FOOD_EFFECT,
					18000,
					0,
					false,
					false,
					true
			), ModItems.HAM.get());
			applyDefaultOverhauledFoodComponents(context, new MobEffectInstance(
					FoodOverhaulXFarmersDelight.HAMBURGER_FOOD_EFFECT,
					12000,
					0,
					false,
					false,
					true
			), ModItems.HAMBURGER.get());
			applyDefaultOverhauledFoodComponents(context, new MobEffectInstance(
					FoodOverhaulXFarmersDelight.HONEY_COOKIE_FOOD_EFFECT,
					12000,
					0,
					false,
					false,
					true
			), ModItems.HONEY_COOKIE.get());
			applyDefaultOverhauledFoodComponents(context, new MobEffectInstance(
					FoodOverhaulXFarmersDelight.HONEY_GLAZED_HAM_FOOD_EFFECT,
					30000,
					0,
					false,
					false,
					true
			), ModItems.HONEY_GLAZED_HAM.get());
			applyDefaultOverhauledFoodComponents(context, new MobEffectInstance(
					FoodOverhaulXFarmersDelight.HONEY_GLAZED_HAM_FOOD_EFFECT,
					30000,
					0,
					false,
					false,
					true
			), ModItems.HONEY_GLAZED_HAM.get());
			applyDrinkOverhauledFoodComponents(context, new MobEffectInstance(
					FoodOverhaulXFarmersDelight.HOT_COCOA_FOOD_EFFECT,
					30000,
					0,
					false,
					false,
					true
			), ModItems.HOT_COCOA.get());
			applyDefaultOverhauledFoodComponents(context, new MobEffectInstance(
					FoodOverhaulXFarmersDelight.KELP_ROLL_FOOD_EFFECT,
					30000,
					0,
					false,
					false,
					true
			), ModItems.KELP_ROLL.get());
			applyDefaultOverhauledFoodComponents(context, new MobEffectInstance(
					FoodOverhaulXFarmersDelight.KELP_ROLL_FOOD_EFFECT,
					30000,
					0,
					false,
					false,
					true
			), ModItems.KELP_ROLL_SLICE.get());
			applyDrinkOverhauledFoodComponents(context, new MobEffectInstance(
					FoodOverhaulXFarmersDelight.MELON_JUICE_FOOD_EFFECT,
					18000,
					0,
					false,
					false,
					true
			), ModItems.MELON_JUICE.get());
			applyDefaultOverhauledFoodComponents(context, new MobEffectInstance(
					FoodOverhaulXFarmersDelight.MELON_POPSICLE_FOOD_EFFECT,
					12000,
					0,
					false,
					false,
					true
			), ModItems.MELON_POPSICLE.get());
			applyDefaultOverhauledFoodComponents(context, new MobEffectInstance(
					FoodOverhaulVanillaFoods.BEEF_FOOD_EFFECT,
					12000,
					0,
					false,
					false,
					true
			), ModItems.MINCED_BEEF.get());
			applyDefaultOverhauledFoodComponents(context, new MobEffectInstance(
					FoodOverhaulXFarmersDelight.MIXED_SALAD_FOOD_EFFECT,
					30000,
					0,
					false,
					false,
					true
			), ModItems.MIXED_SALAD.get());
			applyDefaultOverhauledFoodComponents(context, new MobEffectInstance(
					FoodOverhaulXFarmersDelight.MUSHROOM_RICE_FOOD_EFFECT,
					30000,
					0,
					false,
					false,
					true
			), ModItems.MUSHROOM_RICE.get());
			applyDefaultOverhauledFoodComponents(context, new MobEffectInstance(
					FoodOverhaulVanillaFoods.MUTTON_FOOD_EFFECT,
					12000,
					0,
					false,
					false,
					true
			), ModItems.MUTTON_CHOPS.get());
			applyDefaultOverhauledFoodComponents(context, new MobEffectInstance(
					FoodOverhaulXFarmersDelight.MUTTON_WRAP_FOOD_EFFECT,
					12000,
					0,
					false,
					false,
					true
			), ModItems.MUTTON_WRAP.get());
			applyDefaultOverhauledFoodComponents(context, new MobEffectInstance(
					FoodOverhaulXFarmersDelight.NETHER_SALAD_FOOD_EFFECT,
					12000,
					0,
					false,
					false,
					true
			), ModItems.NETHER_SALAD.get());
			applyDefaultOverhauledFoodComponents(context, new MobEffectInstance(
					FoodOverhaulXFarmersDelight.NOODLE_SOUP_FOOD_EFFECT,
					18000,
					0,
					false,
					false,
					true
			), ModItems.NOODLE_SOUP.get());
			applyDefaultOverhauledFoodComponents(context, new MobEffectInstance(
					FoodOverhaulXFarmersDelight.ONION_FOOD_EFFECT,
					12000,
					0,
					false,
					false,
					true
			), ModItems.ONION.get());
			applyDefaultOverhauledFoodComponents(context, new MobEffectInstance(
					FoodOverhaulXFarmersDelight.PASTA_WITH_MEATBALLS_FOOD_EFFECT,
					24000,
					0,
					false,
					false,
					true
			), ModItems.PASTA_WITH_MEATBALLS.get());
			applyDefaultOverhauledFoodComponents(context, new MobEffectInstance(
					FoodOverhaulXFarmersDelight.PASTA_WITH_MUTTON_CHOP_FOOD_EFFECT,
					24000,
					0,
					false,
					false,
					true
			), ModItems.PASTA_WITH_MUTTON_CHOP.get());
			applyDefaultOverhauledFoodComponents(context, new MobEffectInstance(
					FoodOverhaulXFarmersDelight.PUMPKIN_SLICE_FOOD_EFFECT,
					12000,
					0,
					false,
					false,
					true
			), ModItems.PUMPKIN_SLICE.get());
			applyDefaultOverhauledFoodComponents(context, new MobEffectInstance(
					FoodOverhaulXFarmersDelight.PUMPKIN_SOUP_FOOD_EFFECT,
					24000,
					0,
					false,
					false,
					true
			), ModItems.PUMPKIN_SOUP.get());
			applyDefaultOverhauledFoodComponents(context, new MobEffectInstance(
					FoodOverhaulXFarmersDelight.RATATOUILLE_FOOD_EFFECT,
					24000,
					0,
					false,
					false,
					true
			), ModItems.RATATOUILLE.get());
			applyDefaultOverhauledFoodComponents(context, new MobEffectInstance(
					FoodOverhaulXFarmersDelight.RAW_PASTA_FOOD_EFFECT,
					12000,
					0,
					false,
					false,
					true
			), ModItems.RAW_PASTA.get());
			applyDefaultOverhauledFoodComponents(context, new MobEffectInstance(
					FoodOverhaulXFarmersDelight.ROAST_CHICKEN_FOOD_EFFECT,
					30000,
					0,
					false,
					false,
					true
			), ModItems.ROAST_CHICKEN.get());
			applyDefaultOverhauledFoodComponents(context, new MobEffectInstance(
					FoodOverhaulXFarmersDelight.ROASTED_MUTTON_CHOPS_FOOD_EFFECT,
					30000,
					0,
					false,
					false,
					true
			), ModItems.ROASTED_MUTTON_CHOPS.get());
			applyDefaultOverhauledFoodComponents(context, new MobEffectInstance(
					FoodOverhaulXFarmersDelight.SALMON_ROLL_FOOD_EFFECT,
					30000,
					0,
					false,
					false,
					true
			), ModItems.SALMON_ROLL.get());
			applyDefaultOverhauledFoodComponents(context, new MobEffectInstance(
					FoodOverhaulVanillaFoods.SALMON_FOOD_EFFECT,
					12000,
					0,
					false,
					false,
					true
			), ModItems.SALMON_SLICE.get());
			applyDefaultOverhauledFoodComponents(context, new MobEffectInstance(
					FoodOverhaulXFarmersDelight.SHEPHERDS_PIE_FOOD_EFFECT,
					30000,
					0,
					false,
					false,
					true
			), ModItems.SHEPHERDS_PIE.get());
			applyDefaultOverhauledFoodComponents(context, new MobEffectInstance(
					FoodOverhaulXFarmersDelight.SMOKED_HAM_FOOD_EFFECT,
					30000,
					0,
					false,
					false,
					true
			), ModItems.SMOKED_HAM.get());
			applyDefaultOverhauledFoodComponents(context, new MobEffectInstance(
					FoodOverhaulXFarmersDelight.SQUID_INK_PASTA_FOOD_EFFECT,
					24000,
					0,
					false,
					false,
					true
			), ModItems.SQUID_INK_PASTA.get());
			applyDefaultOverhauledFoodComponents(context, new MobEffectInstance(
					FoodOverhaulXFarmersDelight.STEAK_AND_POTATOES_FOOD_EFFECT,
					24000,
					0,
					false,
					false,
					true
			), ModItems.STEAK_AND_POTATOES.get());
			applyDefaultOverhauledFoodComponents(context, new MobEffectInstance(
					FoodOverhaulXFarmersDelight.STUFFED_POTATO_FOOD_EFFECT,
					18000,
					0,
					false,
					false,
					true
			), ModItems.STUFFED_POTATO.get());
			applyDefaultOverhauledFoodComponents(context, new MobEffectInstance(
					FoodOverhaulXFarmersDelight.STUFFED_PUMPKIN_FOOD_EFFECT,
					12000,
					0,
					false,
					false,
					true
			), ModItems.STUFFED_PUMPKIN.get());
			applyDefaultOverhauledFoodComponents(context, new MobEffectInstance(
					FoodOverhaulXFarmersDelight.SWEET_BERRY_CHEESECAKE_FOOD_EFFECT,
					12000,
					0,
					false,
					false,
					true
			), ModItems.SWEET_BERRY_CHEESECAKE_SLICE.get());
			applyDefaultOverhauledFoodComponents(context, new MobEffectInstance(
					FoodOverhaulXFarmersDelight.SWEET_BERRY_COOKIE_FOOD_EFFECT,
					12000,
					0,
					false,
					false,
					true
			), ModItems.SWEET_BERRY_COOKIE.get());
			applyDefaultOverhauledFoodComponents(context, new MobEffectInstance(
					FoodOverhaulXFarmersDelight.TOMATO_FOOD_EFFECT,
					12000,
					0,
					false,
					false,
					true
			), ModItems.TOMATO.get());
			applyDefaultOverhauledFoodComponents(context, new MobEffectInstance(
					FoodOverhaulXFarmersDelight.TOMATO_SAUCE_FOOD_EFFECT,
					18000,
					0,
					false,
					false,
					true
			), ModItems.TOMATO_SAUCE.get());
			applyDefaultOverhauledFoodComponents(context, new MobEffectInstance(
					FoodOverhaulXFarmersDelight.VEGETABLE_NOODLES_FOOD_EFFECT,
					30000,
					0,
					false,
					false,
					true
			), ModItems.VEGETABLE_NOODLES.get());
			applyDefaultOverhauledFoodComponents(context, new MobEffectInstance(
					FoodOverhaulXFarmersDelight.VEGETABLE_SOUP_FOOD_EFFECT,
					30000,
					0,
					false,
					false,
					true
			), ModItems.VEGETABLE_SOUP.get());
		});
	}

	private static void applyDefaultOverhauledFoodComponents(DefaultItemComponentEvents.ModifyContext context, MobEffectInstance mobEffectInstance, Item item) {
		context.modify(item, builder -> {
			builder.set(DataComponents.FOOD, null);
			builder.set(DataComponents.USE_COOLDOWN, new UseCooldown(0.5F));
			builder.set(DataComponents.CONSUMABLE, Consumable.builder()
					.consumeSeconds(1.6F)
					.animation(ItemUseAnimation.EAT)
					.sound(SoundEvents.GENERIC_EAT)
					.hasConsumeParticles(true)
					.onConsume(new ApplyStatusEffectsConsumeEffect(mobEffectInstance)).build());
		});
	}

	private static void applyDrinkOverhauledFoodComponents(DefaultItemComponentEvents.ModifyContext context, MobEffectInstance mobEffectInstance, Item item) {
		context.modify(item, builder -> {
			builder.set(DataComponents.FOOD, null);
			builder.set(DataComponents.USE_COOLDOWN, new UseCooldown(0.5F));
			builder.set(DataComponents.CONSUMABLE, Consumable.builder()
					.consumeSeconds(1.6F)
					.animation(ItemUseAnimation.DRINK)
					.sound(SoundEvents.GENERIC_DRINK)
					.hasConsumeParticles(false)
					.onConsume(new ApplyStatusEffectsConsumeEffect(mobEffectInstance)).build());
		});
	}
}
