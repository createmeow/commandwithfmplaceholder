package dev.createmeow.cowfmpe.config;

import net.neoforged.neoforge.common.ModConfigSpec;
import org.apache.commons.lang3.tuple.Pair;

public class ModConfig {
    public static final ModConfigSpec SPEC;
    private static final ModConfig INSTANCE;

    static {
        Pair<ModConfig, ModConfigSpec> pair = new ModConfigSpec.Builder().configure(ModConfig::new);
        SPEC = pair.getRight();
        INSTANCE = pair.getLeft();
    }

    // Command toggles
    public final ModConfigSpec.BooleanValue enableColdSweatCommand;
    public final ModConfigSpec.BooleanValue enableThirstCommand;
    public final ModConfigSpec.BooleanValue enableRealityValueCommand;
    public final ModConfigSpec.BooleanValue enableNumismaticOverhaulCommand;

    // Placeholder toggles
    public final ModConfigSpec.BooleanValue enableColdSweatPlaceholders;
    public final ModConfigSpec.BooleanValue enableThirstPlaceholders;
    public final ModConfigSpec.BooleanValue enableRealityValuePlaceholders;
    public final ModConfigSpec.BooleanValue enableImmersiveAircraftPlaceholders;
    public final ModConfigSpec.BooleanValue enableNumismaticOverhaulPlaceholders;

    // Disable original mod commands
    public final ModConfigSpec.BooleanValue disableRealityValueOriginalCommand;
    public final ModConfigSpec.BooleanValue disableNumismaticOverhaulOriginalCommand;

    // Hide native mod UI
    public final ModConfigSpec.BooleanValue hideColdSweatNativeUI;
    public final ModConfigSpec.BooleanValue hideThirstNativeUI;
    public final ModConfigSpec.BooleanValue hideRealityValueNativeUI;
    public final ModConfigSpec.BooleanValue hideImmersiveAircraftNativeUI;

    private ModConfig(ModConfigSpec.Builder builder) {
        builder.push("commands");
        enableColdSweatCommand = builder
                .comment("Enable /coldsweat command (requires Cold Sweat mod)")
                .define("enableColdSweatCommand", true);
        enableThirstCommand = builder
                .comment("Enable /thirst command (requires ThirstWasTaken mod)")
                .define("enableThirstCommand", true);
        enableRealityValueCommand = builder
                .comment("Enable /realityvalue command (requires RealityValue mod)")
                .define("enableRealityValueCommand", true);
        enableNumismaticOverhaulCommand = builder
                .comment("Enable /numismaticoverhaul command (requires NumismaticOverhaul mod)")
                .define("enableNumismaticOverhaulCommand", true);
        builder.pop();

        builder.push("placeholders");
        enableColdSweatPlaceholders = builder
                .comment("Enable Cold Sweat placeholders (requires FancyMenu and Cold Sweat)")
                .define("enableColdSweatPlaceholders", true);
        enableThirstPlaceholders = builder
                .comment("Enable ThirstWasTaken placeholders (requires FancyMenu and ThirstWasTaken)")
                .define("enableThirstPlaceholders", true);
        enableRealityValuePlaceholders = builder
                .comment("Enable RealityValue placeholders (requires FancyMenu and RealityValue)")
                .define("enableRealityValuePlaceholders", true);
        enableImmersiveAircraftPlaceholders = builder
                .comment("Enable Immersive Aircraft placeholders (requires FancyMenu and ImmersiveAircraft)")
                .define("enableImmersiveAircraftPlaceholders", true);
        enableNumismaticOverhaulPlaceholders = builder
                .comment("Enable NumismaticOverhaul placeholders (requires FancyMenu and NumismaticOverhaul)")
                .define("enableNumismaticOverhaulPlaceholders", true);
        builder.pop();

        builder.push("original_command_override");
        disableRealityValueOriginalCommand = builder
                .comment("Disable the original /setplayervalue command from RealityValue mod")
                .define("disableRealityValueOriginalCommand", true);
        disableNumismaticOverhaulOriginalCommand = builder
                .comment("Disable the original /setcoin command from CmPlugins mod\nNote: This is handled by CmPlugins mod, not this mod")
                .define("disableNumismaticOverhaulOriginalCommand", true);
        builder.pop();

        builder.push("hide_native_ui");
        hideColdSweatNativeUI = builder
                .comment("Hide Cold Sweat's native temperature HUD (requires Cold Sweat mod)")
                .define("hideColdSweatNativeUI", true);
        hideThirstNativeUI = builder
                .comment("Hide ThirstWasTaken's native thirst HUD (requires ThirstWasTaken mod)")
                .define("hideThirstNativeUI", true);
        hideRealityValueNativeUI = builder
                .comment("Hide RealityValue's native health/sanity HUD (requires RealityValue mod)")
                .define("hideRealityValueNativeUI", true);
        hideImmersiveAircraftNativeUI = builder
                .comment("Hide Immersive Aircraft's native aircraft HUD (requires Immersive Aircraft mod)")
                .define("hideImmersiveAircraftNativeUI", true);
        builder.pop();
    }

    public static boolean enableColdSweatCommand() { return INSTANCE.enableColdSweatCommand.get(); }
    public static boolean enableThirstCommand() { return INSTANCE.enableThirstCommand.get(); }
    public static boolean enableRealityValueCommand() { return INSTANCE.enableRealityValueCommand.get(); }
    public static boolean enableNumismaticOverhaulCommand() { return INSTANCE.enableNumismaticOverhaulCommand.get(); }

    public static boolean enableColdSweatPlaceholders() { return INSTANCE.enableColdSweatPlaceholders.get(); }
    public static boolean enableThirstPlaceholders() { return INSTANCE.enableThirstPlaceholders.get(); }
    public static boolean enableRealityValuePlaceholders() { return INSTANCE.enableRealityValuePlaceholders.get(); }
    public static boolean enableImmersiveAircraftPlaceholders() { return INSTANCE.enableImmersiveAircraftPlaceholders.get(); }
    public static boolean enableNumismaticOverhaulPlaceholders() { return INSTANCE.enableNumismaticOverhaulPlaceholders.get(); }

    public static boolean disableRealityValueOriginalCommand() { return INSTANCE.disableRealityValueOriginalCommand.get(); }
    public static boolean disableNumismaticOverhaulOriginalCommand() { return INSTANCE.disableNumismaticOverhaulOriginalCommand.get(); }

    public static boolean hideColdSweatNativeUI() { return INSTANCE.hideColdSweatNativeUI.get(); }
    public static boolean hideThirstNativeUI() { return INSTANCE.hideThirstNativeUI.get(); }
    public static boolean hideRealityValueNativeUI() { return INSTANCE.hideRealityValueNativeUI.get(); }
    public static boolean hideImmersiveAircraftNativeUI() { return INSTANCE.hideImmersiveAircraftNativeUI.get(); }
}