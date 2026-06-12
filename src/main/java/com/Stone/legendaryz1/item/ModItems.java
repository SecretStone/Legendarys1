package com.Stone.legendaryz1.item;

import com.Stone.legendaryz1.Legendaryz1;
import net.fabricmc.fabric.api.item.v1.FabricItemSettings;
import net.minecraft.item.ArmorItem;
import net.minecraft.item.AxeItem;
import net.minecraft.item.Item;
import net.minecraft.item.SwordItem;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

/**
 * Central registry for every item this mod adds.
 * <p>
 * Add a new {@code public static final Item} field here and it will be registered
 * automatically when the class is loaded from {@link #registerModItems()}.
 */
public class ModItems {
	// Crafting material that ties the whole progression together.
	public static final Item LEGENDARY_INGOT = registerItem("legendary_ingot",
			new Item(new FabricItemSettings()));

	// --- Weapons ---
	public static final Item LEGENDARY_SWORD = registerItem("legendary_sword",
			new SwordItem(ModToolMaterials.LEGENDARY, 3, -2.4f, new FabricItemSettings()));

	public static final Item LEGENDARY_AXE = registerItem("legendary_axe",
			new AxeItem(ModToolMaterials.LEGENDARY, 6.0f, -3.0f, new FabricItemSettings()));

	// --- Armor ---
	public static final Item LEGENDARY_HELMET = registerItem("legendary_helmet",
			new ArmorItem(ModArmorMaterials.LEGENDARY, ArmorItem.Type.HELMET, new FabricItemSettings()));

	public static final Item LEGENDARY_CHESTPLATE = registerItem("legendary_chestplate",
			new ArmorItem(ModArmorMaterials.LEGENDARY, ArmorItem.Type.CHESTPLATE, new FabricItemSettings()));

	private static Item registerItem(String name, Item item) {
		return Registry.register(Registries.ITEM, new Identifier(Legendaryz1.MOD_ID, name), item);
	}

	/**
	 * Forces this class to load so the static {@code registerItem(...)} calls above run.
	 * Called from {@link Legendaryz1#onInitialize()}.
	 */
	public static void registerModItems() {
		Legendaryz1.LOGGER.info("Registering mod items for {}", Legendaryz1.MOD_ID);
	}
}
