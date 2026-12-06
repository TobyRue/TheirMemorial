package io.github.tobyrue.their_memorial.mixin;

import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.entity.CatRenderer;
import net.minecraft.client.renderer.entity.state.CatRenderState;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.animal.feline.Cat;
import net.minecraft.world.entity.animal.feline.CatVariant;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.List;
import java.util.Locale;

@Mixin(CatRenderer.class)
public class CatRendererMixin {
	@Inject(at = @At("TAIL"), method = "extractRenderState(Lnet/minecraft/world/entity/animal/feline/Cat;Lnet/minecraft/client/renderer/entity/state/CatRenderState;F)V")
	private void their_memorial$extractRenderState(Cat entity, CatRenderState state, float partialTicks, CallbackInfo ci) {
		if (entity.hasCustomName() && entity.getCustomName() != null) {
			String name = entity.getCustomName().getString();
			String adjustedName = name.toLowerCase(Locale.ROOT).replace(' ', '_');
			if (!state.isBaby) {

				String path = entity.getVariant().value().assetInfo(false).texturePath().getPath();
				path = path.substring(0, path.lastIndexOf('/') + 1);

				Identifier textureLocation = Identifier.fromNamespaceAndPath("minecraft", path + adjustedName + ".png");
				if (Minecraft.getInstance().getResourceManager().getResource(textureLocation).isPresent()) {
					state.texture = textureLocation;
				}
			} else {
				String path = entity.getVariant().value().assetInfo(true).texturePath().getPath();
				path = path.substring(0, path.lastIndexOf('/') + 1);
				Identifier textureLocation = Identifier.fromNamespaceAndPath("minecraft", path + adjustedName + "_baby.png");

				if (Minecraft.getInstance().getResourceManager().getResource(textureLocation).isPresent()) {
					state.texture = textureLocation;
				}
			}
		}
	}
}