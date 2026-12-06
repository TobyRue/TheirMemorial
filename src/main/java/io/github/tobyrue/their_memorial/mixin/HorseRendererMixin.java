package io.github.tobyrue.their_memorial.mixin;

import io.github.tobyrue.their_memorial.CustomNameRenderState;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.entity.HorseRenderer;
import net.minecraft.client.renderer.entity.state.HorseRenderState;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.animal.equine.Horse;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.Locale;

@Mixin(HorseRenderer.class)
public class HorseRendererMixin {
	@Inject(at = @At("TAIL"), method = "extractRenderState(Lnet/minecraft/world/entity/animal/equine/Horse;Lnet/minecraft/client/renderer/entity/state/HorseRenderState;F)V")
	private void their_memorial$extractRenderState(Horse entity, HorseRenderState state, float partialTicks, CallbackInfo ci) {
		CustomNameRenderState renderState = (CustomNameRenderState) state;
		if (entity.hasCustomName() && entity.getCustomName() != null) {
			renderState.their_memorial$setCustomName(entity.getCustomName().getString());
		} else {
			renderState.their_memorial$setCustomName(null);
		}
	}

	@Inject(at = @At("HEAD"), method = "getTextureLocation(Lnet/minecraft/client/renderer/entity/state/HorseRenderState;)Lnet/minecraft/resources/Identifier;", cancellable = true)
	private void their_memorial$getTextureLocation(HorseRenderState state, CallbackInfoReturnable<Identifier> cir) {
		String customName = ((CustomNameRenderState) state).their_memorial$getCustomName();

		if (customName != null) {
			if (!state.isBaby) {
				String adjustedName = customName.toLowerCase(Locale.ROOT).replace(' ', '_');
				Identifier textureLocation = Identifier.fromNamespaceAndPath("minecraft", "textures/entity/horse/" + adjustedName + ".png");

				if (Minecraft.getInstance().getResourceManager().getResource(textureLocation).isPresent()) {
					cir.setReturnValue(textureLocation);
				}
			} else {
				String adjustedName = customName.toLowerCase(Locale.ROOT).replace(' ', '_');
				Identifier textureLocation = Identifier.fromNamespaceAndPath("minecraft", "textures/entity/horse/" + adjustedName + "_baby.png");

				if (Minecraft.getInstance().getResourceManager().getResource(textureLocation).isPresent()) {
					cir.setReturnValue(textureLocation);
				}
			}
		}
	}
}