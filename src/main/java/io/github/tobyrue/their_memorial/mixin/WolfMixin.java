package io.github.tobyrue.their_memorial.mixin;

import net.minecraft.client.Minecraft;
import net.minecraft.core.Holder;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.animal.wolf.Wolf;
import net.minecraft.world.entity.animal.wolf.WolfVariant;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.Locale;

@Mixin(Wolf.class)
public class WolfMixin {
	@Shadow
	private Holder<WolfVariant> getVariant() {
		throw new AssertionError();
	}

	@Inject(at = @At("HEAD"), method = "getTexture", cancellable = true)
	private void their_memorial$getTexture(CallbackInfoReturnable<Identifier> cir) {
		Wolf entity = (Wolf) (Object) this;
		if (entity.hasCustomName() && entity.getCustomName() != null) {
			String name = entity.getCustomName().getString();
			String adjustedName = name.toLowerCase(Locale.ROOT).replace(' ', '_');

			WolfVariant variant = this.getVariant().value();
			WolfVariant.AssetInfo assetInfo = entity.isBaby() ? variant.babyInfo() : variant.adultInfo();


			if (entity.isTame()) {
				if (entity.isBaby()) {
					String path = assetInfo.tame().texturePath().getPath();
					path = path.substring(0, path.lastIndexOf('/') + 1);

					Identifier textureLocation = Identifier.fromNamespaceAndPath("minecraft", path + adjustedName + "_tame_baby.png");
					if (Minecraft.getInstance().getResourceManager().getResource(textureLocation).isPresent()) {
						cir.setReturnValue(textureLocation);
					}
				} else {
					String path = assetInfo.tame().texturePath().getPath();
					path = path.substring(0, path.lastIndexOf('/') + 1);

					Identifier textureLocation = Identifier.fromNamespaceAndPath("minecraft", path + adjustedName + "_tame.png");
					if (Minecraft.getInstance().getResourceManager().getResource(textureLocation).isPresent()) {
						cir.setReturnValue(textureLocation);
					}
				}
			} else if (entity.isAngry()) {
				if (entity.isBaby()) {
					String path = assetInfo.angry().texturePath().getPath();
					path = path.substring(0, path.lastIndexOf('/') + 1);

					Identifier textureLocation = Identifier.fromNamespaceAndPath("minecraft", path + adjustedName + "_angry_baby.png");
					if (Minecraft.getInstance().getResourceManager().getResource(textureLocation).isPresent()) {
						cir.setReturnValue(textureLocation);
					}
				} else {
					String path = assetInfo.angry().texturePath().getPath();
					path = path.substring(0, path.lastIndexOf('/') + 1);

					Identifier textureLocation = Identifier.fromNamespaceAndPath("minecraft", path + adjustedName + "_angry.png");
					if (Minecraft.getInstance().getResourceManager().getResource(textureLocation).isPresent()) {
						cir.setReturnValue(textureLocation);
					}
				}
			} else {
				if (entity.isBaby()) {
					String path = assetInfo.wild().texturePath().getPath();
					path = path.substring(0, path.lastIndexOf('/') + 1);

					Identifier textureLocation = Identifier.fromNamespaceAndPath("minecraft", path + adjustedName + "_baby.png");
					if (Minecraft.getInstance().getResourceManager().getResource(textureLocation).isPresent()) {
						cir.setReturnValue(textureLocation);
					}
				} else {
					String path = assetInfo.wild().texturePath().getPath();
					path = path.substring(0, path.lastIndexOf('/') + 1);

					Identifier textureLocation = Identifier.fromNamespaceAndPath("minecraft", path + adjustedName + ".png");
					if (Minecraft.getInstance().getResourceManager().getResource(textureLocation).isPresent()) {
						cir.setReturnValue(textureLocation);
					}
				}
			}
		}
	}
}