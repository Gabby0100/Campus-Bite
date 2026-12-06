package com.factor.campusbite;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

/** Turns bad input (e.g. amount=abc) into a friendly JSON error instead of a stack trace. */
@RestControllerAdvice
public class ApiExceptionHandler {
    @ExceptionHandler({org.springframework.web.method.annotation.MethodArgumentTypeMismatchException.class,
                       org.springframework.web.bind.MissingServletRequestParameterException.class})
    public ResponseEntity<Map<String, Object>> badInput(Exception e) {
        return ResponseEntity.ok(Map.of("message", "Enter a valid number.", "ok", false));
    }
}
