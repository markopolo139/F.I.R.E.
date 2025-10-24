package mskswwmz.f_i_r_e.infrastructure.persistence.repositories;

import lombok.experimental.UtilityClass;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.stream.Collectors;

import mskswwmz.f_i_r_e.app.entities.*;
import mskswwmz.f_i_r_e.infrastructure.persistence.entities.*;

@UtilityClass
class EntityConverter {

    FirefighterEntity firefighterToEntity(AppFirefighter firefighter) {
        if (firefighter == null) {
            return null;
        }

        return new FirefighterEntity(firefighter.getId(), null, firefighter.getTrainings());
    }

    FirefighterEntity firefighterToEntity(AppFirefighter firefighter, UnitEntity unit) {
        if (firefighter == null) {
            return null;
        }

        return new FirefighterEntity(firefighter.getId(), unit, firefighter.getTrainings());
    }

    AppFirefighter firefighterFromEntity(FirefighterEntity entity) {
        if (entity == null) {
            return null;
        }

        return new AppFirefighter(entity.getId(), entity.getTrainings());
    }

    VehicleEntity vehicleToEntity(AppVehicle vehicle) {
        if (vehicle == null) {
            return null;
        }

        return new VehicleEntity(vehicle.getId(), null, vehicle.getType(), vehicle.getOffroadCapability());
    }

    VehicleEntity vehicleToEntity(AppVehicle vehicle,  UnitEntity unit) {
        if (vehicle == null) {
            return null;
        }

        return new VehicleEntity(vehicle.getId(), unit, vehicle.getType(), vehicle.getOffroadCapability());
    }

    AppVehicle vehicleFromEntity(VehicleEntity entity) {
        if (entity == null) {
            return null;
        }

        return new AppVehicle(entity.getId(), entity.getType(), entity.getOffroadCapability());
    }

    RawReportEntity rawReportToEntity(AppRawReport rawReport) {
        if (rawReport == null) {
            return null;
        }

        return new RawReportEntity(rawReport.getId(), rawReport.getReportTime(), rawReport.getLocation(), rawReport.getDescription());
    }

    AppRawReport rawReportFromEntity(RawReportEntity entity) {
        if (entity == null) {
            return null;
        }

        return new AppRawReport(entity.getId(), entity.getReportTime(), entity.getLocation(), entity.getDescription());
    }

    ProcessedReportEntity processedReportToEntity(AppProcessedReport processedReport) {
        if (processedReport == null) {
            return null;
        }

        RawReportEntity rawReportEntity = rawReportToEntity((AppRawReport) processedReport.getRawReport());
        return new ProcessedReportEntity(processedReport.getId(), processedReport.getCasualtyQuantityType(), rawReportEntity, new HashSet<>(processedReport.getIncidentTypes()));
    }

    AppProcessedReport processedReportFromEntity(ProcessedReportEntity entity) {
        if (entity == null) {
            return null;
        }

        AppRawReport appRawReport = rawReportFromEntity(entity.getRawReport());
        return new AppProcessedReport(entity.getId(), entity.getCasualtyQuantityType(), appRawReport, entity.getIncidentTypes().stream().toList());
    }

    UnitStatisticsDispatchEstimationEntity unitStatisticsDispatchEstimationToEntity(AppUnitStatisticsDispatchEstimation estimation) {
        if (estimation == null) {
            return null;
        }

        return new UnitStatisticsDispatchEstimationEntity(estimation.getId(), null, estimation.getTimeSlot(), estimation.getSeconds());
    }

    UnitStatisticsDispatchEstimationEntity unitStatisticsDispatchEstimationToEntity(
            AppUnitStatisticsDispatchEstimation estimation, UnitStatisticsEntity unitStatistics
    ) {
        if (estimation == null) {
            return null;
        }

        return new UnitStatisticsDispatchEstimationEntity(estimation.getId(), unitStatistics, estimation.getTimeSlot(), estimation.getSeconds());
    }

    AppUnitStatisticsDispatchEstimation unitStatisticsDispatchEstimationFromEntity(UnitStatisticsDispatchEstimationEntity entity) {
        if (entity == null) {
            return null;
        }

        return new AppUnitStatisticsDispatchEstimation(entity.getId(), entity.getTimeSlot(), entity.getSeconds());
    }

