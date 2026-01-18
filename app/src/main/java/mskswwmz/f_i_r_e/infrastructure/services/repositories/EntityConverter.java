package mskswwmz.f_i_r_e.infrastructure.services.repositories;

import lombok.experimental.UtilityClass;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.stream.Collectors;

import mskswwmz.f_i_r_e.app.entities.*;
import mskswwmz.f_i_r_e.infrastructure.persistence.entities.*;

@UtilityClass
public class EntityConverter {

    FirefighterEntity firefighterToEntity(AppFirefighter firefighter) {
        return new FirefighterEntity(firefighter.getId(), null, firefighter.getTrainings());
    }

    FirefighterEntity firefighterToEntity(AppFirefighter firefighter, UnitEntity unit) {
        return new FirefighterEntity(firefighter.getId(), unit, firefighter.getTrainings());
    }

    AppFirefighter firefighterFromEntity(FirefighterEntity entity) {
        return new AppFirefighter(entity.getId(), entity.getTrainings());
    }

    VehicleEntity vehicleToEntity(AppVehicle vehicle) {
        return new VehicleEntity(vehicle.getId(), null, vehicle.getType(), vehicle.getOffroadCapability());
    }

    VehicleEntity vehicleToEntity(AppVehicle vehicle,  UnitEntity unit) {
        return new VehicleEntity(vehicle.getId(), unit, vehicle.getType(), vehicle.getOffroadCapability());
    }

    AppVehicle vehicleFromEntity(VehicleEntity entity) {
        return new AppVehicle(entity.getId(), entity.getType(), entity.getOffroadCapability());
    }

    UnitStatisticsDispatchEstimationEntity unitStatisticsDispatchEstimationToEntity(AppUnitStatisticsDispatchEstimation estimation) {
        return new UnitStatisticsDispatchEstimationEntity(estimation.getId(), null, estimation.getTimeSlot(), estimation.getSeconds());
    }

    UnitStatisticsDispatchEstimationEntity unitStatisticsDispatchEstimationToEntity(
            AppUnitStatisticsDispatchEstimation estimation, UnitStatisticsEntity unitStatistics
    ) {
        return new UnitStatisticsDispatchEstimationEntity(estimation.getId(), unitStatistics, estimation.getTimeSlot(), estimation.getSeconds());
    }

    AppUnitStatisticsDispatchEstimation unitStatisticsDispatchEstimationFromEntity(UnitStatisticsDispatchEstimationEntity entity) {
        return new AppUnitStatisticsDispatchEstimation(entity.getId(), entity.getTimeSlot(), entity.getSeconds());
    }

    UnitStatisticsEntity unitStatisticsToEntity(AppUnitStatistics statistics) {
        UnitStatisticsEntity entity = new UnitStatisticsEntity(statistics.getId(), null, new HashSet<>());
        statistics.getDispatchEstimations().stream()
                .map(e -> unitStatisticsDispatchEstimationToEntity((AppUnitStatisticsDispatchEstimation) e))
                .forEach(entity::addDispatchEstimation);
        return entity;
    }

    UnitStatisticsEntity unitStatisticsToEntity(AppUnitStatistics statistics, UnitEntity unit) {
        UnitStatisticsEntity entity = new UnitStatisticsEntity(statistics.getId(), unit, new HashSet<>());
        statistics.getDispatchEstimations().stream()
                .map(e -> unitStatisticsDispatchEstimationToEntity((AppUnitStatisticsDispatchEstimation) e))
                .forEach(entity::addDispatchEstimation);
        return entity;
    }

    AppUnitStatistics unitStatisticsFromEntity(UnitStatisticsEntity entity) {
        return new AppUnitStatistics(
                entity.getId(),
                entity.getDispatchEstimations().stream()
                        .map(EntityConverter::unitStatisticsDispatchEstimationFromEntity)
                        .collect(Collectors.toList())
        );
    }

    UnitEntity unitToEntity(AppUnit unit) {
        UnitEntity unitEntity = new UnitEntity(unit.getId(), unit.getName(), unit.getLocation(), unit.getLatitude(), unit.getLongitude(), null, new HashSet<>(), new HashSet<>(), new HashSet<>());

        if (unit.getStatistics() != null) {
            UnitStatisticsEntity statisticsEntity = unitStatisticsToEntity((AppUnitStatistics) unit.getStatistics());
            unitEntity.setStatistics(statisticsEntity);
        }

        unit.getFirefighters().stream()
                .map(f -> firefighterToEntity((AppFirefighter) f))
                .forEach(unitEntity::addFirefighter);

        unit.getVehicles().stream()
                .map(v -> vehicleToEntity((AppVehicle) v))
                .forEach(unitEntity::addVehicle);

        unit.getIncidentHistory().stream()
                .map(i -> {
                    IncidentDeploymentEntity entity = incidentDeploymentToEntity((AppIncidentDeployment) i);
                    if (i.getIncident() != null) {
                        entity.setIncident(incidentToEntity((AppIncident) i.getIncident(), unitEntity));
                    }
                    return entity;
                })
                .forEach(unitEntity::addIncidentDeployment);

        return unitEntity;
    }

