package com.Stone.legendaryz1.item;

import com.Stone.legendaryz1.Legendaryz1;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.minecraft.item.ItemGroup;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

/**
 * Creative-inventory tab that contains all items of this mod.
 */
public class ModItemGroups {
	public static final ItemGroup LEGENDARY_GROUP = Registry.register(Registries.ITEM_GROUP,
			new Identifier(Legendaryz1.MOD_ID, "legendaryz1"),
			FabricItemGroup.builder()
					.icon(() -> new ItemStack(ModItems.LEGENDARY_SWORD))
					.displayName(Text.translatable("itemGroup.legendaryz1.legendaryz1"))
					.entries((displayContext, entries) -> {
						entries.add(ModItems.LEGENDARY_INGOT);
						entries.add(ModItems.LEGENDARY_SWORD);
						entries.add(ModItems.LEGENDARY_AXE);
						entries.add(ModItems.LEGENDARY_HELMET);
						entries.add(ModItems.LEGENDARY_CHESTPLATE);
					})
					.build());

	public static void registerItemGroups() {
		Legendaryz1.LOGGER.info("Registering item groups for {}", Legendaryz1.MOD_ID);
	}
}
