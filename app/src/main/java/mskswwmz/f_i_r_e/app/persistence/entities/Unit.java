package mskswwmz.f_i_r_e.app.persistence.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.util.List;
import java.util.Objects;
import java.util.Set;

@Entity
@Table(name = "unit")
@FieldDefaults(level = AccessLevel.PRIVATE)
@AllArgsConstructor
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Getter
public class Unit {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    Integer id;

    @NotNull
    @Column(name = "name", nullable = false)
    String name;

    @NotNull
    @Column(name = "location", nullable = false)
    String location;

    @OneToMany(mappedBy = "unit")
    Set<Firefighter> firefighters;

    @OneToMany(mappedBy = "unit")
    Set<Vehicle> vehicles;

    @OneToMany(mappedBy = "unit")
    Set<IncidentDeployment> incidentHistory;

    public void addFirefighter(Firefighter f) {
        firefighters.add(f);
        f.setUnit(this);
    }

    public void removeFirefighter(Firefighter f) {
        firefighters.remove(f);
        f.setUnit(null);
    }

    public void addVehicle(Vehicle v) {
        vehicles.add(v);
        v.setUnit(this);
    }

    public void removeVehicle(Vehicle v) {
        vehicles.remove(v);
        v.setUnit(null);
    }

    public void addIncidentDeployment(IncidentDeployment i) {
        incidentHistory.add(i);
        i.setUnit(this);
    }

    public void removeIncidentDeployment(IncidentDeployment i) {
        incidentHistory.remove(i);
        i.setUnit(null);
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Unit unit = (Unit) o;
        return Objects.equals(getId(), unit.getId());
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(getId());
    }
}