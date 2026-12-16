package com.serilum.adventuremodetweaks.mixin;

import com.serilum.adventuremodetweaks.features.RedstoneCheck;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.block.BasePressurePlateBlock;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

import java.util.function.Predicate;

@Mixin(value = BasePressurePlateBlock.class, priority = 1001)
public class BasePressurePlateBlockMixin {
	@ModifyArg(method = "getEntityCount(Lnet/minecraft/world/level/Level;Lnet/minecraft/world/phys/AABB;Ljava/lang/Class;)I", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/Level;getEntitiesOfClass(Ljava/lang/Class;Lnet/minecraft/world/phys/AABB;Ljava/util/function/Predicate;)Ljava/util/List;"), index = 2)
	private static Predicate<Entity> getEntityCount(Predicate<Entity> entityPredicate) {
		return entityPredicate.and(RedstoneCheck::entityCanTriggerPressurePlates);
	}
}
