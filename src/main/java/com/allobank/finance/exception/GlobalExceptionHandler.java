package com.allobank.finance.exception;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(InvalidResourceException.class)
    public ResponseEntity<?> handleInvalidResource(InvalidResourceException ex) {
        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(Map.of(
                        "error", "INVALID_RESOURCE",
                        "message", ex.getMessage()
                ));
    }

    @ExceptionHandler(DataNullException.class)
    public ResponseEntity<?> handleDataNull(DataNullException ex) {
        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(Map.of(
                        "error", "DATA_NULL",
                        "message", ex.getMessage()
                ));
    }
}
