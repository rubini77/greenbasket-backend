package com.hcl.ecommerce.exception;

/**
 * Custom runtime exception for API-related errors in the e-commerce system.
 * This exception is used for business logic violations and API-specific errors
 * that don't fall under resource not found or already exists categories.
 * 
 * @author Rubini S
 * @version 1.0
 */
public class APIException extends RuntimeException {

    private static final long serialVersionUID = -1374079321510408524L;

    /**
     * Constructs a new APIException with no detail message.
     */
    public APIException() {
        super();
    }

    /**
     * Constructs a new APIException with the specified detail message.
     *
     * @param message the detail message explaining the exception
     */
    public APIException(String message) {
        super(message);
    }
}