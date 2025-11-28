package mskswwmz.f_i_r_e.infrastructure.services;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AccessLevel;
import lombok.SneakyThrows;
import lombok.experimental.FieldDefaults;
import lombok.experimental.NonFinal;
import lombok.extern.slf4j.Slf4j;
import mskswwmz.f_i_r_e.businness.value.ClassificationResult;
import mskswwmz.f_i_r_e.businness.value.IncidentLocationCategory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;


import mskswwmz.f_i_r_e.app.services.LlmReportClassificationService;
import mskswwmz.f_i_r_e.infrastructure.exceptions.InvalidResponseTypesException;
import mskswwmz.f_i_r_e.infrastructure.exceptions.LlmApiUnavailableException;

@Slf4j
@Service
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class LlmReportClassificationServiceImpl implements LlmReportClassificationService {
    @Value("${llm.api.url}/classify_description")
    @NonFinal
    String PYTHON_API_URL;

    RestTemplate restTemplate;

    @Autowired
    public LlmReportClassificationServiceImpl(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    @SneakyThrows
    public ClassificationResult classifyDescription(String description) {
        ClassificationRequest requestPayload = new ClassificationRequest(description);

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        HttpEntity<ClassificationRequest> requestEntity = new HttpEntity<>(requestPayload, headers);

        try {
            ResponseEntity<ClassificationResponse> responseEntity = restTemplate.postForEntity(
                    PYTHON_API_URL,
                    requestEntity,
                    ClassificationResponse.class
            );

            ClassificationResponse response = responseEntity.getBody();

            if (response != null) {
                return new ClassificationResult(
                        response.isFire,
                        response.isOverSecondFloor,
                        response.isOverTwoCasualties,
                        response.isHazmat,
                        IncidentLocationCategory.valueOf(response.incidentLocationCategory)
                );
            } else {
                log.info("No response from PYTHON API");
                throw new LlmApiUnavailableException();
            }

        } catch (IllegalArgumentException ex) {
            log.error("Response from PYTHON API is invalid (message: {})", ex.getMessage(), ex);
            throw new InvalidResponseTypesException();
        } catch (Exception e) {
            log.error("PYTHON API is unavailable", e);
            throw new LlmApiUnavailableException();
        }
    }

    record ClassificationRequest(String description) {
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    record ClassificationResponse(
            @JsonProperty("isFire") boolean isFire,
            @JsonProperty("isOverSecondFloor") boolean isOverSecondFloor,
            @JsonProperty("isOverTwoCasualties") Boolean isOverTwoCasualties,
            @JsonProperty("isHazmat") Boolean isHazmat,
            @JsonProperty("incidentLocationCategory") String incidentLocationCategory
    ) {
    }
}
