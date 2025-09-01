package mskswwmz.f_i_r_e.web;

import lombok.AllArgsConstructor;
import lombok.val;
import mskswwmz.f_i_r_e.app.persistence.entities.*;
import mskswwmz.f_i_r_e.app.persistence.repositories.*;
import mskswwmz.f_i_r_e.businness.value.*;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.util.Set;

@RestController
@CrossOrigin
@RequestMapping("/test")
@AllArgsConstructor
public class TestController {

    FirefighterRepository firefighterRepository;
    IncidentDeploymentRepository incidentDeploymentRepository;
    IncidentDeploymentVehicleRepository incidentDeploymentVehicleRepository;
    IncidentRepository incidentRepository;
    ProcessedReportRepository processedReportRepository;
    RawReportRepository rawReportRepository;
    UnitRepository unitRepository;
    VehicleRepository vehicleRepository;

    @GetMapping
    public String test() {
        val rawReport = rawReportRepository.save(new RawReport(null, LocalDateTime.now(), "HERE", "D"));
        val processedReport = processedReportRepository.save(new ProcessedReport(null, CasualtyQuantity.FOUR_SIX, rawReport, Set.of(IncidentType.FLOOD, IncidentType.HAZMAT)));
        val incident = incidentRepository.save(new Incident(null, false, processedReport, null));
        val unit = unitRepository.save(new Unit(null, "Unit", "HERE", null, null, null));
        val firefighter = firefighterRepository.save(new Firefighter(null, unit, Set.of(TrainingTypes.COMMAND, TrainingTypes.HAZMAT)));
        val vehicle = vehicleRepository.save(new Vehicle(null, unit, VehicleType.GBA, VehicleOffroadCapability.OFFROAD));
        val incidentDeployment = incidentDeploymentRepository.save(new IncidentDeployment(null, incident, unit, LocalDateTime.now(), null));
        incidentDeploymentVehicleRepository.save(new IncidentDeploymentVehicle(null, incidentDeployment, vehicle, null, null, Set.of(firefighter)));
        return "OK";
    }

    // Because of bidirectional connection in one-to-many relationships json response would loop, to omit it we either would map entities to some app objects or we can use annotation to disable showing in json, or change to unidirectional
    @GetMapping(path = "/unit")
    public Unit getUnit() {
        return unitRepository.findAll().getLast();
    }
}
