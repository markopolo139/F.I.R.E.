package mskswwmz.f_i_r_e.app.services;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AccessLevel;
import lombok.experimental.FieldDefaults;
import mskswwmz.f_i_r_e.app.entities.ClassificationResult;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.Collections;
import java.util.List;

@Service
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class LlmDescriptionClassificationService {
    static String PYTHON_API_URL = "http://127.0.0.1:5000/classify_description";

    RestTemplate restTemplate;

    @Autowired
    public LlmDescriptionClassificationService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public ClassificationResult classifyReport(String description) {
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
                return new ClassificationResult(firstResponse.injuries(), firstResponse.eventTypes());
            } else {
                //ADD Custom Error
                System.err.println("Received an empty or null response from the LLM server.");
                return new ClassificationResult("Error: Empty Response", Collections.emptyList());
            }

        } catch (Exception e) {
            //ADD Custom Error
            System.err.println("An error occurred while calling the LLM API: " + e.getMessage());
            return new ClassificationResult("Error: " + e.getMessage(), Collections.emptyList());
        }
    }

    record ClassificationRequest(List<String> entries) {}

    @JsonIgnoreProperties(ignoreUnknown = true)
    record ClassificationResponse(
            @JsonProperty("injuries") String injuries,
            @JsonProperty("event_types") List<String> eventTypes
    ) {}
}
