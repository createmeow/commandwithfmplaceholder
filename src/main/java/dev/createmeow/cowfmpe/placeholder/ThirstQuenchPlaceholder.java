package dev.createmeow.cowfmpe.placeholder;

import dev.ghen.thirst.foundation.common.capability.IThirst;
import dev.ghen.thirst.foundation.common.capability.ModAttachment;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import org.jetbrains.annotations.NotNull;

public class ThirstQuenchPlaceholder extends AbstractWorldFalseableFloatPlaceholder {
    public ThirstQuenchPlaceholder() {
        super("current_player_thirstwastaken_quench");
    }

    @Override
    protected float getFloatValue(@NotNull LocalPlayer player, @NotNull ClientLevel level) {
        IThirst thirst = player.getData(ModAttachment.PLAYER_THIRST);
        return thirst != null ? thirst.getQuenched() : 0;
    }

    @Override
    @NotNull
    protected String getLocalizationBase() {
        return "fancymenu.placeholders.world.current_player_thirstwastaken_quench";
    }
}
