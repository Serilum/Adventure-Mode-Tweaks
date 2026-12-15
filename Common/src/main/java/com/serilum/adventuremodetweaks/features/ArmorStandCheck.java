package com.serilum.adventuremodetweaks.features;

import com.serilum.adventuremodetweaks.config.ConfigHandler;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.decoration.ArmorStand;

public class ArmorStandCheck {
	public static boolean entityIsArmorStandAndShouldBeBlocked(Entity targetEntity) {
		if (!ConfigHandler.preventArmorStandInteraction) {
			return false;
		}

		return targetEntity instanceof ArmorStand;
	}
}
