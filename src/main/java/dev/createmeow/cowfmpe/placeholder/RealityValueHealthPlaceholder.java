package dev.createmeow.cowfmpe.placeholder;

import dev.anye.mc.reality_value.cap.ClientPlayerExData;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import org.jetbrains.annotations.NotNull;

public class RealityValueHealthPlaceholder extends AbstractWorldFalseableFloatPlaceholder {
    public RealityValueHealthPlaceholder() {
        super("current_player_realityvaluehealthy");
    }

    @Override
    protected float getFloatValue(@NotNull LocalPlayer player, @NotNull ClientLevel level) {
        return ClientPlayerExData.getHealth();
    }

    @Override
    @NotNull
    protected String getLocalizationBase() {
        return "fancymenu.placeholders.world.current_player_realityvaluehealthy";
    }
}