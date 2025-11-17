package com.hcl.ecommerce.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

/**
 * Global exception handler for the e-commerce application.
 * This class provides centralized exception handling across all REST controllers
 * and returns standardized API responses for different types of exceptions.
 * 
 * @author Rubini S
 * @version 1.0
 */
@RestControllerAdvice
public class MyGlobalExceptionHandler {
    
    /**
     * Handles ResourceNotFoundException and returns 404 Not Found response.
     *
     * @param ex the ResourceNotFoundException instance
     * @return ResponseEntity with error message and HTTP 404 status
     */
    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<APIResponse> myResourceNotFoundException(ResourceNotFoundException ex) {
        String message = ex.getMessage();
        APIResponse apiResponse = new APIResponse(message, false);
        return new ResponseEntity<APIResponse>(apiResponse, HttpStatus.NOT_FOUND);
    }
    
    /**
     * Handles APIException and returns 400 Bad Request response.
     *
     * @param ex the APIException instance
     * @return ResponseEntity with error message and HTTP 400 status
     */
    @ExceptionHandler(APIException.class)
    public ResponseEntity<APIResponse> myAPIException(APIException ex) {
        String message = ex.getMessage();
        APIResponse apiResponse = new APIResponse(message, false);
        return new ResponseEntity<APIResponse>(apiResponse, HttpStatus.BAD_REQUEST);
    }
    
    /**
     * Handles ResourceAlreadyExistsException and returns 409 Conflict response.
     *
     * @param ex the ResourceAlreadyExistsException instance
     * @return ResponseEntity with error message and HTTP 409 status
     */
    @ExceptionHandler(ResourceAlreadyExistsException.class)
    public ResponseEntity<APIResponse> myResourceAlreadyExistsException(ResourceAlreadyExistsException ex) {
        String message = ex.getMessage();
        APIResponse apiResponse = new APIResponse(message, false);
        return new ResponseEntity<APIResponse>(apiResponse, HttpStatus.CONFLICT);
    }
    
    /**
     * Handles UserNotFoundException and returns 404 Not Found response.
     *
     * @param ex the UserNotFoundException instance
     * @return ResponseEntity with error message and HTTP 404 status
     */
    @ExceptionHandler(UserNotFoundException.class)
    public ResponseEntity<APIResponse> myUserNotFoundException(UserNotFoundException ex) {
        String message = ex.getMessage();
        APIResponse apiResponse = new APIResponse(message, false);
        return new ResponseEntity<APIResponse>(apiResponse, HttpStatus.NOT_FOUND);
    }
    
    /**
     * Handles OutOfStockException and returns 404 Not Found response.
     *
     * @param ex the OutOfStockException instance
     * @return ResponseEntity with error message and HTTP 404 status
     */
    @ExceptionHandler(OutOfStockException.class)
    public ResponseEntity<APIResponse> myOutOfStockException(OutOfStockException ex) {
        String message = ex.getMessage();
        APIResponse apiResponse = new APIResponse(message, false);
        return new ResponseEntity<APIResponse>(apiResponse, HttpStatus.NOT_FOUND);
    }
}