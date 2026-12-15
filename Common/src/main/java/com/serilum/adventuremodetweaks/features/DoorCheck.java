package com.serilum.adventuremodetweaks.features;

import com.serilum.adventuremodetweaks.config.ConfigHandler;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.DoorBlock;
import net.minecraft.world.level.block.FenceGateBlock;
import net.minecraft.world.level.block.TrapDoorBlock;

public class DoorCheck {
	public static boolean targetBlockIsDoorAndShouldBeBlocked(Block targetBlock) {
		if (!ConfigHandler.preventDoorInteraction) {
			return false;
		}

		return targetBlock instanceof DoorBlock || targetBlock instanceof TrapDoorBlock || targetBlock instanceof FenceGateBlock;
	}
}
