package com.serilum.adventuremodetweaks.features;

import com.serilum.collective.services.Services;
import com.serilum.adventuremodetweaks.config.ConfigHandler;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.FireChargeItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.SwingAnimation;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.block.CampfireBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;

public class CampfireCheck {
	public static boolean itemCanLightCampfire(ItemStack handStack, BlockState targetBlockState) {
		if (!ConfigHandler.allowLightingCampfires) {
			return false;
		}

		if (!Services.TOOLFUNCTIONS.isFlintAndSteel(handStack) && !(handStack.getItem() instanceof FireChargeItem)) {
			return false;
		}

		return CampfireBlock.canLight(targetBlockState);
	}

	public static void lightCampfire(Player player, InteractionHand interactionHand, BlockHitResult hitVec) {
		ItemStack handStack = player.getItemInHand(interactionHand);
		handStack.getItem().useOn(new UseOnContext(player, interactionHand, hitVec));

		player.swing(interactionHand, SwingAnimation.DEFAULT, false);
	}
}
