package com.Stone.legendaryz1;

import com.Stone.legendaryz1.item.ModItemGroups;
import com.Stone.legendaryz1.item.ModItems;
import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Main mod entry point (runs on both client and server).
 * <p>
 * Everything that has to exist on the server as well as the client (items, item
 * groups, materials, recipes ...) is registered from here. Client-only code such
 * as rendering lives in {@code com.Stone.legendaryz1.client.Legendaryz1Client}.
 */
public class Legendaryz1 implements ModInitializer {
	public static final String MOD_ID = "legendaryz1";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		LOGGER.info("Initializing {}", MOD_ID);

		ModItems.registerModItems();
		ModItemGroups.registerItemGroups();
	}
}