    AppUnit unitFromEntity(UnitEntity entity) {
        if (entity == null) {
            return null;
        }

        AppUnit appUnit = new AppUnit(
                entity.getId(),
                entity.getName(),
                entity.getLocation(),
                entity.getLatitude(),
                entity.getLongitude(),
                new ArrayList<>(),
                new ArrayList<>(),
                new ArrayList<>()
        );

        if (entity.getStatistics() != null) {
            appUnit.setStatistics(unitStatisticsFromEntity(entity.getStatistics()));
        }

        entity.getFirefighters().forEach(f -> appUnit.getFirefighters().add(firefighterFromEntity(f)));
        entity.getVehicles().forEach(v -> appUnit.getVehicles().add(vehicleFromEntity(v)));
        entity.getIncidentHistory().forEach(i -> {
            AppIncidentDeployment deployment = incidentDeploymentFromEntity(i, true, false);
            appUnit.addDeployment(deployment);
        });

        return appUnit;
    }

    IncidentDeploymentVehicleEntity incidentDeploymentVehicleToEntity(AppIncidentDeploymentVehicle deploymentVehicle) {
        return new IncidentDeploymentVehicleEntity(
                deploymentVehicle.getId(),
                null,
                vehicleToEntity((AppVehicle) deploymentVehicle.getVehicle()),
                deploymentVehicle.getDepartureTime(),
                deploymentVehicle.getArrivalTime(),
                deploymentVehicle.getFirefighters().stream().map(f -> firefighterToEntity((AppFirefighter) f)).collect(Collectors.toSet())
        );
    }

    IncidentDeploymentVehicleEntity incidentDeploymentVehicleToEntity(AppIncidentDeploymentVehicle deploymentVehicle, IncidentDeploymentEntity incidentDeployment) {
        return new IncidentDeploymentVehicleEntity(
                deploymentVehicle.getId(),
                incidentDeployment,
                vehicleToEntity((AppVehicle) deploymentVehicle.getVehicle()),
                deploymentVehicle.getDepartureTime(),
                deploymentVehicle.getArrivalTime(),
                deploymentVehicle.getFirefighters().stream().map(f -> firefighterToEntity((AppFirefighter) f)).collect(Collectors.toSet())
        );
    }

    AppIncidentDeploymentVehicle incidentDeploymentVehicleFromEntity(IncidentDeploymentVehicleEntity entity) {
        return new AppIncidentDeploymentVehicle(
                entity.getId(),
                vehicleFromEntity(entity.getVehicle()),
                entity.getDepartureTime(),
                entity.getArrivalTime(),
                entity.getFirefighters().stream().map(EntityConverter::firefighterFromEntity).collect(Collectors.toList())
        );
    }

    IncidentDeploymentEntity incidentDeploymentToEntity(AppIncidentDeployment deployment) {
        IncidentDeploymentEntity entity = new IncidentDeploymentEntity(
                deployment.getId(),
                null,
                null,
                deployment.getAlertTime(),
                new HashSet<>()
        );

        deployment.getDeployedVehicles().stream()
                .map(v -> incidentDeploymentVehicleToEntity((AppIncidentDeploymentVehicle) v))
                .forEach(entity::addDeployedVehicle);

        return entity;
    }

    IncidentDeploymentEntity incidentDeploymentToEntity(AppIncidentDeployment deployment, UnitEntity unit) {
        IncidentDeploymentEntity entity = new IncidentDeploymentEntity(
                deployment.getId(),
                null,
                unit,
                deployment.getAlertTime(),
                new HashSet<>()
        );

        deployment.getDeployedVehicles().stream()
                .map(v -> incidentDeploymentVehicleToEntity((AppIncidentDeploymentVehicle) v))
                .forEach(entity::addDeployedVehicle);
        return entity;
    }

