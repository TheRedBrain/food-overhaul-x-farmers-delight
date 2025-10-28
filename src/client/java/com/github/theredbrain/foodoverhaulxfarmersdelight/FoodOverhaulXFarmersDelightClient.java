package com.github.theredbrain.foodoverhaulxfarmersdelight;

import com.github.theredbrain.foodoverhaulxfarmersdelight.registry.BlockRegistry;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.BlockRenderLayerMap;
import net.minecraft.client.render.BlockRenderLayer;

public class FoodOverhaulXFarmersDelightClient implements ClientModInitializer {
	@Override
	public void onInitializeClient() {

		BlockRenderLayerMap.putBlocks(BlockRenderLayer.CUTOUT, BlockRegistry.OVERHAULED_ROAST_CHICKEN);
	}
}