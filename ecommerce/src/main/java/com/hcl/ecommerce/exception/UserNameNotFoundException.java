package com.hcl.ecommerce.exception;

/**
 * Exception thrown when a username is not found during authentication
 * or user lookup operations in the e-commerce system.
 * 
 * @author Rubini S
 * @version 1.0
 */
public class UserNameNotFoundException extends RuntimeException {

    private static final long serialVersionUID = 1L;
    private String resourceName;
    private String field;
    private String fieldName;
    private Long fieldId;

    /**
     * Constructs a new UserNameNotFoundException with a custom message.
     *
     * @param message the detailed error message
     */
    public UserNameNotFoundException(String message) {
        super(message);
    }

    /**
     * Constructs a new UserNameNotFoundException with string field value.
     *
     * @param resourceName the name of the resource type (e.g., "User")
     * @param field the field name used for lookup (e.g., "username", "email")
     * @param fieldName the field value that was not found
     */
    public UserNameNotFoundException(String resourceName, String field, String fieldName) {
        super(String.format("%s not found with %s : %s", resourceName, field, fieldName));
        this.resourceName = resourceName;
        this.field = field;
        this.fieldName = fieldName;
    }

    /**
     * Constructs a new UserNameNotFoundException with numeric field value.
     *
     * @param resourceName the name of the resource type (e.g., "User")
     * @param field the field name used for lookup (e.g., "id")
     * @param fieldId the field value that was not found
     */
    public UserNameNotFoundException(String resourceName, String field, Long fieldId) {
        super(String.format("%s not found with %s : %d", resourceName, field, fieldId));
        this.resourceName = resourceName;
        this.field = field;
        this.fieldId = fieldId;
    }

    /**
     * Gets the resource name.
     *
     * @return the resource name
     */
    public String getResourceName() {
        return resourceName;
    }

    /**
     * Gets the field name.
     *
     * @return the field name
     */
    public String getField() {
        return field;
    }

    /**
     * Gets the string field value.
     *
     * @return the field value as string
     */
    public String getFieldName() {
        return fieldName;
    }

    /**
     * Gets the numeric field value.
     *
     * @return the field value as long
     */
    public Long getFieldId() {
        return fieldId;
    }
}