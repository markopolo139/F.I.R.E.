package mskswwmz.f_i_r_e.infrastructure.services.repositories;

import lombok.experimental.UtilityClass;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.stream.Collectors;

import mskswwmz.f_i_r_e.app.entities.*;
import mskswwmz.f_i_r_e.infrastructure.persistence.entities.*;

@UtilityClass
class EntityConverter {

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

    RawReportEntity rawReportToEntity(AppRawReport rawReport) {
        return new RawReportEntity(rawReport.getId(), rawReport.getReportTime(), rawReport.getLocation(), rawReport.getDescription());
    }

    AppRawReport rawReportFromEntity(RawReportEntity entity) {
        return new AppRawReport(entity.getId(), entity.getReportTime(), entity.getLocation(), entity.getDescription());
    }

    ProcessedReportEntity processedReportToEntity(AppProcessedReport processedReport) {
        RawReportEntity rawReportEntity = rawReportToEntity((AppRawReport) processedReport.getRawReport());
        return new ProcessedReportEntity(processedReport.getId(), processedReport.getCasualtyQuantityType(), rawReportEntity, new HashSet<>(processedReport.getIncidentTypes()));
    }

    AppProcessedReport processedReportFromEntity(ProcessedReportEntity entity) {
        AppRawReport appRawReport = rawReportFromEntity(entity.getRawReport());
        return new AppProcessedReport(entity.getId(), entity.getCasualtyQuantityType(), appRawReport, entity.getIncidentTypes().stream().toList());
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
                        entity.setIncident(incidentToEntity((AppIncident) i.getIncident()));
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
                processedReportToEntity((AppProcessedReport) incident.getProcessedReport()),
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

    AppIncident incidentFromEntity(IncidentEntity entity) {
        return incidentFromEntity(entity, true);
    }

    AppIncident incidentFromEntity(IncidentEntity entity, boolean convertDeployments) {
        AppIncident appIncident = new AppIncident(
                entity.getId(),
                entity.getIsFalseAlarm(),
                processedReportFromEntity(entity.getProcessedReport()),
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