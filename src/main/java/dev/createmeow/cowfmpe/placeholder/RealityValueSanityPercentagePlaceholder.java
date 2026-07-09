package dev.createmeow.cowfmpe.placeholder;

import dev.anye.mc.reality_value.cap.ClientPlayerExData;
import dev.anye.mc.reality_value.cap.PlayerExCap;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import org.jetbrains.annotations.NotNull;

public class RealityValueSanityPercentagePlaceholder extends AbstractWorldPercentagePlaceholder {
    public RealityValueSanityPercentagePlaceholder() {
        super("current_player_realityvaluesanity_percent");
    }

    @Override
    protected float getCurrentFloatValue(@NotNull LocalPlayer player, @NotNull ClientLevel level) {
        return ClientPlayerExData.getSanity();
    }

    @Override
    protected float getMaxFloatValue(@NotNull LocalPlayer player, @NotNull ClientLevel level) {
        return PlayerExCap.DefaultMaxSanity;
    }

    @Override
    @NotNull
    protected String getLocalizationBase() {
        return "fancymenu.placeholders.world.current_player_realityvaluesanity_percent";
    }
}