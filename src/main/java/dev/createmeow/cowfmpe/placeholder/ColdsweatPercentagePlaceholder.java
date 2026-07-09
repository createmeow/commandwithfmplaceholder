package dev.createmeow.cowfmpe.placeholder;

import com.momosoftworks.coldsweat.api.util.Temperature;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import org.jetbrains.annotations.NotNull;

public class ColdsweatPercentagePlaceholder extends AbstractWorldPercentagePlaceholder {
    private static final float MAX_TEMP = 100f;
    private static final float MIN_TEMP = -100f;

    public ColdsweatPercentagePlaceholder() {
        super("current_player_coldsweat_percent");
    }

    @Override
    protected float getCurrentFloatValue(@NotNull LocalPlayer player, @NotNull ClientLevel level) {
        float temp = (float) Temperature.get(player, Temperature.Trait.CORE);
        return Math.max(0, Math.min(100, (temp - MIN_TEMP) / (MAX_TEMP - MIN_TEMP) * 100f));
    }

    @Override
    protected float getMaxFloatValue(@NotNull LocalPlayer player, @NotNull ClientLevel level) {
        return 100f;
    }

    @Override
    @NotNull
    protected String getLocalizationBase() {
        return "fancymenu.placeholders.world.current_player_coldsweat_percent";
    }
}