package dev.createmeow.cowfmpe.mixin;

import dev.createmeow.cowfmpe.config.ModConfig;
import immersive_aircraft.neoforge.NeoForgeOverlayRenderer;
import net.neoforged.neoforge.client.event.RegisterGuiLayersEvent;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(NeoForgeOverlayRenderer.class)
public class ImmersiveAircraftOverlayMixin {
    @Inject(method = "registerGuiOverlays", at = @At("HEAD"), cancellable = true, remap = false)
    private static void onRegisterGuiOverlays(RegisterGuiLayersEvent event, CallbackInfo ci) {
        if (ModConfig.hideImmersiveAircraftNativeUI()) {
            ci.cancel();
        }
    }
}
