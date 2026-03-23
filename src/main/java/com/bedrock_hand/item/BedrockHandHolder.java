package com.bedrock_hand.item;

import net.minecraft.inventory.Inventory;

public interface BedrockHandHolder {
    Inventory bedrockHand$getBedrockHandInventory();

    boolean bedrockHand$hasBedrockHandEquipped();
}