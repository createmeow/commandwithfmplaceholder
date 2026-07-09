package dev.createmeow.cowfmpe.placeholder;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import de.keksuccino.fancymenu.customization.placeholder.DeserializedPlaceholderString;
import de.keksuccino.fancymenu.customization.placeholder.placeholders.world.AbstractWorldPlaceholder;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import org.jetbrains.annotations.NotNull;
import tallestred.numismaticoverhaul.cap.CurrencyHolder;

import java.util.List;

public class NumismaticOverhaulPlaceholder extends AbstractWorldPlaceholder {
    public NumismaticOverhaulPlaceholder() {
        super("current_player_numismaticoverhaul");
    }

    @Override
    public String getReplacementFor(DeserializedPlaceholderString dps) {
        try {
            ClientLevel level = getLevel();
            LocalPlayer player = getPlayer();
            if (level == null || player == null) {
                return "false";
            }

            long rawValue = CurrencyHolder.getValue(player);

            // Parse type from the raw placeholder string directly
            // FancyMenu's values map may not populate correctly in all cases
            String type = null;
            try {
                JsonObject json = JsonParser.parseString(dps.placeholderString).getAsJsonObject();
                if (json.has("type")) {
                    type = json.get("type").getAsString();
                }
            } catch (Exception ignored) {
                // Fallback to FancyMenu's values map if direct parsing fails
                type = dps.values.get("type");
            }

            if (type == null) {
                return String.valueOf(rawValue);
            }

            long gold = rawValue / 10000;
            long silver = (rawValue % 10000) / 100;
            long bronze = rawValue % 100;

            return switch (type) {
                case "gold" -> String.valueOf(gold);
                case "silver" -> String.valueOf(silver);
                case "bronze" -> String.valueOf(bronze);
                case "all" -> String.valueOf(rawValue);
                default -> String.valueOf(rawValue);
            };
        } catch (Exception ex) {
            return "false";
        }
    }

    @Override
    @NotNull
    protected String getLocalizationBase() {
        return "fancymenu.placeholders.world.current_player_numismaticoverhaul";
    }

    @Override
    public List<String> getValueNames() {
        return List.of("type");
    }

    @Override
    @NotNull
    public DeserializedPlaceholderString getDefaultPlaceholderString() {
        return new DeserializedPlaceholderString(getIdentifier(), null, "");
    }
}