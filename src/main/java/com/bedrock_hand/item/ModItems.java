package com.bedrock_hand.item;

import com.bedrock_hand.BedrockHandMod;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;

import java.util.function.Function;

public class ModItems {

    public static final Item BEDROCK_HAND = register("bedrock_hand", BedrockHandItem::new,
            new Item.Settings().maxCount(1));

    public static <T extends Item> T register(String name, Function<Item.Settings, T> itemFactory, Item.Settings settings) {
        Identifier id = Identifier.of(BedrockHandMod.MOD_ID, name);
        RegistryKey<Item> key = RegistryKey.of(RegistryKeys.ITEM, id);
        T item = itemFactory.apply(settings.registryKey(key));
        return Registry.register(Registries.ITEM, key, item);
    }

    public static void registerModItems() {
        BedrockHandMod.LOGGER.info("Registering items for " + BedrockHandMod.MOD_ID);
    }
}
