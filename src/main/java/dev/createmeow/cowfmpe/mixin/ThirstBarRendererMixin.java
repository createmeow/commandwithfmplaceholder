package dev.createmeow.cowfmpe.mixin;

import dev.createmeow.cowfmpe.config.ModConfig;
import dev.ghen.thirst.foundation.gui.ThirstBarRenderer;
import dev.ghen.thirst.foundation.gui.RenderGuiEvent;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ThirstBarRenderer.class)
public class ThirstBarRendererMixin {
    @Inject(method = "onBeginRenderAir", at = @At("HEAD"), cancellable = true, remap = false)
    private static void onOnBeginRenderAir(RenderGuiEvent.Pre event, CallbackInfo ci) {
        if (ModConfig.hideThirstNativeUI()) {
            ci.cancel();
        }
    }
}
