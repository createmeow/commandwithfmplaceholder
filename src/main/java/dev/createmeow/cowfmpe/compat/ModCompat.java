package dev.createmeow.cowfmpe.compat;

import dev.createmeow.cowfmpe.CommandWithFMPlaceholder;
import net.neoforged.fml.ModList;

public class ModCompat {
    public static final String COLD_SWEAT_ID = "cold_sweat";
    public static final String THIRST_ID = "thirst";
    public static final String REALITY_VALUE_ID = "reality_value";
    public static final String IMMERSIVE_AIRCRAFT_ID = "immersive_aircraft";
    public static final String NUMISMATIC_OVERHAUL_ID = "numismaticoverhaul";
    public static final String FANCYMENU_ID = "fancymenu";
    public static final String CM_PLUGINS_ID = "cm_plugins";

    private static boolean coldSweatLoaded;
    private static boolean thirstLoaded;
    private static boolean realityValueLoaded;
    private static boolean immersiveAircraftLoaded;
    private static boolean numismaticOverhaulLoaded;
    private static boolean fancyMenuLoaded;
    private static boolean cmPluginsLoaded;

    public static void init() {
        coldSweatLoaded = ModList.get().isLoaded(COLD_SWEAT_ID);
        thirstLoaded = ModList.get().isLoaded(THIRST_ID);
        realityValueLoaded = ModList.get().isLoaded(REALITY_VALUE_ID);
        immersiveAircraftLoaded = ModList.get().isLoaded(IMMERSIVE_AIRCRAFT_ID);
        numismaticOverhaulLoaded = ModList.get().isLoaded(NUMISMATIC_OVERHAUL_ID);
        fancyMenuLoaded = ModList.get().isLoaded(FANCYMENU_ID);
        cmPluginsLoaded = ModList.get().isLoaded(CM_PLUGINS_ID);
    }

    public static void logLoadedMods() {
        CommandWithFMPlaceholder.LOGGER.info("Mod compatibility check:");
        CommandWithFMPlaceholder.LOGGER.info("  Cold Sweat: {}", coldSweatLoaded);
        CommandWithFMPlaceholder.LOGGER.info("  ThirstWasTaken: {}", thirstLoaded);
        CommandWithFMPlaceholder.LOGGER.info("  RealityValue: {}", realityValueLoaded);
        CommandWithFMPlaceholder.LOGGER.info("  ImmersiveAircraft: {}", immersiveAircraftLoaded);
        CommandWithFMPlaceholder.LOGGER.info("  NumismaticOverhaul: {}", numismaticOverhaulLoaded);
        CommandWithFMPlaceholder.LOGGER.info("  FancyMenu: {}", fancyMenuLoaded);
        CommandWithFMPlaceholder.LOGGER.info("  CmPlugins: {}", cmPluginsLoaded);
    }

    public static boolean isColdSweatLoaded() { return coldSweatLoaded; }
    public static boolean isThirstLoaded() { return thirstLoaded; }
    public static boolean isRealityValueLoaded() { return realityValueLoaded; }
    public static boolean isImmersiveAircraftLoaded() { return immersiveAircraftLoaded; }
    public static boolean isNumismaticOverhaulLoaded() { return numismaticOverhaulLoaded; }
    public static boolean isFancyMenuLoaded() { return fancyMenuLoaded; }
    public static boolean isCmPluginsLoaded() { return cmPluginsLoaded; }
}