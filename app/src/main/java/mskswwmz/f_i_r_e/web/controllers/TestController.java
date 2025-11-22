package mskswwmz.f_i_r_e.web.controllers;

import com.google.maps.model.LatLng;
import lombok.AllArgsConstructor;
import lombok.extern.log4j.Log4j2;
import lombok.val;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.Set;

import mskswwmz.f_i_r_e.app.entities.ClassificationResult;
import mskswwmz.f_i_r_e.app.entities.TravelInfo;
import mskswwmz.f_i_r_e.app.exceptions.DistanceServiceException;
import mskswwmz.f_i_r_e.app.services.DistanceService;
import mskswwmz.f_i_r_e.app.services.LlmReportClassificationService;
import mskswwmz.f_i_r_e.businness.value.*;
import mskswwmz.f_i_r_e.infrastructure.persistence.entities.*;
import mskswwmz.f_i_r_e.infrastructure.persistence.repositories.*;

@Log4j2
@RestController
@CrossOrigin
@RequestMapping("/test")
@AllArgsConstructor
public class TestController {

    FirefighterJPARepository firefighterRepository;
    IncidentDeploymentJPARepository incidentDeploymentRepository;
    IncidentDeploymentVehicleJPARepository incidentDeploymentVehicleRepository;
    IncidentJPARepository incidentRepository;
    ProcessedReportJPARepository processedReportRepository;
    RawReportJPARepository rawReportRepository;
    UnitJPARepository unitRepository;
    VehicleJPARepository vehicleRepository;

    LlmReportClassificationService llmReportClassificationService;
    DistanceService distanceService;

    @GetMapping
    public String test() {
        val rawReport = rawReportRepository.save(new RawReportEntity(LocalDateTime.now(), "HERE", "D"));
        val processedReport = processedReportRepository.save(new ProcessedReportEntity(null, CasualtyQuantity.FOUR_SIX, rawReport, Set.of(IncidentType.FLOOD, IncidentType.HAZMAT)));
        val incident = incidentRepository.save(new IncidentEntity(false, processedReport, null));
        val unit = unitRepository.save(new UnitEntity(null, "Unit", "HERE"));
        val firefighter = firefighterRepository.save(new FirefighterEntity(unit, Set.of(TrainingTypes.KDR, TrainingTypes.KPP)));
        val vehicle = vehicleRepository.save(new VehicleEntity(unit, VehicleType.GBA, VehicleOffroadCapability.OFFROAD));
        val incidentDeployment = incidentDeploymentRepository.save(new IncidentDeploymentEntity(incident, unit, LocalDateTime.now(), null));
        incidentDeploymentVehicleRepository.save(new IncidentDeploymentVehicleEntity(incidentDeployment, vehicle, null, null, Set.of(firefighter)));
        return "OK";
    }

    // Because of bidirectional connection in one-to-many relationships json response would loop, to omit it we either would map entities to some app objects or we can use annotation to disable showing in json, or change to unidirectional
    @GetMapping(path = "/unit")
    public UnitEntity getUnit() {
        return unitRepository.findAll().getLast();
    }

    @GetMapping(path = "/llm")
    public ClassificationResult getLlmDescription(@RequestParam String description) {
        return llmReportClassificationService.classifyDescription(description);
    }

    @GetMapping (path = "/google/maps")
    public TravelInfo testGoogleMaps(@RequestParam String from, @RequestParam String to) throws DistanceServiceException {
        return distanceService.getDistanceAndTime(from, to);
    }

    @GetMapping (path = "/google/maps/geocoding")
    public LatLng testGoogleMaps(@RequestParam String location) {
        return distanceService.getLocationCoordinates(location);
    }

    @GetMapping("/logger")
    public void testLogger() {
        log.info("TEST INFO");
        log.debug("TEST DEBUG");
        log.warn("TEST WARN");
        log.error("TEST ERROR");
        log.fatal("TEST FATAL");
        log.trace("TEST TRACE");
    }
}
