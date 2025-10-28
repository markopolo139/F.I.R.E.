package mskswwmz.f_i_r_e.app.entities;

import lombok.AccessLevel;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.experimental.FieldDefaults;

import mskswwmz.f_i_r_e.businness.entities.Vehicle;
import mskswwmz.f_i_r_e.businness.value.VehicleOffroadCapability;
import mskswwmz.f_i_r_e.businness.value.VehicleType;

@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@EqualsAndHashCode(callSuper = true)
@Getter
public class AppVehicle extends Vehicle {
    Integer id;

    public AppVehicle(Integer id, VehicleType type, VehicleOffroadCapability offroadCapability) {
        super(type, offroadCapability);
        this.id = id;
    }
}
