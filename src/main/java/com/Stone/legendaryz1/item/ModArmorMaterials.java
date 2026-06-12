package com.Stone.legendaryz1.item;

import com.Stone.legendaryz1.Legendaryz1;
import net.minecraft.item.ArmorItem;
import net.minecraft.item.ArmorMaterial;
import net.minecraft.recipe.Ingredient;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;

import java.util.function.Supplier;

/**
 * Defines the stats shared by the legendary armor pieces.
 * <p>
 * {@link #getName()} returns {@code legendaryz1:legendary}, so the armor model
 * textures are loaded from
 * {@code assets/legendaryz1/textures/models/armor/legendary_layer_1.png} (and {@code _layer_2}).
 */
public enum ModArmorMaterials implements ArmorMaterial {
	// name, durabilityMultiplier, {boots, leggings, chest, helmet} protection, enchantability,
	// equip sound, toughness, knockback resistance, repair ingredient
	LEGENDARY("legendary", 40, new int[]{3, 6, 8, 3}, 15,
			SoundEvents.ITEM_ARMOR_EQUIP_NETHERITE, 3.0f, 0.1f,
			() -> Ingredient.ofItems(ModItems.LEGENDARY_INGOT));

	// Base durability per slot, indexed by getEquipmentSlot().getEntitySlotId(): {boots, leggings, chest, helmet}
	private static final int[] BASE_DURABILITY = {13, 15, 16, 11};

	private final String name;
	private final int durabilityMultiplier;
	private final int[] protectionAmounts;
	private final int enchantability;
	private final SoundEvent equipSound;
	private final float toughness;
	private final float knockbackResistance;
	private final Supplier<Ingredient> repairIngredient;

	ModArmorMaterials(String name, int durabilityMultiplier, int[] protectionAmounts, int enchantability,
					  SoundEvent equipSound, float toughness, float knockbackResistance,
					  Supplier<Ingredient> repairIngredient) {
		this.name = name;
		this.durabilityMultiplier = durabilityMultiplier;
		this.protectionAmounts = protectionAmounts;
		this.enchantability = enchantability;
		this.equipSound = equipSound;
		this.toughness = toughness;
		this.knockbackResistance = knockbackResistance;
		this.repairIngredient = repairIngredient;
	}

	@Override
	public int getDurability(ArmorItem.Type type) {
		return BASE_DURABILITY[type.getEquipmentSlot().getEntitySlotId()] * durabilityMultiplier;
	}

	@Override
	public int getProtection(ArmorItem.Type type) {
		return protectionAmounts[type.getEquipmentSlot().getEntitySlotId()];
	}

	@Override
	public int getEnchantability() {
		return enchantability;
	}

	@Override
	public SoundEvent getEquipSound() {
		return equipSound;
	}

	@Override
	public Ingredient getRepairIngredient() {
		return repairIngredient.get();
	}

	@Override
	public String getName() {
		return Legendaryz1.MOD_ID + ":" + name;
	}

	@Override
	public float getToughness() {
		return toughness;
	}

	@Override
	public float getKnockbackResistance() {
		return knockbackResistance;
	}
}
