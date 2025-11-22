package mskswwmz.f_i_r_e.web.exception;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.ConstraintViolationException;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.val;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

import mskswwmz.f_i_r_e.businness.exceptions.InvalidDispatchTimeWindowHoursException;
import mskswwmz.f_i_r_e.infrastructure.exceptions.*;

@FieldDefaults(makeFinal = true, level = AccessLevel.PRIVATE)
@ControllerAdvice
@AllArgsConstructor
public class ExceptionHandlerImpl extends ResponseEntityExceptionHandler {

    record ApiError(String suggestedAction, String errorMessage, List<ApiSubError> subErrors, HttpStatus httpStatus) { }
    record ApiSubError(String suggestedAction, String errorMessage) { }

    static String DEFAULT_ACTION = "Contact server admin";
    static String DEFAULT_NULL_ERROR_MESSAGE = "No message";
    static HttpStatus DEFAULT_HTTP_STATUS = HttpStatus.INTERNAL_SERVER_ERROR;

    HttpServletRequest request;

    private ResponseEntity<Object> buildErrorResponse(
            String action,
            String errorMessage,
            List<ApiSubError> subErrors,
            HttpStatus httpStatus
    ) {
        val finalAction = (action != null) ? action : DEFAULT_ACTION;
        val finalMessage = (errorMessage != null) ? errorMessage : DEFAULT_NULL_ERROR_MESSAGE;
        List<ApiSubError> finalSubErrors = (subErrors != null) ? subErrors : Collections.emptyList();
        val finalStatus = (httpStatus != null) ? httpStatus : DEFAULT_HTTP_STATUS;

        ApiError apiError = new ApiError(finalAction, finalMessage, finalSubErrors, finalStatus);

        return new ResponseEntity<>(apiError, finalStatus);
    }

    @Override
    protected ResponseEntity<Object> handleHttpMessageNotReadable(
            HttpMessageNotReadableException ex,
            HttpHeaders headers,
            HttpStatusCode status,
            WebRequest request
    ) {
        return buildErrorResponse(
                "Give needed request body",
                ex.getMessage() != null ? ex.getMessage() : "Required request body",
                Collections.emptyList(),
                HttpStatus.BAD_REQUEST
        );
    }

    @Override
    protected ResponseEntity<Object> handleMethodArgumentNotValid(
            MethodArgumentNotValidException ex,
            HttpHeaders headers,
            HttpStatusCode status,
            WebRequest request
    ) {
        List<ApiSubError> subApiErrors = ex.getBindingResult().getFieldErrors().stream()
                .map(fieldError -> new ApiSubError(
                        "Check rejected value",
                        String.format("validation failed for %s - %s", fieldError.getRejectedValue(), fieldError.getDefaultMessage())
                ))
                .collect(Collectors.toList());

        return buildErrorResponse(
                "Check error sublist for more information",
                "Error occurred during validation",
                subApiErrors,
                HttpStatus.BAD_REQUEST
        );
    }

    @ExceptionHandler(ConstraintViolationException.class)
    public ResponseEntity<Object> constraintViolationExceptionHandler(ConstraintViolationException ex) {
        List<ApiSubError> subApiErrors = ex.getConstraintViolations().stream()
                .map(violation -> new ApiSubError(
                        "Check rejected value",
                        String.format("validation failed for %s - %s", violation.getInvalidValue(), violation.getMessage())
                ))
                .collect(Collectors.toList());

        return buildErrorResponse(
                "Check error sublist for more information",
                "Error occurred during validation",
                subApiErrors,
                HttpStatus.BAD_REQUEST
        );
    }

    @ExceptionHandler(InvalidDispatchTimeWindowHoursException.class)
    public ResponseEntity<Object> handleInvalidDispatchTimeWindowHoursException(InvalidDispatchTimeWindowHoursException ex) {
        return buildErrorResponse(
                "Provide a valid time window",
                ex.getMessage(),
                Collections.emptyList(),
                HttpStatus.BAD_REQUEST
        );
    }

    @ExceptionHandler(EntityAlreadyExistsException.class)
    public ResponseEntity<Object> handleEntityAlreadyExistsException(EntityAlreadyExistsException ex) {
        return buildErrorResponse(
                "Use a different identifier",
                ex.getMessage(),
                Collections.emptyList(),
                HttpStatus.CONFLICT
        );
    }

    @ExceptionHandler({
            DistanceMatrixApiException.class,
            GeocodingApiException.class,
            IncorrectLlmApiResponseException.class,
            LlmApiUnavailableException.class,
            MapsApiUnavailableException.class
    })
    public ResponseEntity<Object> handleServiceUnavailable(InfrastuctureException ex) {
        return buildErrorResponse(
                "Try again later",
                ex.getMessage(),
                Collections.emptyList(),
                HttpStatus.SERVICE_UNAVAILABLE
        );
    }

    @ExceptionHandler({
            InfrastuctureException.class,
            InvalidResponseTypesException.class
    })
    public ResponseEntity<Object> handleInfrastructureException(Exception ex) {
        return buildErrorResponse(
                DEFAULT_ACTION,
                ex.getMessage(),
                Collections.emptyList(),
                HttpStatus.INTERNAL_SERVER_ERROR
        );
    }
}