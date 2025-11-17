package com.hcl.ecommerce.exception;

import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import static org.junit.jupiter.api.Assertions.*;

class GlobalExceptionHandlerTest {

    private final MyGlobalExceptionHandler exceptionHandler = new MyGlobalExceptionHandler();

    @Test
    void testHandleResourceNotFoundException() {
        ResourceNotFoundException exception = new ResourceNotFoundException("User", "id", 1L);
        
        ResponseEntity<APIResponse> response = exceptionHandler.myResourceNotFoundException(exception);
        
        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
        assertNotNull(response.getBody());
        assertFalse(response.getBody().isStatus());
    }

    @Test
    void testHandleAPIException() {
        APIException exception = new APIException("Invalid request");
        
        ResponseEntity<APIResponse> response = exceptionHandler.myAPIException(exception);
        
        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
        assertNotNull(response.getBody());
        assertFalse(response.getBody().isStatus());
    }
}