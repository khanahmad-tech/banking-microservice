package com.loan.exception;

import java.time.LocalDateTime;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import io.swagger.v3.oas.annotations.Hidden;
import jakarta.servlet.http.HttpServletRequest;

@RestControllerAdvice
@Hidden
public class GlobalExceptionHandler {

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleNotFound(
            ResourceNotFoundException ex,
            HttpServletRequest req) {

        ErrorResponse err = new ErrorResponse();
        err.setTimestamp(LocalDateTime.now());
        err.setStatus(404);
        err.setError("NOT_FOUND");
        err.setMessage(ex.getMessage());
        err.setPath(req.getRequestURI());

        return new ResponseEntity<>(err, HttpStatus.NOT_FOUND);
    }
}
