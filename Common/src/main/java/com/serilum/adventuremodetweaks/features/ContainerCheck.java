package com.serilum.adventuremodetweaks.features;

import com.serilum.adventuremodetweaks.config.ConfigHandler;
import net.minecraft.core.BlockPos;
import net.minecraft.world.Container;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.vehicle.ContainerEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.AbstractChestBlock;
import net.minecraft.world.level.block.BarrelBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.ShulkerBoxBlock;

public class ContainerCheck {
	public static boolean targetBlockIsContainerAndShouldBeBlocked(Level level, BlockPos targetBlockPos, Block targetBlock) {
		if (isChestLikeBlock(targetBlock)) {
			return ConfigHandler.preventChestInteraction;
		}

		if (!ConfigHandler.preventContainerInteraction) {
			return false;
		}

		return level.getBlockEntity(targetBlockPos) instanceof Container;
	}

	public static boolean entityIsChestVehicleAndShouldBeBlocked(Entity targetEntity) {
		if (!ConfigHandler.preventChestInteraction) {
			return false;
		}

		return targetEntity instanceof ContainerEntity;
	}

	public static boolean isChestLikeBlock(Block block) {
		return block instanceof AbstractChestBlock || block instanceof BarrelBlock || block instanceof ShulkerBoxBlock;
	}
}
