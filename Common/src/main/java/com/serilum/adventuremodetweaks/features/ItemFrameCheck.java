package com.serilum.adventuremodetweaks.features;

import com.serilum.adventuremodetweaks.config.ConfigHandler;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.decoration.ItemFrame;
import net.minecraft.world.item.ItemStack;

public class ItemFrameCheck {
	public static boolean targetIsItemFrameAndShouldBeBlocked(Entity targetEntity) {
		if (!(targetEntity instanceof ItemFrame itemFrame)) {
			return false;
		}

		if (itemFrame.getItem().isEmpty()) {
			return ConfigHandler.preventDestroyingItemFrames;
		}

		return ConfigHandler.preventLootingItemFrames;
	}

	public static boolean itemIsPlacedInItemFrameAndShouldBeBlocked(Entity targetEntity, ItemStack handStack) {
		if (!ConfigHandler.preventPlacingItemsInItemFrames) {
			return false;
		}

		if (!(targetEntity instanceof ItemFrame itemFrame)) {
			return false;
		}

		return itemFrame.getItem().isEmpty() && !handStack.isEmpty();
	}

	public static boolean itemFrameIsRotatedAndShouldBeBlocked(Entity targetEntity) {
		if (!ConfigHandler.preventRotatingItemFrames) {
			return false;
		}

		if (!(targetEntity instanceof ItemFrame itemFrame)) {
			return false;
		}

		return !itemFrame.getItem().isEmpty();
	}

	public static boolean isItemFrame(Entity targetEntity) {
		return targetEntity instanceof ItemFrame;
	}
}
