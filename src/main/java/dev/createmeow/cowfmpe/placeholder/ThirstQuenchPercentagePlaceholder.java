package dev.createmeow.cowfmpe.placeholder;

import dev.ghen.thirst.foundation.common.capability.IThirst;
import dev.ghen.thirst.foundation.common.capability.ModAttachment;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import org.jetbrains.annotations.NotNull;

public class ThirstQuenchPercentagePlaceholder extends AbstractWorldPercentagePlaceholder {
    private static final float MAX_QUENCH = 10f;

    public ThirstQuenchPercentagePlaceholder() {
        super("current_player_thirstwastaken_quench_percent");
    }

    @Override
    protected float getCurrentFloatValue(@NotNull LocalPlayer player, @NotNull ClientLevel level) {
        IThirst thirst = player.getData(ModAttachment.PLAYER_THIRST);
        return thirst != null ? thirst.getQuenched() : 0;
    }

    @Override
    protected float getMaxFloatValue(@NotNull LocalPlayer player, @NotNull ClientLevel level) {
        return MAX_QUENCH;
    }

    @Override
    @NotNull
    protected String getLocalizationBase() {
        return "fancymenu.placeholders.world.current_player_thirstwastaken_quench_percent";
    }
}
