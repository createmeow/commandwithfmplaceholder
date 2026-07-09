package dev.createmeow.cowfmpe.mixin;

import dev.anye.mc.reality_value.client.gui.PlayerExHudRenderer;
import dev.createmeow.cowfmpe.config.ModConfig;
import net.neoforged.neoforge.client.event.RegisterGuiLayersEvent;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(PlayerExHudRenderer.class)
public class RealityValueHudMixin {
    @Inject(method = "register", at = @At("HEAD"), cancellable = true, remap = false)
    private static void onRegister(RegisterGuiLayersEvent event, CallbackInfo ci) {
        if (ModConfig.hideRealityValueNativeUI()) {
            ci.cancel();
        }
    }
}
