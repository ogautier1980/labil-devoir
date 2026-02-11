package be.labil.restapp.config;

import be.labil.restapp.exceptions.EntityNotFoundException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

    private static final String TIMESTAMP = "timestamp";
    private static final String STATUS = "status";
    private static final String ERROR = "error";

    @ExceptionHandler(EntityNotFoundException.class)
    public ResponseEntity<Map<String, Object>> handleEntityNotFoundException(EntityNotFoundException ex) {
        log.error("Entité non trouvée: {}", ex.getMessage(), ex);

        Map<String, Object> errorBody = buildErrorResponse(HttpStatus.NOT_FOUND, "Not Found");
        errorBody.put("message", ex.getMessage());

        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(errorBody);
    }

    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<Map<String, Object>> handleRuntimeException(RuntimeException ex) {
        log.error("Erreur interne: {}", ex.getMessage(), ex);

        Map<String, Object> errorBody = buildErrorResponse(HttpStatus.INTERNAL_SERVER_ERROR, "Internal Server Error");
        errorBody.put("message", ex.getMessage());

        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorBody);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, Object>> handleValidationException(MethodArgumentNotValidException ex) {
        log.error("Erreur de validation: {}", ex.getMessage(), ex);

        Map<String, Object> errorBody = buildErrorResponse(HttpStatus.BAD_REQUEST, "Bad Request");

        Map<String, String> fieldErrors = new HashMap<>();
        ex.getBindingResult().getFieldErrors().forEach(fieldError ->
            fieldErrors.put(fieldError.getField(), fieldError.getDefaultMessage())
        );
        errorBody.put("errors", fieldErrors);

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errorBody);
    }

    private Map<String, Object> buildErrorResponse(HttpStatus status, String errorMessage) {
        Map<String, Object> errorBody = new HashMap<>();
        errorBody.put(TIMESTAMP, LocalDateTime.now());
        errorBody.put(STATUS, status.value());
        errorBody.put(ERROR, errorMessage);
        return errorBody;
    }
}
