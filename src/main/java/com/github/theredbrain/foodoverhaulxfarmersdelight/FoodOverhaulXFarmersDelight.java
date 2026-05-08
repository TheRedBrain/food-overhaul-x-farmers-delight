package com.github.theredbrain.foodoverhaulxfarmersdelight;

import com.github.theredbrain.foodoverhaulxfarmersdelight.compat.HealthRegenerationOverhaulCompat;
import com.github.theredbrain.foodoverhaulxfarmersdelight.compat.ManaAttributesCompat;
import com.github.theredbrain.foodoverhaulxfarmersdelight.compat.OverhauledDamageCompat;
import com.github.theredbrain.foodoverhaulxfarmersdelight.compat.StaminaAttributesCompat;
import com.github.theredbrain.foodoverhaulxfarmersdelight.config.ServerConfig;
import com.github.theredbrain.foodoverhaulxfarmersdelight.registry.FoodOverhaulXFarmersDelight_Blocks;
import com.github.theredbrain.foodoverhaulxfarmersdelight.registry.FoodOverhaulXFarmersDelight_Configs;
import com.github.theredbrain.foodoverhaulxfarmersdelight.registry.FoodOverhaulXFarmersDelight_StatusEffects;
import com.github.theredbrain.foodoverhaulxfarmersdelight.registry.ModifyDataComponentHelper;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.loader.api.FabricLoader;
import net.fabricmc.loader.api.ModContainer;
import net.minecraft.resources.Identifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Optional;

public class FoodOverhaulXFarmersDelight implements ModInitializer {
	public static final String MOD_ID = "foodoverhaulxfarmersdelight";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	public static final boolean isHealthRegenerationOverhaulLoaded = FabricLoader.getInstance().isModLoaded("healthregenerationoverhaul");
	public static final boolean isManaAttributesLoaded = FabricLoader.getInstance().isModLoaded("manaattributes");
	public static final boolean isOverhauledDamageLoaded = FabricLoader.getInstance().isModLoaded("overhauleddamage");
	public static final boolean isStaminaAttributesLoaded = FabricLoader.getInstance().isModLoaded("staminaattributes");

	public static void addModdedAttributesToFoodEffects() {
		ServerConfig serverConfig = FoodOverhaulXFarmersDelight_Configs.SERVER_CONFIG;
		if (isHealthRegenerationOverhaulLoaded && serverConfig.enable_health_regeneration_overhaul_compatibility.get()) {
			HealthRegenerationOverhaulCompat.addAttributes();
		}
		if (isManaAttributesLoaded && serverConfig.enable_mana_attributes_compatibility.get()) {
			ManaAttributesCompat.addAttributes();
		}
		if (isOverhauledDamageLoaded && serverConfig.enable_overhauled_damage_compatibility.get()) {
			OverhauledDamageCompat.addAttributes();
		}
		if (isStaminaAttributesLoaded && serverConfig.enable_stamina_attributes_compatibility.get()) {
			StaminaAttributesCompat.addAttributes();
		}
	}

	@Override
	public void onInitialize() {
		LOGGER.info("Delightfully overhauled Food!");

		FoodOverhaulXFarmersDelight_Blocks.bootstrap();
		FoodOverhaulXFarmersDelight_Configs.bootstrap();
		FoodOverhaulXFarmersDelight_StatusEffects.bootstrap();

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