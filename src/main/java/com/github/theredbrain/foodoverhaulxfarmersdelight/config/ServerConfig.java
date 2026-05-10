package com.github.theredbrain.foodoverhaulxfarmersdelight.config;

import com.github.theredbrain.foodoverhaulxfarmersdelight.FoodOverhaulXFarmersDelight;
import me.fzzyhmstrs.fzzy_config.annotations.ConvertFrom;
import me.fzzyhmstrs.fzzy_config.config.Config;
import me.fzzyhmstrs.fzzy_config.validation.misc.ValidatedBoolean;

@ConvertFrom(fileName = "server.json5", folder = "foodoverhaulxfarmersdelight")
public class ServerConfig extends Config {

	public ServerConfig() {
		super(FoodOverhaulXFarmersDelight.identifier("server"));
	}

	public ValidatedBoolean is_kelp_roll_consumable = new ValidatedBoolean(false);

	public ValidatedBoolean enable_health_regeneration_overhaul_compatibility = new ValidatedBoolean(true);
	public ValidatedBoolean enable_mana_attributes_compatibility = new ValidatedBoolean(true);
	public ValidatedBoolean enable_overhauled_damage_compatibility = new ValidatedBoolean(true);
	public ValidatedBoolean enable_stamina_attributes_compatibility = new ValidatedBoolean(true);
}
