package com.github.theredbrain.foodoverhaulxfarmersdelight;

import com.github.theredbrain.foodoverhaulxfarmersdelight.compat.HealthRegenerationOverhaulCompat;
import com.github.theredbrain.foodoverhaulxfarmersdelight.compat.ManaAttributesCompat;
import com.github.theredbrain.foodoverhaulxfarmersdelight.compat.OverhauledDamageCompat;
import com.github.theredbrain.foodoverhaulxfarmersdelight.compat.StaminaAttributesCompat;
import com.github.theredbrain.foodoverhaulxfarmersdelight.config.ServerConfig;
import com.github.theredbrain.foodoverhaulxfarmersdelight.registry.BlockRegistry;
import com.github.theredbrain.foodoverhaulxfarmersdelight.registry.ModifyDataComponentHelper;
import com.github.theredbrain.foodoverhaulxfarmersdelight.registry.StatusEffectsRegistry;
import me.fzzyhmstrs.fzzy_config.api.ConfigApiJava;
import net.fabricmc.api.ModInitializer;

import net.fabricmc.loader.api.FabricLoader;
import net.fabricmc.loader.api.ModContainer;
import net.minecraft.core.Holder;
import net.minecraft.resources.Identifier;
import net.minecraft.world.effect.MobEffect;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Optional;

