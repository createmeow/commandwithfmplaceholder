package dev.createmeow.cowfmpe.placeholder;

import com.momosoftworks.coldsweat.api.util.Temperature;
import de.keksuccino.fancymenu.customization.placeholder.DeserializedPlaceholderString;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import org.jetbrains.annotations.NotNull;

public class ColdsweatPlaceholder extends AbstractWorldFalseableFloatPlaceholder {
    public ColdsweatPlaceholder() {
        super("current_player_coldsweat");
    }

    @Override
    protected float getFloatValue(@NotNull LocalPlayer player, @NotNull ClientLevel level) {
        return (float) Temperature.get(player, Temperature.Trait.CORE);
    }

    @Override
    @NotNull
    protected String getLocalizationBase() {
        return "fancymenu.placeholders.world.current_player_coldsweat";
    }
}