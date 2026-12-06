package de.pvpassist.mixin;

import de.pvpassist.Lunge;
import net.minecraft.client.Minecraft;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Minecraft.class)
public abstract class MinecraftMixin {
	/** Linksklick: hier passiert der Lunge-Swap. */
	@Inject(method = "startAttack", at = @At("HEAD"), cancellable = true)
	private void pvpassist$beforeStartAttack(CallbackInfoReturnable<Boolean> cir) {
		if (Lunge.beforeClick()) cir.setReturnValue(false);
	}

	@Inject(method = "startAttack", at = @At("RETURN"))
	private void pvpassist$afterStartAttack(CallbackInfoReturnable<Boolean> cir) {
		Lunge.afterClick();
	}
}
