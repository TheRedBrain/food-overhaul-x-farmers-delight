package com.github.theredbrain.foodoverhaulxfarmersdelightrefabricated;

import com.github.theredbrain.foodoverhaulxfarmersdelightrefabricated.compat.HealthRegenerationOverhaulCompat;
import com.github.theredbrain.foodoverhaulxfarmersdelightrefabricated.compat.ManaAttributesCompat;
import com.github.theredbrain.foodoverhaulxfarmersdelightrefabricated.compat.OverhauledDamageCompat;
import com.github.theredbrain.foodoverhaulxfarmersdelightrefabricated.compat.StaminaAttributesCompat;
import com.github.theredbrain.foodoverhaulxfarmersdelightrefabricated.config.ServerConfig;
import com.github.theredbrain.foodoverhaulxfarmersdelightrefabricated.registry.BlockRegistry;
import com.github.theredbrain.foodoverhaulxfarmersdelightrefabricated.registry.StatusEffectsRegistry;
import me.fzzyhmstrs.fzzy_config.api.ConfigApiJava;
import net.fabricmc.api.ModInitializer;

import net.fabricmc.fabric.api.resource.ResourcePackActivationType;
import net.fabricmc.loader.api.FabricLoader;
import net.fabricmc.loader.api.ModContainer;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Optional;

import static net.fabricmc.fabric.api.resource.ResourceManagerHelper.registerBuiltinResourcePack;

public class FoodOverhaulXFarmersDelightRefabricated implements ModInitializer {
	public static final String MOD_ID = "foodoverhaulxfarmersdelightrefabricated";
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

