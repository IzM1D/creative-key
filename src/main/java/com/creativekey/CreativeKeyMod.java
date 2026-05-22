package com.creativekey;

import net.fabricmc.api.ModInitializer;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;

import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;

import net.minecraft.world.item.Item;

public class CreativeKeyMod implements ModInitializer {

	public static final String MOD_ID = "creative-key";

	public static final ResourceKey<Item> KEY_1_KEY =
			ResourceKey.create(
					BuiltInRegistries.ITEM.key(),
					Identifier.fromNamespaceAndPath(
							MOD_ID,
							"creative_key_1"
					)
			);

	public static final ResourceKey<Item> KEY_2_KEY =
			ResourceKey.create(
					BuiltInRegistries.ITEM.key(),
					Identifier.fromNamespaceAndPath(
							MOD_ID,
							"creative_key_2"
					)
			);

	public static final ResourceKey<Item> KEY_3_KEY =
			ResourceKey.create(
					BuiltInRegistries.ITEM.key(),
					Identifier.fromNamespaceAndPath(
							MOD_ID,
							"creative_key_3"
					)
			);

	public static final Item CREATIVE_KEY_1 =
			new CreativeKeyItem(
					new Item.Properties()
							.setId(KEY_1_KEY)
							.stacksTo(1),
					3
			);

	public static final Item CREATIVE_KEY_2 =
			new CreativeKeyItem(
					new Item.Properties()
							.setId(KEY_2_KEY)
							.stacksTo(1),
					5
			);

	public static final Item CREATIVE_KEY_3 =
			new CreativeKeyItem(
					new Item.Properties()
							.setId(KEY_3_KEY)
							.stacksTo(1),
					10
			);

	@Override
	public void onInitialize() {

		Registry.register(
				BuiltInRegistries.ITEM,
				KEY_1_KEY,
				CREATIVE_KEY_1
		);

		Registry.register(
				BuiltInRegistries.ITEM,
				KEY_2_KEY,
				CREATIVE_KEY_2
		);

		Registry.register(
				BuiltInRegistries.ITEM,
				KEY_3_KEY,
				CREATIVE_KEY_3
		);

		System.out.println("Creative Key Mod loaded!");
	}
}