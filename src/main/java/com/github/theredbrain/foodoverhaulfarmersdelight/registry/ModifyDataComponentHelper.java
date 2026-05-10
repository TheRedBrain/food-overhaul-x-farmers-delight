package com.github.theredbrain.foodoverhaulfarmersdelight.registry;

import com.github.theredbrain.foodoverhaulvanillafoods.registry.FoodOverhaulVanillaFoodsStatusEffects;
import com.github.theredbrain.foodoverhaulfarmersdelight.config.ServerConfig;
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
import net.minecraft.world.item.consume_effects.RemoveStatusEffectsConsumeEffect;
import vectorwing.farmersdelight.common.registry.ModItems;

import java.util.List;

public class ModifyDataComponentHelper {

	public static void init() {

		ServerConfig serverConfig = FoodOverhaulFarmersDelightConfigs.SERVER_CONFIG;

		DefaultItemComponentEvents.MODIFY.register(context -> {

			applyDrinkOverhauledFoodComponents(context, new MobEffectInstance(
					FoodOverhaulFarmersDelightStatusEffects.APPLE_CIDER_FOOD_EFFECT,
					6000,
					0,
					false,
					false,
					true
			), ModItems.APPLE_CIDER.get());
			applyDefaultOverhauledFoodComponents(context, new MobEffectInstance(
					FoodOverhaulFarmersDelightStatusEffects.APPLE_PIE_FOOD_EFFECT,
					12000,
					0,
					false,
					false,
					true
			), ModItems.APPLE_PIE_SLICE.get());
			applyDefaultOverhauledFoodComponents(context, new MobEffectInstance(
					FoodOverhaulVanillaFoodsStatusEffects.PORKCHOP_FOOD_EFFECT,
					6000,
					0,
					false,
					false,
					true
			), ModItems.BACON.get());
			applyDefaultOverhauledFoodComponents(context, new MobEffectInstance(
					FoodOverhaulFarmersDelightStatusEffects.BACON_AND_EGGS_FOOD_EFFECT,
					12000,
					0,
					false,
					false,
					true
			), ModItems.BACON_AND_EGGS.get());
			applyDefaultOverhauledFoodComponents(context, new MobEffectInstance(
					FoodOverhaulFarmersDelightStatusEffects.BACON_SANDWICH_FOOD_EFFECT,
					24000,
					0,
					false,
					false,
					true
			), ModItems.BACON_SANDWICH.get());
			applyDefaultOverhauledFoodComponents(context, new MobEffectInstance(
					FoodOverhaulFarmersDelightStatusEffects.BAKED_COD_STEW_FOOD_EFFECT,
					48000,
					0,
					false,
					false,
					true
			), ModItems.BAKED_COD_STEW.get());
			applyDefaultOverhauledFoodComponents(context, new MobEffectInstance(
					FoodOverhaulFarmersDelightStatusEffects.BARBECUE_STICK_FOOD_EFFECT,
					24000,
					0,
					false,
					false,
					true
			), ModItems.BARBECUE_STICK.get());
			applyDefaultOverhauledFoodComponents(context, new MobEffectInstance(
					FoodOverhaulVanillaFoodsStatusEffects.COOKED_BEEF_FOOD_EFFECT,
					12000,
					0,
					false,
					false,
					true
			), ModItems.BEEF_PATTY.get());
			applyDefaultOverhauledFoodComponents(context, new MobEffectInstance(
					FoodOverhaulFarmersDelightStatusEffects.BEEF_STEW_FOOD_EFFECT,
					48000,
					0,
					false,
					false,
					true
			), ModItems.BEEF_STEW.get());
			applyDrinkOverhauledFoodComponents(context, new MobEffectInstance(
					FoodOverhaulFarmersDelightStatusEffects.BONE_BROTH_FOOD_EFFECT,
					48000,
					0,
					false,
					false,
					true
			), ModItems.BONE_BROTH.get());
			applyDefaultOverhauledFoodComponents(context, new MobEffectInstance(
					FoodOverhaulFarmersDelightStatusEffects.CABBAGE_FOOD_EFFECT,
					24000,
					0,
					false,
					false,
					true
			), ModItems.CABBAGE.get());
			applyDefaultOverhauledFoodComponents(context, new MobEffectInstance(
					FoodOverhaulFarmersDelightStatusEffects.CABBAGE_FOOD_EFFECT,
					12000,
					0,
					false,
					false,
					true
			), ModItems.CABBAGE_LEAF.get());
			applyDefaultOverhauledFoodComponents(context, new MobEffectInstance(
					FoodOverhaulFarmersDelightStatusEffects.CABBAGE_ROLLS_FOOD_EFFECT,
					24000,
					0,
					false,
					false,
					true
			), ModItems.CABBAGE_ROLLS.get());
			applyDefaultOverhauledFoodComponents(context, new MobEffectInstance(
					FoodOverhaulVanillaFoodsStatusEffects.CAKE_FOOD_EFFECT,
					12000,
					0,
					false,
					false,
					true
			), ModItems.CAKE_SLICE.get());
			applyDefaultOverhauledFoodComponents(context, new MobEffectInstance(
					FoodOverhaulVanillaFoodsStatusEffects.CHICKEN_FOOD_EFFECT,
					6000,
					0,
					false,
					false,
					true
			), ModItems.CHICKEN_CUTS.get());
			applyDefaultOverhauledFoodComponents(context, new MobEffectInstance(
					FoodOverhaulFarmersDelightStatusEffects.CHICKEN_SANDWICH_FOOD_EFFECT,
					24000,
					0,
					false,
					false,
					true
			), ModItems.CHICKEN_SANDWICH.get());
			applyDefaultOverhauledFoodComponents(context, new MobEffectInstance(
					FoodOverhaulFarmersDelightStatusEffects.CHICKEN_SOUP_FOOD_EFFECT,
					48000,
					0,
					false,
					false,
					true
			), ModItems.CHICKEN_SOUP.get());
			applyDefaultOverhauledFoodComponents(context, new MobEffectInstance(
					FoodOverhaulFarmersDelightStatusEffects.CHOCOLATE_PIE_FOOD_EFFECT,
					12000,
					0,
					false,
					false,
					true
			), ModItems.CHOCOLATE_PIE_SLICE.get());
			applyDefaultOverhauledFoodComponents(context, new MobEffectInstance(
					FoodOverhaulFarmersDelightStatusEffects.COD_ROLL_FOOD_EFFECT,
					12000,
					0,
					false,
					false,
					true
			), ModItems.COD_ROLL.get());
			applyDefaultOverhauledFoodComponents(context, new MobEffectInstance(
					FoodOverhaulVanillaFoodsStatusEffects.COD_FOOD_EFFECT,
					6000,
					0,
					false,
					false,
					true
			), ModItems.COD_SLICE.get());
			applyDefaultOverhauledFoodComponents(context, new MobEffectInstance(
					FoodOverhaulVanillaFoodsStatusEffects.COOKED_PORKCHOP_FOOD_EFFECT,
					12000,
					0,
					false,
					false,
					true
			), ModItems.COOKED_BACON.get());
			applyDefaultOverhauledFoodComponents(context, new MobEffectInstance(
					FoodOverhaulVanillaFoodsStatusEffects.COOKED_CHICKEN_FOOD_EFFECT,
					12000,
					0,
					false,
					false,
					true
			), ModItems.COOKED_CHICKEN_CUTS.get());
			applyDefaultOverhauledFoodComponents(context, new MobEffectInstance(
					FoodOverhaulVanillaFoodsStatusEffects.COOKED_COD_FOOD_EFFECT,
					12000,
					0,
					false,
					false,
					true
			), ModItems.COOKED_COD_SLICE.get());
			applyDefaultOverhauledFoodComponents(context, new MobEffectInstance(
					FoodOverhaulVanillaFoodsStatusEffects.COOKED_MUTTON_FOOD_EFFECT,
					12000,
					0,
					false,
					false,
					true
			), ModItems.COOKED_MUTTON_CHOPS.get());
			applyDefaultOverhauledFoodComponents(context, new MobEffectInstance(
					FoodOverhaulFarmersDelightStatusEffects.COOKED_RICE_FOOD_EFFECT,
					24000,
					0,
					false,
					false,
					true
			), ModItems.COOKED_RICE.get());
			applyDefaultOverhauledFoodComponents(context, new MobEffectInstance(
					FoodOverhaulVanillaFoodsStatusEffects.COOKED_SALMON_FOOD_EFFECT,
					12000,
					0,
					false,
					false,
					true
			), ModItems.COOKED_SALMON_SLICE.get());
			applyDefaultOverhauledFoodComponents(context, new MobEffectInstance(
					FoodOverhaulFarmersDelightStatusEffects.DUMPLINGS_FOOD_EFFECT,
					24000,
					0,
					false,
					false,
					true
			), ModItems.DUMPLINGS.get());
			applyDefaultOverhauledFoodComponents(context, new MobEffectInstance(
					FoodOverhaulFarmersDelightStatusEffects.EGG_SANDWICH_FOOD_EFFECT,
					24000,
					0,
					false,
					false,
					true
			), ModItems.EGG_SANDWICH.get());
			applyDefaultOverhauledFoodComponents(context, new MobEffectInstance(
					FoodOverhaulFarmersDelightStatusEffects.FISH_STEW_FOOD_EFFECT,
					48000,
					0,
					false,
					false,
					true
			), ModItems.FISH_STEW.get());
			applyDefaultOverhauledFoodComponents(context, new MobEffectInstance(
					FoodOverhaulFarmersDelightStatusEffects.FRIED_EGG_FOOD_EFFECT,
					12000,
					0,
					false,
					false,
					true
			), ModItems.FRIED_EGG.get());
			applyDefaultOverhauledFoodComponents(context, new MobEffectInstance(
					FoodOverhaulFarmersDelightStatusEffects.FRIED_RICE_FOOD_EFFECT,
					36000,
					0,
					false,
					false,
					true
			), ModItems.FRIED_RICE.get());
			applyDefaultOverhauledFoodComponents(context, new MobEffectInstance(
					FoodOverhaulFarmersDelightStatusEffects.FRUIT_SALAD_FOOD_EFFECT,
					24000,
					0,
					false,
					false,
					true
			), ModItems.FRUIT_SALAD.get());
			context.modify(ModItems.GLEAMING_SALAD.get(), builder -> {
				builder.set(DataComponents.FOOD, null);
				builder.set(DataComponents.USE_COOLDOWN, new UseCooldown(0.5F));
				builder.set(DataComponents.CONSUMABLE, Consumable.builder()
						.consumeSeconds(1.6F)
						.animation(ItemUseAnimation.EAT)
						.sound(SoundEvents.GENERIC_EAT)
						.hasConsumeParticles(true)
						.onConsume(
								new ApplyStatusEffectsConsumeEffect(List.of(
										new MobEffectInstance(
												FoodOverhaulFarmersDelightStatusEffects.GLEAMING_SALAD_FOOD_EFFECT,
												24000,
												0,
												false,
												false,
												true
										),
										new MobEffectInstance(
												MobEffects.GLOWING,
												24000,
												0,
												false,
												false,
												true
										)))

						).build());
			});
			context.modify(ModItems.GLOW_BERRY_CUSTARD.get(), builder -> {
				builder.set(DataComponents.FOOD, null);
				builder.set(DataComponents.USE_COOLDOWN, new UseCooldown(0.5F));
				builder.set(DataComponents.CONSUMABLE, Consumable.builder()
						.consumeSeconds(1.6F)
						.animation(ItemUseAnimation.EAT)
						.sound(SoundEvents.GENERIC_EAT)
						.hasConsumeParticles(true)
						.onConsume(
								new ApplyStatusEffectsConsumeEffect(List.of(
										new MobEffectInstance(
												FoodOverhaulFarmersDelightStatusEffects.GLOW_BERRY_CUSTARD_FOOD_EFFECT,
												6000,
												0,
												false,
												false,
												true
										),
										new MobEffectInstance(
												MobEffects.GLOWING,
												6000,
												0,
												false,
												false,
												true
										)))

						).build());
			});
			applyDefaultOverhauledFoodComponents(context, new MobEffectInstance(
					FoodOverhaulFarmersDelightStatusEffects.GRILLED_SALMON_FOOD_EFFECT,
					18000,
					0,
					false,
					false,
					true
			), ModItems.GRILLED_SALMON.get());
			applyDefaultOverhauledFoodComponents(context, new MobEffectInstance(
					FoodOverhaulFarmersDelightStatusEffects.HAM_FOOD_EFFECT,
					12000,
					0,
					false,
					false,
					true
			), ModItems.HAM.get());
			applyDefaultOverhauledFoodComponents(context, new MobEffectInstance(
					FoodOverhaulFarmersDelightStatusEffects.HAMBURGER_FOOD_EFFECT,
					36000,
					0,
					false,
					false,
					true
			), ModItems.HAMBURGER.get());
			applyDefaultOverhauledFoodComponents(context, new MobEffectInstance(
					FoodOverhaulFarmersDelightStatusEffects.HONEY_COOKIE_FOOD_EFFECT,
					6000,
					0,
					false,
					false,
					true
			), ModItems.HONEY_COOKIE.get());
			applyDefaultOverhauledFoodComponents(context, new MobEffectInstance(
					FoodOverhaulFarmersDelightStatusEffects.HONEY_GLAZED_HAM_FOOD_EFFECT,
					24000,
					0,
					false,
					false,
					true
			), ModItems.HONEY_GLAZED_HAM.get());
			applyDrinkOverhauledFoodComponents(context, new MobEffectInstance(
					FoodOverhaulFarmersDelightStatusEffects.HOT_COCOA_FOOD_EFFECT,
					6000,
					0,
					false,
					false,
					true
			), ModItems.HOT_COCOA.get());
			if (serverConfig.is_kelp_roll_consumable.get()) {
				applyDefaultOverhauledFoodComponents(context, new MobEffectInstance(
						FoodOverhaulFarmersDelightStatusEffects.KELP_ROLL_FOOD_EFFECT,
						36000,
						0,
						false,
						false,
						true
				), ModItems.KELP_ROLL.get());
			} else {
				context.modify(ModItems.KELP_ROLL.get(), builder -> {
					builder.set(DataComponents.FOOD, null);
					builder.set(DataComponents.CONSUMABLE, null);
				});
			}
			applyDefaultOverhauledFoodComponents(context, new MobEffectInstance(
					FoodOverhaulFarmersDelightStatusEffects.KELP_ROLL_FOOD_EFFECT,
					12000,
					0,
					false,
					false,
					true
			), ModItems.KELP_ROLL_SLICE.get());
			applyDrinkOverhauledFoodComponents(context, new MobEffectInstance(
					FoodOverhaulFarmersDelightStatusEffects.MELON_JUICE_FOOD_EFFECT,
					6000,
					0,
					false,
					false,
					true
			), ModItems.MELON_JUICE.get());
			applyDefaultOverhauledFoodComponents(context, new MobEffectInstance(
					FoodOverhaulFarmersDelightStatusEffects.MELON_POPSICLE_FOOD_EFFECT,
					6000,
					0,
					false,
					false,
					true
			), ModItems.MELON_POPSICLE.get());
			applyDefaultOverhauledFoodComponents(context, new MobEffectInstance(
					FoodOverhaulVanillaFoodsStatusEffects.MILK_FOOD_EFFECT,
					1200,
					0,
					false,
					false,
					true
			), ModItems.MILK_BOTTLE.get());
			applyDefaultOverhauledFoodComponents(context, new MobEffectInstance(
					FoodOverhaulVanillaFoodsStatusEffects.BEEF_FOOD_EFFECT,
					6000,
					0,
					false,
					false,
					true
			), ModItems.MINCED_BEEF.get());
			applyDefaultOverhauledFoodComponents(context, new MobEffectInstance(
					FoodOverhaulFarmersDelightStatusEffects.MIXED_SALAD_FOOD_EFFECT,
					24000,
					0,
					false,
					false,
					true
			), ModItems.MIXED_SALAD.get());
			applyDefaultOverhauledFoodComponents(context, new MobEffectInstance(
					FoodOverhaulFarmersDelightStatusEffects.MUSHROOM_RICE_FOOD_EFFECT,
					24000,
					0,
					false,
					false,
					true
			), ModItems.MUSHROOM_RICE.get());
			applyDefaultOverhauledFoodComponents(context, new MobEffectInstance(
					FoodOverhaulVanillaFoodsStatusEffects.MUTTON_FOOD_EFFECT,
					6000,
					0,
					false,
					false,
					true
			), ModItems.MUTTON_CHOPS.get());
			applyDefaultOverhauledFoodComponents(context, new MobEffectInstance(
					FoodOverhaulFarmersDelightStatusEffects.MUTTON_WRAP_FOOD_EFFECT,
					24000,
					0,
					false,
					false,
					true
			), ModItems.MUTTON_WRAP.get());
			applyDefaultOverhauledFoodComponents(context, new MobEffectInstance(
					FoodOverhaulFarmersDelightStatusEffects.NETHER_SALAD_FOOD_EFFECT,
					24000,
					0,
					false,
					false,
					true
			), ModItems.NETHER_SALAD.get());
			applyDefaultOverhauledFoodComponents(context, new MobEffectInstance(
					FoodOverhaulFarmersDelightStatusEffects.NOODLE_SOUP_FOOD_EFFECT,
					48000,
					0,
					false,
					false,
					true
			), ModItems.NOODLE_SOUP.get());
			applyDefaultOverhauledFoodComponents(context, new MobEffectInstance(
					FoodOverhaulFarmersDelightStatusEffects.ONION_FOOD_EFFECT,
					24000,
					0,
					false,
					false,
					true
			), ModItems.ONION.get());
			applyDefaultOverhauledFoodComponents(context, new MobEffectInstance(
					FoodOverhaulFarmersDelightStatusEffects.ONION_SOUP_FOOD_EFFECT,
					48000,
					0,
					false,
					false,
					true
			), ModItems.ONION_SOUP.get());
			applyDefaultOverhauledFoodComponents(context, new MobEffectInstance(
					FoodOverhaulFarmersDelightStatusEffects.PASTA_WITH_MEATBALLS_FOOD_EFFECT,
					24000,
					0,
					false,
					false,
					true
			), ModItems.PASTA_WITH_MEATBALLS.get());
			applyDefaultOverhauledFoodComponents(context, new MobEffectInstance(
					FoodOverhaulFarmersDelightStatusEffects.PASTA_WITH_MUTTON_CHOP_FOOD_EFFECT,
					24000,
					0,
					false,
					false,
					true
			), ModItems.PASTA_WITH_MUTTON_CHOP.get());
			applyDefaultOverhauledFoodComponents(context, new MobEffectInstance(
					FoodOverhaulFarmersDelightStatusEffects.PIE_CRUST_FOOD_EFFECT,
					12000,
					0,
					false,
					false,
					true
			), ModItems.PIE_CRUST.get());
			applyDefaultOverhauledFoodComponents(context, new MobEffectInstance(
					FoodOverhaulFarmersDelightStatusEffects.PUMPKIN_SLICE_FOOD_EFFECT,
					12000,
					0,
					false,
					false,
					true
			), ModItems.PUMPKIN_SLICE.get());
			applyDefaultOverhauledFoodComponents(context, new MobEffectInstance(
					FoodOverhaulVanillaFoodsStatusEffects.PUMPKIN_PIE_FOOD_EFFECT,
					12000,
					0,
					false,
					false,
					true
			), ModItems.PUMPKIN_PIE_SLICE.get());
			applyDefaultOverhauledFoodComponents(context, new MobEffectInstance(
					FoodOverhaulFarmersDelightStatusEffects.PUMPKIN_SOUP_FOOD_EFFECT,
					48000,
					0,
					false,
					false,
					true
			), ModItems.PUMPKIN_SOUP.get());
			applyDefaultOverhauledFoodComponents(context, new MobEffectInstance(
					FoodOverhaulFarmersDelightStatusEffects.RATATOUILLE_FOOD_EFFECT,
					24000,
					0,
					false,
					false,
					true
			), ModItems.RATATOUILLE.get());
			applyDefaultOverhauledFoodComponents(context, new MobEffectInstance(
					FoodOverhaulFarmersDelightStatusEffects.RAW_PASTA_FOOD_EFFECT,
					12000,
					0,
					false,
					false,
					true
			), ModItems.RAW_PASTA.get());
			applyDefaultOverhauledFoodComponents(context, new MobEffectInstance(
					FoodOverhaulFarmersDelightStatusEffects.ROAST_CHICKEN_FOOD_EFFECT,
					24000,
					0,
					false,
					false,
					true
			), ModItems.ROAST_CHICKEN.get());
			applyDefaultOverhauledFoodComponents(context, new MobEffectInstance(
					FoodOverhaulFarmersDelightStatusEffects.ROASTED_MUTTON_CHOPS_FOOD_EFFECT,
					24000,
					0,
					false,
					false,
					true
			), ModItems.ROASTED_MUTTON_CHOPS.get());
			applyDefaultOverhauledFoodComponents(context, new MobEffectInstance(
					FoodOverhaulFarmersDelightStatusEffects.SALMON_ROLL_FOOD_EFFECT,
					12000,
					0,
					false,
					false,
					true
			), ModItems.SALMON_ROLL.get());
			applyDefaultOverhauledFoodComponents(context, new MobEffectInstance(
					FoodOverhaulVanillaFoodsStatusEffects.SALMON_FOOD_EFFECT,
					6000,
					0,
					false,
					false,
					true
			), ModItems.SALMON_SLICE.get());
			applyDefaultOverhauledFoodComponents(context, new MobEffectInstance(
					FoodOverhaulFarmersDelightStatusEffects.SHEPHERDS_PIE_FOOD_EFFECT,
					24000,
					0,
					false,
					false,
					true
			), ModItems.SHEPHERDS_PIE.get());
			applyDefaultOverhauledFoodComponents(context, new MobEffectInstance(
					FoodOverhaulFarmersDelightStatusEffects.SMOKED_HAM_FOOD_EFFECT,
					24000,
					0,
					false,
					false,
					true
			), ModItems.SMOKED_HAM.get());
			context.modify(ModItems.SQUID_INK_PASTA.get(), builder -> {
				builder.set(DataComponents.FOOD, null);
				builder.set(DataComponents.USE_COOLDOWN, new UseCooldown(0.5F));
				builder.set(DataComponents.CONSUMABLE, Consumable.builder()
						.consumeSeconds(1.6F)
						.animation(ItemUseAnimation.EAT)
						.sound(SoundEvents.GENERIC_EAT)
						.hasConsumeParticles(true)
						.onConsume(
								new ApplyStatusEffectsConsumeEffect(List.of(
										new MobEffectInstance(
												FoodOverhaulFarmersDelightStatusEffects.SQUID_INK_PASTA_FOOD_EFFECT,
												24000,
												0,
												false,
												false,
												true
										)))
						)
						.onConsume(
								new RemoveStatusEffectsConsumeEffect(MobEffects.GLOWING)
						)
						.build());
			});
			applyDefaultOverhauledFoodComponents(context, new MobEffectInstance(
					FoodOverhaulFarmersDelightStatusEffects.STEAK_AND_POTATOES_FOOD_EFFECT,
					24000,
					0,
					false,
					false,
					true
			), ModItems.STEAK_AND_POTATOES.get());
			applyDefaultOverhauledFoodComponents(context, new MobEffectInstance(
					FoodOverhaulFarmersDelightStatusEffects.STUFFED_POTATO_FOOD_EFFECT,
					24000,
					0,
					false,
					false,
					true
			), ModItems.STUFFED_POTATO.get());
			applyDefaultOverhauledFoodComponents(context, new MobEffectInstance(
					FoodOverhaulFarmersDelightStatusEffects.STUFFED_PUMPKIN_FOOD_EFFECT,
					24000,
					0,
					false,
					false,
					true
			), ModItems.STUFFED_PUMPKIN.get());
			applyDefaultOverhauledFoodComponents(context, new MobEffectInstance(
					FoodOverhaulFarmersDelightStatusEffects.SWEET_BERRY_CHEESECAKE_FOOD_EFFECT,
					24000,
					0,
					false,
					false,
					true
			), ModItems.SWEET_BERRY_CHEESECAKE_SLICE.get());
			applyDefaultOverhauledFoodComponents(context, new MobEffectInstance(
					FoodOverhaulFarmersDelightStatusEffects.SWEET_BERRY_COOKIE_FOOD_EFFECT,
					6000,
					0,
					false,
					false,
					true
			), ModItems.SWEET_BERRY_COOKIE.get());
			applyDefaultOverhauledFoodComponents(context, new MobEffectInstance(
					FoodOverhaulFarmersDelightStatusEffects.TOMATO_FOOD_EFFECT,
					24000,
					0,
					false,
					false,
					true
			), ModItems.TOMATO.get());
			applyDefaultOverhauledFoodComponents(context, new MobEffectInstance(
					FoodOverhaulFarmersDelightStatusEffects.TOMATO_SAUCE_FOOD_EFFECT,
					12000,
					0,
					false,
					false,
					true
			), ModItems.TOMATO_SAUCE.get());
			applyDefaultOverhauledFoodComponents(context, new MobEffectInstance(
					FoodOverhaulFarmersDelightStatusEffects.VEGETABLE_NOODLES_FOOD_EFFECT,
					24000,
					0,
					false,
					false,
					true
			), ModItems.VEGETABLE_NOODLES.get());
			applyDefaultOverhauledFoodComponents(context, new MobEffectInstance(
					FoodOverhaulFarmersDelightStatusEffects.VEGETABLE_SOUP_FOOD_EFFECT,
					48000,
					0,
					false,
					false,
					true
			), ModItems.VEGETABLE_SOUP.get());
			applyDefaultOverhauledFoodComponents(context, new MobEffectInstance(
					FoodOverhaulFarmersDelightStatusEffects.WHEAT_DOUGH_FOOD_EFFECT,
					12000,
					0,
					false,
					false,
					true
			), ModItems.WHEAT_DOUGH.get());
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
