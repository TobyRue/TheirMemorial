package io.github.tobyrue.their_memorial.mixin;

import io.github.tobyrue.their_memorial.CustomNameRenderState;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.entity.RabbitRenderer;
import net.minecraft.client.renderer.entity.state.RabbitRenderState;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.animal.rabbit.Rabbit;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.Locale;

@Mixin(RabbitRenderer.class)
public class RabbitRendererMixin {
	@Inject(at = @At("TAIL"), method = "extractRenderState(Lnet/minecraft/world/entity/animal/rabbit/Rabbit;Lnet/minecraft/client/renderer/entity/state/RabbitRenderState;F)V")
	private void their_memorial$extractRenderState(Rabbit entity, RabbitRenderState state, float partialTicks, CallbackInfo ci) {
		CustomNameRenderState renderState = (CustomNameRenderState) state;
		if (entity.hasCustomName() && entity.getCustomName() != null) {
			renderState.their_memorial$setCustomName(entity.getCustomName().getString());
		} else {
			renderState.their_memorial$setCustomName(null);
		}
	}

	@Inject(at = @At("HEAD"), method = "getTextureLocation(Lnet/minecraft/client/renderer/entity/state/RabbitRenderState;)Lnet/minecraft/resources/Identifier;", cancellable = true)
	private void their_memorial$getTextureLocation(RabbitRenderState state, CallbackInfoReturnable<Identifier> cir) {
		String customName = ((CustomNameRenderState) state).their_memorial$getCustomName();

		if (customName != null) {
			if (!state.isBaby) {
				String adjustedName = customName.toLowerCase(Locale.ROOT).replace(' ', '_');
				Identifier textureLocation = Identifier.fromNamespaceAndPath("minecraft", "textures/entity/rabbit/" + adjustedName + ".png");

				if (Minecraft.getInstance().getResourceManager().getResource(textureLocation).isPresent()) {
					cir.setReturnValue(textureLocation);
				}
			} else {
				String adjustedName = customName.toLowerCase(Locale.ROOT).replace(' ', '_');
				Identifier textureLocation = Identifier.fromNamespaceAndPath("minecraft", "textures/entity/rabbit/" + adjustedName + "_baby.png");

				if (Minecraft.getInstance().getResourceManager().getResource(textureLocation).isPresent()) {
					cir.setReturnValue(textureLocation);
				}
			}
		}
	}
}