package dev.createmeow.cowfmpe.placeholder;

import de.keksuccino.fancymenu.customization.placeholder.DeserializedPlaceholderString;
import de.keksuccino.fancymenu.customization.placeholder.placeholders.world.AbstractWorldPlaceholder;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public abstract class AbstractWorldPercentagePlaceholder extends AbstractWorldPlaceholder {
    protected abstract float getCurrentFloatValue(@NotNull LocalPlayer localPlayer, @NotNull ClientLevel clientLevel);

    protected abstract float getMaxFloatValue(@NotNull LocalPlayer localPlayer, @NotNull ClientLevel clientLevel);

    public AbstractWorldPercentagePlaceholder(@NotNull String identifier) {
        super(identifier);
    }

    @Override
    public String getReplacementFor(DeserializedPlaceholderString dps) {
        try {
            ClientLevel level = getLevel();
            LocalPlayer player = getPlayer();
            if (level == null || player == null) {
                return "0";
            }
            float max = getMaxFloatValue(player, level);
            if (max == 0.0f) {
                return "0";
            }
            float current = getCurrentFloatValue(player, level);
            float f = (current / max) * 100.0f;
            return String.valueOf((int) f);
        } catch (Exception ex) {
            return "0";
        }
    }

    @Override
    @Nullable
    public List<String> getValueNames() {
        return null;
    }

    @Override
    @NotNull
    public DeserializedPlaceholderString getDefaultPlaceholderString() {
        return new DeserializedPlaceholderString(getIdentifier(), null, "");
    }
}