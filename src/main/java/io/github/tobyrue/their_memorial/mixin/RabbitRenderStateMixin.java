package io.github.tobyrue.their_memorial.mixin;

import io.github.tobyrue.their_memorial.CustomNameRenderState;
import net.minecraft.client.renderer.entity.state.ParrotRenderState;
import net.minecraft.client.renderer.entity.state.RabbitRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

@Mixin(RabbitRenderState.class)
public class RabbitRenderStateMixin implements CustomNameRenderState {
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