public class FoodOverhaulXFarmersDelight implements ModInitializer {
	public static final String MOD_ID = "foodoverhaulxfarmersdelight";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);
	public static ServerConfig SERVER_CONFIG;

	public static final boolean isHealthRegenerationOverhaulLoaded = FabricLoader.getInstance().isModLoaded("healthregenerationoverhaul");
	public static final boolean isManaAttributesLoaded = FabricLoader.getInstance().isModLoaded("manaattributes");
	public static final boolean isOverhauledDamageLoaded = FabricLoader.getInstance().isModLoaded("overhauleddamage");
	public static final boolean isStaminaAttributesLoaded = FabricLoader.getInstance().isModLoaded("staminaattributes");

	public static void addModdedAttributesToFoodEffects() {
		if (isHealthRegenerationOverhaulLoaded && SERVER_CONFIG.enable_health_regeneration_overhaul_compatibility.get()) {
			HealthRegenerationOverhaulCompat.addAttributes();
		}
		if (isManaAttributesLoaded && SERVER_CONFIG.enable_mana_attributes_compatibility.get()) {
			ManaAttributesCompat.addAttributes();
		}
		if (isOverhauledDamageLoaded && SERVER_CONFIG.enable_overhauled_damage_compatibility.get()) {
			OverhauledDamageCompat.addAttributes();
		}
		if (isStaminaAttributesLoaded && SERVER_CONFIG.enable_stamina_attributes_compatibility.get()) {
			StaminaAttributesCompat.addAttributes();
		}
	}

	public static Holder<MobEffect> APPLE_CIDER_FOOD_EFFECT;
	public static Holder<MobEffect> APPLE_PIE_FOOD_EFFECT;
	public static Holder<MobEffect> BACON_AND_EGGS_FOOD_EFFECT;
	public static Holder<MobEffect> BACON_SANDWICH_FOOD_EFFECT;
	public static Holder<MobEffect> BAKED_COD_STEW_FOOD_EFFECT;
	public static Holder<MobEffect> BARBECUE_STICK_FOOD_EFFECT;
	public static Holder<MobEffect> BEEF_STEW_FOOD_EFFECT;
	public static Holder<MobEffect> BONE_BROTH_FOOD_EFFECT;
	public static Holder<MobEffect> CABBAGE_FOOD_EFFECT;
	public static Holder<MobEffect> CABBAGE_ROLLS_FOOD_EFFECT;
	public static Holder<MobEffect> CHICKEN_SANDWICH_FOOD_EFFECT;
	public static Holder<MobEffect> CHICKEN_SOUP_FOOD_EFFECT;
	public static Holder<MobEffect> CHOCOLATE_PIE_FOOD_EFFECT;
	public static Holder<MobEffect> COD_ROLL_FOOD_EFFECT;
	public static Holder<MobEffect> COOKED_RICE_FOOD_EFFECT;
	public static Holder<MobEffect> DUMPLINGS_FOOD_EFFECT;
	public static Holder<MobEffect> EGG_SANDWICH_FOOD_EFFECT;
	public static Holder<MobEffect> FISH_STEW_FOOD_EFFECT;
	public static Holder<MobEffect> FRIED_EGG_FOOD_EFFECT;
	public static Holder<MobEffect> FRIED_RICE_FOOD_EFFECT;
	public static Holder<MobEffect> FRUIT_SALAD_FOOD_EFFECT;
	public static Holder<MobEffect> GLEAMING_SALAD_FOOD_EFFECT;
	public static Holder<MobEffect> GLOW_BERRY_CUSTARD_FOOD_EFFECT;
	public static Holder<MobEffect> GRILLED_SALMON_FOOD_EFFECT;
	public static Holder<MobEffect> HAM_FOOD_EFFECT;
	public static Holder<MobEffect> HAMBURGER_FOOD_EFFECT;
	public static Holder<MobEffect> HONEY_COOKIE_FOOD_EFFECT;
	public static Holder<MobEffect> HONEY_GLAZED_HAM_FOOD_EFFECT;
	public static Holder<MobEffect> HOT_COCOA_FOOD_EFFECT;
	public static Holder<MobEffect> KELP_ROLL_FOOD_EFFECT;
	public static Holder<MobEffect> MELON_JUICE_FOOD_EFFECT;
	public static Holder<MobEffect> MELON_POPSICLE_FOOD_EFFECT;
	public static Holder<MobEffect> MIXED_SALAD_FOOD_EFFECT;
	public static Holder<MobEffect> MUSHROOM_RICE_FOOD_EFFECT;
	public static Holder<MobEffect> MUTTON_WRAP_FOOD_EFFECT;
	public static Holder<MobEffect> NETHER_SALAD_FOOD_EFFECT;
	public static Holder<MobEffect> NOODLE_SOUP_FOOD_EFFECT;
	public static Holder<MobEffect> ONION_FOOD_EFFECT;
	public static Holder<MobEffect> ONION_SOUP_FOOD_EFFECT;
	public static Holder<MobEffect> PASTA_WITH_MEATBALLS_FOOD_EFFECT;
	public static Holder<MobEffect> PASTA_WITH_MUTTON_CHOP_FOOD_EFFECT;
	public static Holder<MobEffect> PIE_CRUST_FOOD_EFFECT;
	public static Holder<MobEffect> PUMPKIN_SLICE_FOOD_EFFECT;
	public static Holder<MobEffect> PUMPKIN_SOUP_FOOD_EFFECT;
	public static Holder<MobEffect> RATATOUILLE_FOOD_EFFECT;
	public static Holder<MobEffect> RAW_PASTA_FOOD_EFFECT;
	public static Holder<MobEffect> ROAST_CHICKEN_FOOD_EFFECT;
	public static Holder<MobEffect> ROASTED_MUTTON_CHOPS_FOOD_EFFECT;
	public static Holder<MobEffect> SALMON_ROLL_FOOD_EFFECT;
	public static Holder<MobEffect> SHEPHERDS_PIE_FOOD_EFFECT;
	public static Holder<MobEffect> SMOKED_HAM_FOOD_EFFECT;
	public static Holder<MobEffect> SQUID_INK_PASTA_FOOD_EFFECT;
	public static Holder<MobEffect> STEAK_AND_POTATOES_FOOD_EFFECT;
	public static Holder<MobEffect> STUFFED_POTATO_FOOD_EFFECT;
	public static Holder<MobEffect> STUFFED_PUMPKIN_FOOD_EFFECT;
	public static Holder<MobEffect> SWEET_BERRY_CHEESECAKE_FOOD_EFFECT;
	public static Holder<MobEffect> SWEET_BERRY_COOKIE_FOOD_EFFECT;
	public static Holder<MobEffect> TOMATO_FOOD_EFFECT;
	public static Holder<MobEffect> TOMATO_SAUCE_FOOD_EFFECT;
	public static Holder<MobEffect> VEGETABLE_NOODLES_FOOD_EFFECT;
	public static Holder<MobEffect> VEGETABLE_SOUP_FOOD_EFFECT;
	public static Holder<MobEffect> WHEAT_DOUGH_FOOD_EFFECT;

	@Override
	public void onInitialize() {
		LOGGER.info("Delightfully overhauled Food!");
		SERVER_CONFIG = ConfigApiJava.registerAndLoadConfig(ServerConfig::new);

		BlockRegistry.init();
		StatusEffectsRegistry.registerEffects();

		ModifyDataComponentHelper.init();
	}

	static {
		Optional<ModContainer> optionalModContainer = FabricLoader.getInstance().getModContainer(MOD_ID);
//		if (optionalModContainer.isPresent()) {
//			registerBuiltinResourcePack(identifier("food_overhaul_vanilla_items"), optionalModContainer.get(), Component.translatable("foodoverhauleffects.builtin_resource_packs.food_overhaul_vanilla_items"), ResourcePackActivationType.DEFAULT_ENABLED);
//		}
	}

	public static Identifier identifier(String path) {
		return Identifier.fromNamespaceAndPath(MOD_ID, path);
	}
}