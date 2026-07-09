package dev.createmeow.cowfmpe.placeholder;

import de.keksuccino.fancymenu.customization.placeholder.PlaceholderRegistry;
import dev.createmeow.cowfmpe.CommandWithFMPlaceholder;
import dev.createmeow.cowfmpe.compat.ModCompat;
import dev.createmeow.cowfmpe.config.ModConfig;

public class ModPlaceholderRegistration {

    public static void registerAll() {
        if (!ModCompat.isFancyMenuLoaded()) {
            CommandWithFMPlaceholder.LOGGER.info("FancyMenu not loaded, skipping placeholder registration");
            return;
        }

        // Cold Sweat placeholders
        if (ModCompat.isColdSweatLoaded() && ModConfig.enableColdSweatPlaceholders()) {
            PlaceholderRegistry.register(new ColdsweatPlaceholder());
            PlaceholderRegistry.register(new ColdsweatPercentagePlaceholder());
            CommandWithFMPlaceholder.LOGGER.info("Registered Cold Sweat placeholders");
        }

        // ThirstWasTaken placeholders
        if (ModCompat.isThirstLoaded() && ModConfig.enableThirstPlaceholders()) {
            PlaceholderRegistry.register(new ThirstPlaceholder());
            PlaceholderRegistry.register(new ThirstPercentagePlaceholder());
            PlaceholderRegistry.register(new ThirstQuenchPlaceholder());
            PlaceholderRegistry.register(new ThirstQuenchPercentagePlaceholder());
            CommandWithFMPlaceholder.LOGGER.info("Registered ThirstWasTaken placeholders");
        }

        // RealityValue placeholders
        if (ModCompat.isRealityValueLoaded() && ModConfig.enableRealityValuePlaceholders()) {
            PlaceholderRegistry.register(new RealityValueSanityPlaceholder());
            PlaceholderRegistry.register(new RealityValueSanityPercentagePlaceholder());
            PlaceholderRegistry.register(new RealityValueHealthPlaceholder());
            PlaceholderRegistry.register(new RealityValueHealthPercentagePlaceholder());
            CommandWithFMPlaceholder.LOGGER.info("Registered RealityValue placeholders");
        }

        // Immersive Aircraft placeholders
        if (ModCompat.isImmersiveAircraftLoaded() && ModConfig.enableImmersiveAircraftPlaceholders()) {
            PlaceholderRegistry.register(new ImmersiveAircraftDurabilityPlaceholder());
            PlaceholderRegistry.register(new ImmersiveAircraftEnginePlaceholder());
            CommandWithFMPlaceholder.LOGGER.info("Registered Immersive Aircraft placeholders");
        }

        // NumismaticOverhaul placeholders
        if (ModCompat.isNumismaticOverhaulLoaded() && ModConfig.enableNumismaticOverhaulPlaceholders()) {
            PlaceholderRegistry.register(new NumismaticOverhaulPlaceholder());
            CommandWithFMPlaceholder.LOGGER.info("Registered NumismaticOverhaul placeholders");
        }
    }
}