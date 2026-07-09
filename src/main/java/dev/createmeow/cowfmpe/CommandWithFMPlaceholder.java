package dev.createmeow.cowfmpe;

import dev.createmeow.cowfmpe.config.ModConfig;
import dev.createmeow.cowfmpe.compat.ModCompat;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig.Type;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.fml.loading.FMLEnvironment;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Mod(CommandWithFMPlaceholder.MOD_ID)
public class CommandWithFMPlaceholder {
    public static final String MOD_ID = "commandwithfmplaceholder";
    public static final Logger LOGGER = LoggerFactory.getLogger("CommandWithFMPlaceholder");

    public CommandWithFMPlaceholder(IEventBus modBus, ModContainer modContainer) {
        modContainer.registerConfig(Type.COMMON, ModConfig.SPEC, MOD_ID + "-common.toml");
        modBus.addListener(this::commonSetup);
        if (FMLEnvironment.dist.isClient()) {
            modBus.addListener(ClientSetup::onClientSetup);
        }
        ModCompat.init();
    }

    private void commonSetup(FMLCommonSetupEvent event) {
        LOGGER.info("CommandWithFMPlaceholder initialized");
        ModCompat.logLoadedMods();
    }
}