	public static RegistryEntry<StatusEffect> APPLE_CIDER_FOOD_EFFECT;
	public static RegistryEntry<StatusEffect> APPLE_PIE_FOOD_EFFECT;
	public static RegistryEntry<StatusEffect> BEACON_AND_EGGS_FOOD_EFFECT;
	public static RegistryEntry<StatusEffect> BEACON_SANDWICH_FOOD_EFFECT;
	public static RegistryEntry<StatusEffect> BAKED_COD_STEW_FOOD_EFFECT;
	public static RegistryEntry<StatusEffect> BARBECUE_STICK_FOOD_EFFECT;
	public static RegistryEntry<StatusEffect> BEEF_STEW_FOOD_EFFECT;
	public static RegistryEntry<StatusEffect> BONE_BROTH_FOOD_EFFECT;
	public static RegistryEntry<StatusEffect> CABBAGE_FOOD_EFFECT;
	public static RegistryEntry<StatusEffect> CABBAGE_ROLLS_FOOD_EFFECT;
	public static RegistryEntry<StatusEffect> CHICKEN_SANDWICH_FOOD_EFFECT;
	public static RegistryEntry<StatusEffect> CHICKEN_SOUP_FOOD_EFFECT;
	public static RegistryEntry<StatusEffect> CHOCOLATE_PIE_FOOD_EFFECT;
	public static RegistryEntry<StatusEffect> COD_ROLL_FOOD_EFFECT;
	public static RegistryEntry<StatusEffect> COOKED_RICE_FOOD_EFFECT;
	public static RegistryEntry<StatusEffect> DUMPLINGS_FOOD_EFFECT;
	public static RegistryEntry<StatusEffect> EGG_SANDWICH_FOOD_EFFECT;
	public static RegistryEntry<StatusEffect> FISH_STEW_FOOD_EFFECT;
	public static RegistryEntry<StatusEffect> FRIED_EGG_FOOD_EFFECT;
	public static RegistryEntry<StatusEffect> FRIED_RICE_FOOD_EFFECT;
	public static RegistryEntry<StatusEffect> FRUIT_SALAD_FOOD_EFFECT;
	public static RegistryEntry<StatusEffect> GLOW_BERRY_CUSTARD_FOOD_EFFECT;
	public static RegistryEntry<StatusEffect> GRILLED_SALMON_FOOD_EFFECT;
	public static RegistryEntry<StatusEffect> HAM_FOOD_EFFECT;
	public static RegistryEntry<StatusEffect> HAMBURGER_FOOD_EFFECT;
	public static RegistryEntry<StatusEffect> HONEY_COOKIE_FOOD_EFFECT;
	public static RegistryEntry<StatusEffect> HONEY_GLAZED_HAM_FOOD_EFFECT;
	public static RegistryEntry<StatusEffect> HOT_COCOA_FOOD_EFFECT;
	public static RegistryEntry<StatusEffect> KELP_ROLL_FOOD_EFFECT;
	public static RegistryEntry<StatusEffect> MELON_JUICE_FOOD_EFFECT;
	public static RegistryEntry<StatusEffect> MELON_POPSICLE_FOOD_EFFECT;
	public static RegistryEntry<StatusEffect> MIXED_SALAD_FOOD_EFFECT;
	public static RegistryEntry<StatusEffect> MUSHROOM_RICE_FOOD_EFFECT;
	public static RegistryEntry<StatusEffect> MUTTON_WRAP_FOOD_EFFECT;
	public static RegistryEntry<StatusEffect> NETHER_SALAD_FOOD_EFFECT;
	public static RegistryEntry<StatusEffect> NOODLE_SOUP_FOOD_EFFECT;
	public static RegistryEntry<StatusEffect> ONION_FOOD_EFFECT;
	public static RegistryEntry<StatusEffect> PASTA_WITH_MEATBALLS_FOOD_EFFECT;
	public static RegistryEntry<StatusEffect> PASTA_WITH_MUTTON_CHOP_FOOD_EFFECT;
	public static RegistryEntry<StatusEffect> PUMPKIN_SLICE_FOOD_EFFECT;
	public static RegistryEntry<StatusEffect> PUMPKIN_SOUP_FOOD_EFFECT;
	public static RegistryEntry<StatusEffect> RATATOUILLE_FOOD_EFFECT;
	public static RegistryEntry<StatusEffect> RAW_PASTA_FOOD_EFFECT;
	public static RegistryEntry<StatusEffect> ROAST_CHICKEN_FOOD_EFFECT;
	public static RegistryEntry<StatusEffect> ROASTED_MUTTON_CHOPS_FOOD_EFFECT;
	public static RegistryEntry<StatusEffect> SALMON_ROLL_FOOD_EFFECT;
	public static RegistryEntry<StatusEffect> SHEPHERDS_PIE_FOOD_EFFECT;
	public static RegistryEntry<StatusEffect> SMOKED_HAM_FOOD_EFFECT;
	public static RegistryEntry<StatusEffect> SQUID_INK_PASTA_FOOD_EFFECT;
	public static RegistryEntry<StatusEffect> STEAK_AND_POTATOES_FOOD_EFFECT;
	public static RegistryEntry<StatusEffect> STUFFED_POTATO_FOOD_EFFECT;
	public static RegistryEntry<StatusEffect> STUFFED_PUMPKIN_FOOD_EFFECT;
	public static RegistryEntry<StatusEffect> SWEET_BERRY_CHEESECAKE_FOOD_EFFECT;
	public static RegistryEntry<StatusEffect> SWEET_BERRY_COOKIE_FOOD_EFFECT;
	public static RegistryEntry<StatusEffect> TOMATO_FOOD_EFFECT;
	public static RegistryEntry<StatusEffect> TOMATO_SAUCE_FOOD_EFFECT;
	public static RegistryEntry<StatusEffect> VEGETABLE_NOODLES_FOOD_EFFECT;
	public static RegistryEntry<StatusEffect> VEGETABLE_SOUP_FOOD_EFFECT;

	@Override
	public void onInitialize() {
		LOGGER.info("Delightfully overhauled Food!");
		SERVER_CONFIG = ConfigApiJava.registerAndLoadConfig(ServerConfig::new);

		BlockRegistry.init();
		StatusEffectsRegistry.registerEffects();
	}

	static {
		Optional<ModContainer> optionalModContainer = FabricLoader.getInstance().getModContainer(MOD_ID);
		if (optionalModContainer.isPresent()) {
			registerBuiltinResourcePack(identifier("food_overhaul_vanilla_items"), optionalModContainer.get(), Text.translatable("foodoverhauleffects.builtin_resource_packs.food_overhaul_vanilla_items"), ResourcePackActivationType.DEFAULT_ENABLED);
		}
	}

	public static Identifier identifier(String path) {
		return Identifier.of(MOD_ID, path);
	}
}