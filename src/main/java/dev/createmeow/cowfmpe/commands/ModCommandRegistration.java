package dev.createmeow.cowfmpe.commands;

import com.mojang.brigadier.CommandDispatcher;
import dev.createmeow.cowfmpe.CommandWithFMPlaceholder;
import dev.createmeow.cowfmpe.compat.ModCompat;
import dev.createmeow.cowfmpe.config.ModConfig;
import net.minecraft.commands.CommandSourceStack;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.RegisterCommandsEvent;

@EventBusSubscriber(modid = CommandWithFMPlaceholder.MOD_ID)
public class ModCommandRegistration {

    @SubscribeEvent
    public static void onRegisterCommands(RegisterCommandsEvent event) {
        CommandDispatcher<CommandSourceStack> dispatcher = event.getDispatcher();

        // Cold Sweat command
        if (ModCompat.isColdSweatLoaded() && ModConfig.enableColdSweatCommand()) {
            ColdSweatCommand.register(dispatcher);
            CommandWithFMPlaceholder.LOGGER.info("Registered /coldsweat command");
        }

        // Thirst command
        if (ModCompat.isThirstLoaded() && ModConfig.enableThirstCommand()) {
            ThirstCommand.register(dispatcher);
            CommandWithFMPlaceholder.LOGGER.info("Registered /thirst command");
        }

        // RealityValue command
        if (ModCompat.isRealityValueLoaded() && ModConfig.enableRealityValueCommand()) {
            RealityValueCommand.register(dispatcher);
            CommandWithFMPlaceholder.LOGGER.info("Registered /realityvalue command");
        }

        // NumismaticOverhaul command
        if (ModCompat.isNumismaticOverhaulLoaded() && ModConfig.enableNumismaticOverhaulCommand()) {
            NumismaticOverhaulCommand.register(dispatcher);
            CommandWithFMPlaceholder.LOGGER.info("Registered /numismaticoverhaul command");
        }
    }
}