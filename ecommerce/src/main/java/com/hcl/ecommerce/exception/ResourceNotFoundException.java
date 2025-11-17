package com.hcl.ecommerce.exception;

/**
 * Exception thrown when a requested resource is not found in the e-commerce system.
 * This exception is used for cases like missing users, products, orders, or other entities.
 * 
 * @author Rubini S
 * @version 1.0
 */
public class ResourceNotFoundException extends RuntimeException {

    private static final long serialVersionUID = 1L;
    private String resourceName;
    private String field;
    private String fieldName;
    private Long fieldId;

    /**
     * Default constructor for ResourceNotFoundException.
     * 
     * @param string the error message
     */
    public ResourceNotFoundException(String string) {
        super(string);
    }

    /**
     * Constructs a new ResourceNotFoundException with string field value.
     *
     * @param resourceName the name of the resource type (e.g., "User", "Product")
     * @param field the field name used for lookup (e.g., "username", "email")
     * @param fieldName the field value that was not found
     */
    public ResourceNotFoundException(String resourceName, String field, String fieldName) {
        super(String.format("%s not found with %s : %s", resourceName, field, fieldName));
        this.resourceName = resourceName;
        this.field = field;
        this.fieldName = fieldName;
    }

    /**
     * Constructs a new ResourceNotFoundException with numeric field value.
     *
     * @param resourceName the name of the resource type (e.g., "User", "Product")
     * @param field the field name used for lookup (e.g., "id")
     * @param fieldId the field value that was not found
     */
    public ResourceNotFoundException(String resourceName, String field, Long fieldId) {
        super(String.format("%s not found with %s : %d", resourceName, field, fieldId));
        this.resourceName = resourceName;
        this.field = field;
        this.fieldId = fieldId;
    }

    /**
     * Constructs a new ResourceNotFoundException without specific field value.
     *
     * @param resourceName the name of the resource type
     * @param field the field name used for lookup
     */
    public ResourceNotFoundException(String resourceName, String field) {
        super(String.format("%s not found with %s", resourceName, field));
        this.resourceName = resourceName;
        this.field = field;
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