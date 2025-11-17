package com.hcl.ecommerce.exception;

/**
 * Exception thrown when a user is not found during user lookup operations
 * in the e-commerce system. This is specifically for user entity not found scenarios.
 * 
 * @author Rubini S
 * @version 1.0
 */
public class UserNotFoundException extends RuntimeException {

    private static final long serialVersionUID = 1L;
    private String resourceName;
    private String field;
    private String fieldName;
    private Long fieldId;

    /**
     * Default constructor for UserNotFoundException.
     */
    public UserNotFoundException() {
        super();
    }

    /**
     * Constructs a new UserNotFoundException with string field value.
     *
     * @param resourceName the name of the resource type (e.g., "User")
     * @param field the field name used for lookup (e.g., "username", "email")
     * @param fieldName the field value that was not found
     */
    public UserNotFoundException(String resourceName, String field, String fieldName) {
        super(String.format("%s not found with %s : %s", resourceName, field, fieldName));
        this.resourceName = resourceName;
        this.field = field;
        this.fieldName = fieldName;
    }

    /**
     * Constructs a new UserNotFoundException with numeric field value.
     *
     * @param resourceName the name of the resource type (e.g., "User")
     * @param field the field name used for lookup (e.g., "id")
     * @param fieldId the field value that was not found
     */
    public UserNotFoundException(String resourceName, String field, Long fieldId) {
        super(String.format("%s not found with %s : %d", resourceName, field, fieldId));
        this.resourceName = resourceName;
        this.field = field;
        this.fieldId = fieldId;
    }

    /**
     * Constructs a new UserNotFoundException with ID field value.
     *
     * @param resourceName the name of the resource type (e.g., "User")
     * @param fieldId the user ID that was not found
     */
    public UserNotFoundException(String resourceName, Long fieldId) {
        super(String.format("%s not found with ID : %d", resourceName, fieldId));
        this.resourceName = resourceName;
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