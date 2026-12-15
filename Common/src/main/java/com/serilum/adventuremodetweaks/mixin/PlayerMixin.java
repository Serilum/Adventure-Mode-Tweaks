package com.serilum.adventuremodetweaks.mixin;

import com.serilum.adventuremodetweaks.events.EntityEvents;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = Player.class, priority = 1001)
public class PlayerMixin {
	@Inject(method = "attack", at = @At("HEAD"), cancellable = true)
	public void onPlayerInteractEntity(Entity targetEntity, CallbackInfo ci) {
		Player player = (Player)(Object)this;
		Level level = player.level();
		if (level.isClientSide()) {
			return;
		}

		if (!EntityEvents.onEntityAttack((ServerPlayer)player, (ServerLevel)level, targetEntity)) {
			ci.cancel();
		}
	}

	@Inject(method = "stabAttack", at = @At("HEAD"), cancellable = true)
	public void stabAttack(EquipmentSlot slot, Entity targetEntity, float baseDamage, boolean dealsDamage, boolean dealsKnockback, boolean dismounts, CallbackInfoReturnable<Boolean> cir) {
		Player player = (Player)(Object)this;
		Level level = player.level();
		if (level.isClientSide()) {
			return;
		}

		if (!EntityEvents.onEntityAttack((ServerPlayer)player, (ServerLevel)level, targetEntity)) {
			cir.setReturnValue(false);
		}
	}
}
