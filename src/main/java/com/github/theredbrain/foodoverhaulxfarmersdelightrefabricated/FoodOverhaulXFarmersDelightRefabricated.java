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