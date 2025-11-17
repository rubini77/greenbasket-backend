package com.hcl.ecommerce.exception;

/**
 * Standardized response structure for API responses in the e-commerce system.
 * This class provides a consistent format for all API responses including
 * success/error messages and status indicators.
 * 
 * @author Rubini S
 * @version 1.0
 */
public class APIResponse {

    private String message;
    private boolean status;

    /**
     * Default constructor for APIResponse.
     */
    public APIResponse() {
        super();
    }

    /**
     * Constructs an APIResponse with specified message and status.
     *
     * @param message the response message
     * @param status the response status (true for success, false for error)
     */
    public APIResponse(String message, boolean status) {
        super();
        this.message = message;
        this.status = status;
    }

    /**
     * Gets the response message.
     *
     * @return the response message
     */
    public String getMessage() {
        return message;
    }

    /**
     * Sets the response message.
     *
     * @param message the message to set
     */
    public void setMessage(String message) {
        this.message = message;
    }

    /**
     * Checks the response status.
     *
     * @return true if successful, false otherwise
     */
    public boolean isStatus() {
        return status;
    }

    /**
     * Sets the response status.
     *
     * @param status the status to set (true for success, false for error)
     */
    public void setStatus(boolean status) {
        this.status = status;
    }

    /**
     * Returns a string representation of the APIResponse.
     *
     * @return string representation of this APIResponse
     */
    @Override
    public String toString() {
        return "APIResponse [message=" + message + ", status=" + status + "]";
    }
}