    UnitStatisticsEntity unitStatisticsToEntity(AppUnitStatistics statistics) {
        if (statistics == null) {
            return null;
        }

        UnitStatisticsEntity entity = new UnitStatisticsEntity(statistics.getId(), null, new HashSet<>());
        statistics.getDispatchEstimations().stream()
                .map(e -> unitStatisticsDispatchEstimationToEntity((AppUnitStatisticsDispatchEstimation) e))
                .forEach(entity::addDispatchEstimation);
        return entity;
    }

    UnitStatisticsEntity unitStatisticsToEntity(AppUnitStatistics statistics, UnitEntity unit) {
        if (statistics == null) {
            return null;
        }

        UnitStatisticsEntity entity = new UnitStatisticsEntity(statistics.getId(), unit, new HashSet<>());
        statistics.getDispatchEstimations().stream()
                .map(e -> unitStatisticsDispatchEstimationToEntity((AppUnitStatisticsDispatchEstimation) e))
                .forEach(entity::addDispatchEstimation);
        return entity;
    }

    AppUnitStatistics unitStatisticsFromEntity(UnitStatisticsEntity entity) {
        if (entity == null) {
            return null;
        }

        return new AppUnitStatistics(
                entity.getId(),
                entity.getDispatchEstimations().stream()
                        .map(EntityConverter::unitStatisticsDispatchEstimationFromEntity)
                        .collect(Collectors.toList())
        );
    }

    UnitEntity unitToEntity(AppUnit unit) {
        if (unit == null) {
            return null;
        }

        UnitEntity unitEntity = new UnitEntity(unit.getId(), unit.getName(), unit.getLocation());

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
                .map(i -> incidentDeploymentToEntity((AppIncidentDeployment) i))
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
            AppIncidentDeployment deployment = incidentDeploymentFromEntity(i, false, true);
            appUnit.addDeployment(deployment);
        });

        return appUnit;
    }

    IncidentDeploymentVehicleEntity incidentDeploymentVehicleToEntity(AppIncidentDeploymentVehicle deploymentVehicle) {
        if (deploymentVehicle == null) {
            return null;
        }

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
        if (deploymentVehicle == null) {
            return null;
        }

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
        if (entity == null) {
            return null;
        }

        return new AppIncidentDeploymentVehicle(
                entity.getId(),
                vehicleFromEntity(entity.getVehicle()),
                entity.getDepartureTime(),
                entity.getArrivalTime(),
                entity.getFirefighters().stream().map(EntityConverter::firefighterFromEntity).collect(Collectors.toList())
        );
    }

    IncidentDeploymentEntity incidentDeploymentToEntity(AppIncidentDeployment deployment) {
        if (deployment == null) {
            return null;
        }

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
        if (deployment == null) {
            return null;
        }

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
        if (deployment == null) {
            return null;
        }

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
        if (deployment == null) {
            return null;
        }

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

    AppIncidentDeployment incidentDeploymentFromEntity(IncidentDeploymentEntity entity, boolean convertIncident, boolean convertUnit) {
        if (entity == null) {
            return null;
        }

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
        if (incident == null) {
            return null;
        }

        IncidentEntity incidentEntity = new IncidentEntity(
                incident.getId(),
                incident.getIsFalseAlarm(),
                processedReportToEntity((AppProcessedReport) incident.getProcessedReport()),
                new HashSet<>()
        );

        incident.getDeployments().stream()
                .map(d -> incidentDeploymentToEntity((AppIncidentDeployment) d, unitToEntity((AppUnit) d.getUnit())))
                .forEach(incidentEntity::addDeployment);

        return incidentEntity;
    }

    AppIncident incidentFromEntity(IncidentEntity entity) {
        return incidentFromEntity(entity, true);
    }

    AppIncident incidentFromEntity(IncidentEntity entity, boolean convertDeployments) {
        if (entity == null) {
            return null;
        }

        AppIncident appIncident = new AppIncident(
                entity.getId(),
                entity.getIsFalseAlarm(),
                processedReportFromEntity(entity.getProcessedReport()),
                new ArrayList<>()
        );

        if (convertDeployments && entity.getDeployments() != null) {
            entity.getDeployments().forEach(d -> {
                AppIncidentDeployment deployment = incidentDeploymentFromEntity(d, false, true);
                appIncident.addDeployment(deployment);
            });
        }

        return appIncident;
    }
}