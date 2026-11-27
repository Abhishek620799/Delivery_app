package com.zomato.GlobalExceptionHandler;

import java.time.LocalDateTime;
import java.util.LinkedHashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest; // Keep if your existing methods use it

import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.JwtException;

@ControllerAdvice
public class HandleGlobalException {

    // for UserException
    @ExceptionHandler(UserException.class)
    public ResponseEntity<ErrorResponse> handleExcption(UserException ex, WebRequest wr) {
        ErrorResponse er = new ErrorResponse(LocalDateTime.now(), ex.getMessage(), wr.getDescription(false));
        return new ResponseEntity<>(er, HttpStatus.INTERNAL_SERVER_ERROR);
    }

    // for general Exception 
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleExcption(Exception ex, WebRequest wr) {
        ErrorResponse er = new ErrorResponse(LocalDateTime.now(), "An unexpected server error occurred.", wr.getDescription(false));
        return new ResponseEntity<>(er, HttpStatus.INTERNAL_SERVER_ERROR);
    }

    @ExceptionHandler(BadCredentialsException.class)
    public ResponseEntity<Map<String, Object>> handleBadCredentialsException(BadCredentialsException ex) {
        Map<String, Object> responseBody = new LinkedHashMap<>();
        responseBody.put("status", HttpStatus.UNAUTHORIZED.value());
        responseBody.put("error", "Unauthorized");
        responseBody.put("message", "Invalid username or password. Please try again.");
        return new ResponseEntity<>(responseBody, HttpStatus.UNAUTHORIZED);
    }

    // Handler for UsernameNotFoundException 
    @ExceptionHandler(UsernameNotFoundException.class)
    public ResponseEntity<Map<String, Object>> handleUsernameNotFoundException(UsernameNotFoundException ex) {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("status", HttpStatus.UNAUTHORIZED.value());
        body.put("error", "Unauthorized");
        body.put("message", "User account not found or token is invalid for an existing user.");
        return new ResponseEntity<>(body, HttpStatus.UNAUTHORIZED);
    }

    // Handler for ExpiredJwtException 
    @ExceptionHandler(ExpiredJwtException.class)
    public ResponseEntity<Map<String, Object>> handleExpiredJwtException(ExpiredJwtException ex) {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("status", HttpStatus.UNAUTHORIZED.value());
        body.put("error", "Unauthorized");
        body.put("message", "Your session has expired. Please log in again.");
        return new ResponseEntity<>(body, HttpStatus.UNAUTHORIZED);
    }

    // Handler for other JwtException types 
    @ExceptionHandler(JwtException.class) // Catches other JWT errors (Malformed, Signature, etc.)
    public ResponseEntity<Map<String, Object>> handleJwtException(JwtException ex) {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("status", HttpStatus.UNAUTHORIZED.value());
        body.put("error", "Unauthorized");
        body.put("message", "Invalid authentication token. Please verify the token or log in again.");
        return new ResponseEntity<>(body, HttpStatus.UNAUTHORIZED);
    }
}