    IncidentDeploymentEntity incidentDeploymentToEntity(AppIncidentDeployment deployment, IncidentEntity incident) {
        IncidentDeploymentEntity entity = new IncidentDeploymentEntity(
                deployment.getId(),
                incident,
                null,
                deployment.getAlertTime(),
                new HashSet<>()
        );

        deployment.getDeployedVehicles().stream()
                .map(v -> incidentDeploymentVehicleToEntity((AppIncidentDeploymentVehicle) v))
                .forEach(entity::addDeployedVehicle);
        return entity;
    }

    IncidentDeploymentEntity incidentDeploymentToEntity(AppIncidentDeployment deployment, IncidentEntity incident, UnitEntity unit) {
        IncidentDeploymentEntity entity = new IncidentDeploymentEntity(
                deployment.getId(),
                incident,
                unit,
                deployment.getAlertTime(),
                new HashSet<>()
        );

        deployment.getDeployedVehicles().stream()
                .map(v -> incidentDeploymentVehicleToEntity((AppIncidentDeploymentVehicle) v))
                .forEach(entity::addDeployedVehicle);
        return entity;
    }

    AppIncidentDeployment incidentDeploymentFromEntity(IncidentDeploymentEntity entity) {
        return incidentDeploymentFromEntity(entity, true, true);
    }

    AppIncidentDeployment incidentDeploymentFromEntityForStatistics(IncidentDeploymentEntity entity) {
        AppIncidentDeployment incidentDeployment = incidentDeploymentFromEntity(entity, false, false);

        if (entity.getUnit() != null) {
            UnitEntity unit = entity.getUnit();
            AppUnit appUnit = new AppUnit(
                    unit.getId(),
                    unit.getName(),
                    unit.getLocation(),
                    unit.getLatitude(),
                    unit.getLongitude(),
                    new ArrayList<>(),
                    new ArrayList<>(),
                    new ArrayList<>()
            );

            if (unit.getStatistics() != null) {
                appUnit.setStatistics(unitStatisticsFromEntity(unit.getStatistics()));
            }

            incidentDeployment.setUnit(appUnit);
        }

        return incidentDeployment;
    }

    AppIncidentDeployment incidentDeploymentFromEntity(IncidentDeploymentEntity entity, boolean convertIncident, boolean convertUnit) {
        AppIncidentDeployment deployment = new AppIncidentDeployment(
                entity.getId(),
                entity.getAlertTime(),
                entity.getDeployedVehicles().stream()
                        .map(EntityConverter::incidentDeploymentVehicleFromEntity)
                        .collect(Collectors.toList())
        );

        if (convertIncident && entity.getIncident() != null) {
            AppIncident incident = incidentFromEntity(entity.getIncident(), false);
            deployment.setIncident(incident);
        }

        if (convertUnit && entity.getUnit() != null) {
            AppUnit unit = unitFromEntity(entity.getUnit());
            deployment.setUnit(unit);
        }

        return deployment;
    }

    IncidentEntity incidentToEntity(AppIncident incident) {
        IncidentEntity incidentEntity = new IncidentEntity(
                incident.getId(),
                incident.getIsFalseAlarm(),
                new HashSet<>()
        );

        incident.getDeployments().stream()
                .map(d -> {
                    IncidentDeploymentEntity entity = incidentDeploymentToEntity((AppIncidentDeployment) d);
                    if (d.getUnit() != null) {
                        entity.setUnit(unitToEntity((AppUnit) d.getUnit()));
                    }
                    return entity;
                })
                .forEach(incidentEntity::addDeployment);

        return incidentEntity;
    }

    IncidentEntity incidentToEntity(AppIncident incident, UnitEntity unit) {
        IncidentEntity incidentEntity = new IncidentEntity(
                incident.getId(),
                incident.getIsFalseAlarm(),
                new HashSet<>()
        );

        incident.getDeployments().stream()
                .map(d -> {
                    IncidentDeploymentEntity entity = incidentDeploymentToEntity((AppIncidentDeployment) d);
                    if (d.getUnit() != null) {
                        entity.setUnit(unit);
                    }
                    return entity;
                })
                .forEach(incidentEntity::addDeployment);

        return incidentEntity;
    }

    AppIncident incidentFromEntity(IncidentEntity entity) {
        return incidentFromEntity(entity, true);
    }

    AppIncident incidentFromEntity(IncidentEntity entity, boolean convertDeployments) {
        AppIncident appIncident = new AppIncident(
                entity.getId(),
                entity.getIsFalseAlarm(),
                new ArrayList<>()
        );

        if (convertDeployments) {
            entity.getDeployments().forEach(d -> {
                AppIncidentDeployment deployment = incidentDeploymentFromEntity(d, false, true);
                appIncident.addDeployment(deployment);
            });
        }

        return appIncident;
    }
}