package dev.withered.longswords;

import dev.withered.longswords.item.ModItems;
import net.fabricmc.api.ModInitializer;

import net.minecraft.resources.ResourceLocation;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class SimpleLongswords implements ModInitializer {
	public static final String MOD_ID = "longswords";

	@Override
	public void onInitialize() {
        ModItems.init();
	}

	public static ResourceLocation id(String path) {
		return ResourceLocation.fromNamespaceAndPath(MOD_ID, path);
	}
}
