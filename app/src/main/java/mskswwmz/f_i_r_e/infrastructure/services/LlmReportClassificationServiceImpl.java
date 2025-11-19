package mskswwmz.f_i_r_e.infrastructure.services;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AccessLevel;
import lombok.SneakyThrows;
import lombok.experimental.FieldDefaults;
import lombok.experimental.NonFinal;
import lombok.extern.log4j.Log4j2;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;

import mskswwmz.f_i_r_e.app.entities.ClassificationResult;
import mskswwmz.f_i_r_e.app.services.LlmReportClassificationService;
import mskswwmz.f_i_r_e.businness.value.CasualtyQuantity;
import mskswwmz.f_i_r_e.businness.value.IncidentType;
import mskswwmz.f_i_r_e.infrastructure.exceptions.InvalidResponseTypesException;
import mskswwmz.f_i_r_e.infrastructure.exceptions.LlmApiUnavailableException;

@Log4j2
@Service
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class LlmReportClassificationServiceImpl implements LlmReportClassificationService {
    @Value("${llm.api.url}/classify_description")
    @NonFinal String PYTHON_API_URL;

    RestTemplate restTemplate;

    @Autowired
    public LlmReportClassificationServiceImpl(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    @SneakyThrows
    public ClassificationResult classifyDescription(String description) {
        ClassificationRequest requestPayload = new ClassificationRequest(List.of(description));

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        HttpEntity<ClassificationRequest> requestEntity = new HttpEntity<>(requestPayload, headers);

        try {
            ResponseEntity<ClassificationResponse[]> responseEntity = restTemplate.postForEntity(
                    PYTHON_API_URL,
                    requestEntity,
                    ClassificationResponse[].class
            );

            ClassificationResponse[] responses = responseEntity.getBody();

            if (responses != null && responses.length > 0) {
                ClassificationResponse firstResponse = responses[0];
                return new ClassificationResult(
                        CasualtyQuantity.fromString(firstResponse.injuries()),
                        firstResponse.eventTypes().stream().map(IncidentType::fromString).toList()
                );
            } else {
                log.info("No response from PYTHON API");
                throw new LlmApiUnavailableException();
            }

        } catch (IllegalArgumentException ex) {
            log.error("Response from PYTHON API is invalid (message: {})", ex.getMessage(), ex.getCause());
            throw new InvalidResponseTypesException();
        } catch (Exception e) {
            log.error("PYTHON API is unavailable", e.getCause());
            throw new LlmApiUnavailableException();
        }
    }

    record ClassificationRequest(List<String> entries) {}

    @JsonIgnoreProperties(ignoreUnknown = true)
    record ClassificationResponse(
            @JsonProperty("injuries") String injuries,
            @JsonProperty("event_types") List<String> eventTypes
    ) {}
}
