package io.github.tobyrue.their_memorial.mixin;

import io.github.tobyrue.their_memorial.CustomNameRenderState;
import net.minecraft.client.renderer.entity.state.HorseRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

@Mixin(HorseRenderState.class)
public class HorseRenderStateMixin implements CustomNameRenderState {
    @Unique
    private String customName = null;

    @Override
    public String their_memorial$getCustomName() {
        return this.customName;
    }

    @Override
    public void their_memorial$setCustomName(String name) {
        this.customName = name;
    }
}