package net.aereox.rendstone;

import net.aereox.rendstone.block.ModBlocks;
import net.aereox.rendstone.item.ModItems;
import net.fabricmc.api.ModInitializer;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Rendstone implements ModInitializer {
	public static final String MOD_ID = "rendstone";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
        ModBlocks.registerModBlocks();
        ModItems.registerModItems();
	}
}