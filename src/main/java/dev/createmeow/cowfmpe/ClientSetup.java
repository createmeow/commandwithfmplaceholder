package dev.createmeow.cowfmpe;

import dev.createmeow.cowfmpe.placeholder.ModPlaceholderRegistration;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;

public class ClientSetup {
    public static void onClientSetup(FMLClientSetupEvent event) {
        ModPlaceholderRegistration.registerAll();
    }
}
