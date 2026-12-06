package io.github.tobyrue.their_memorial;

import net.fabricmc.api.ModInitializer;

import net.minecraft.client.renderer.entity.CatRenderer;
import net.minecraft.resources.Identifier;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class TheirMemorial implements ModInitializer {
	public static final String MOD_ID = "their-memorial";

	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {

		LOGGER.info("Hello Fabric world!");
	}


	public static Identifier id(String path) {
		return Identifier.fromNamespaceAndPath(MOD_ID, path);
	}
}
