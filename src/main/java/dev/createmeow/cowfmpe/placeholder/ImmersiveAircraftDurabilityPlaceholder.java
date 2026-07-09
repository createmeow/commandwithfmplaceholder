package dev.createmeow.cowfmpe.placeholder;

import immersive_aircraft.entity.AircraftEntity;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.entity.Entity;
import org.jetbrains.annotations.NotNull;

public class ImmersiveAircraftDurabilityPlaceholder extends AbstractWorldFalseableFloatPlaceholder {
    public ImmersiveAircraftDurabilityPlaceholder() {
        super("current_player_immersive_aircraft_durability");
    }

    @Override
    protected float getFloatValue(@NotNull LocalPlayer player, @NotNull ClientLevel level) {
        Entity vehicle = player.getVehicle();
        if (vehicle instanceof AircraftEntity aircraft) {
            return aircraft.getHealth() * 100f;
        }
        return 0f;
    }

    @Override
    @NotNull
    protected String getLocalizationBase() {
        return "fancymenu.placeholders.world.current_player_immersive_aircraft_durability";
    }
}