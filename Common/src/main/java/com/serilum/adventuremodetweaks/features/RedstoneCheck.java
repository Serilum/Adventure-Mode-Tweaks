package com.serilum.adventuremodetweaks.features;

import com.serilum.adventuremodetweaks.config.ConfigHandler;
import com.serilum.adventuremodetweaks.util.Util;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.ButtonBlock;
import net.minecraft.world.level.block.LeverBlock;

public class RedstoneCheck {
	public static boolean targetBlockIsLeverOrButtonAndShouldBeBlocked(Block targetBlock) {
		if (!ConfigHandler.preventLeverAndButtonInteraction) {
			return false;
		}

		return targetBlock instanceof LeverBlock || targetBlock instanceof ButtonBlock;
	}

	public static boolean entityCanTriggerPressurePlates(Entity entity) {
		if (!ConfigHandler.preventPressurePlateActivation) {
			return true;
		}

		if (!(entity instanceof ServerPlayer serverPlayer)) {
			return true;
		}

		return !Util.serverIsInAdventureMode(serverPlayer);
	}
}
