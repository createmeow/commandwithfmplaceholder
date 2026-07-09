package dev.createmeow.cowfmpe.placeholder;

import de.keksuccino.fancymenu.customization.placeholder.DeserializedPlaceholderString;
import de.keksuccino.fancymenu.customization.placeholder.placeholders.world.AbstractWorldFloatPlaceholder;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import org.jetbrains.annotations.NotNull;

public abstract class AbstractWorldFalseableFloatPlaceholder extends AbstractWorldFloatPlaceholder {
    public AbstractWorldFalseableFloatPlaceholder(@NotNull String identifier) {
        super(identifier);
    }

    @Override
    public String getReplacementFor(DeserializedPlaceholderString dps) {
        try {
            ClientLevel level = getLevel();
            LocalPlayer player = getPlayer();
            if (level != null && player != null) {
                return String.valueOf(getFloatValue(player, level));
            }
            return "false";
        } catch (Exception ex) {
            return "false";
        }
    }
}