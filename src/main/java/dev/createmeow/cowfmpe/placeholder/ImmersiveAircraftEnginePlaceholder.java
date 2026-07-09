package dev.createmeow.cowfmpe.placeholder;

import immersive_aircraft.entity.AircraftEntity;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.entity.Entity;
import org.jetbrains.annotations.NotNull;

public class ImmersiveAircraftEnginePlaceholder extends AbstractWorldFalseableFloatPlaceholder {
    public ImmersiveAircraftEnginePlaceholder() {
        super("current_player_immersive_aircraft_engine");
    }

    @Override
    protected float getFloatValue(@NotNull LocalPlayer player, @NotNull ClientLevel level) {
        Entity vehicle = player.getVehicle();
        if (vehicle instanceof AircraftEntity aircraft) {
            return aircraft.getEnginePower();
        }
        return 0f;
    }

    @Override
    @NotNull
    protected String getLocalizationBase() {
        return "fancymenu.placeholders.world.current_player_immersive_aircraft_engine";
    }
}