package dev.createmeow.cowfmpe.mixin;

import com.momosoftworks.coldsweat.client.gui.Overlays;
import dev.createmeow.cowfmpe.config.ModConfig;
import net.neoforged.neoforge.client.event.RegisterGuiLayersEvent;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Overlays.class)
public class ColdSweatOverlaysMixin {
    @Inject(method = "registerOverlays", at = @At("HEAD"), cancellable = true, remap = false)
    private static void onRegisterOverlays(RegisterGuiLayersEvent event, CallbackInfo ci) {
        if (ModConfig.hideColdSweatNativeUI()) {
            ci.cancel();
        }
    }
}
