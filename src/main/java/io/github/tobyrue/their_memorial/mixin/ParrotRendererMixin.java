package io.github.tobyrue.their_memorial.mixin;

import io.github.tobyrue.their_memorial.CustomNameRenderState;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.entity.HorseRenderer;
import net.minecraft.client.renderer.entity.ParrotRenderer;
import net.minecraft.client.renderer.entity.state.ParrotRenderState;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.animal.parrot.Parrot;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.Locale;

@Mixin(ParrotRenderer.class)
public class ParrotRendererMixin {
	@Inject(at = @At("TAIL"), method = "extractRenderState(Lnet/minecraft/world/entity/animal/parrot/Parrot;Lnet/minecraft/client/renderer/entity/state/ParrotRenderState;F)V")
	private void their_memorial$extractRenderState(Parrot entity, ParrotRenderState state, float tickDelta, CallbackInfo ci) {
		CustomNameRenderState renderState = (CustomNameRenderState) state;
		if (entity.hasCustomName() && entity.getCustomName() != null) {
			renderState.their_memorial$setCustomName(entity.getCustomName().getString());
		} else {
			renderState.their_memorial$setCustomName(null);
		}
	}

	@Inject(at = @At("HEAD"), method = "getTextureLocation(Lnet/minecraft/client/renderer/entity/state/ParrotRenderState;)Lnet/minecraft/resources/Identifier;", cancellable = true)
	private void their_memorial$getTextureLocation(ParrotRenderState state, CallbackInfoReturnable<Identifier> cir) {
		String customName = ((CustomNameRenderState) state).their_memorial$getCustomName();

		if (customName != null) {
			String adjustedName = customName.toLowerCase(Locale.ROOT).replace(' ', '_');
			Identifier textureLocation = Identifier.fromNamespaceAndPath("minecraft", "textures/entity/parrot/" + adjustedName + ".png");

			if (Minecraft.getInstance().getResourceManager().getResource(textureLocation).isPresent()) {
				cir.setReturnValue(textureLocation);
			}
		}
	}
}