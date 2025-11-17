package com.hcl.ecommerce.exception;

/**
 * Exception thrown when attempting to create a resource that already exists
 * in the e-commerce system, such as duplicate usernames, emails, or product names.
 * 
 * @author Rubini S
 * @version 1.0
 */
public class ResourceAlreadyExistsException extends RuntimeException {
    
    private static final long serialVersionUID = 1L;
    private String resourceName;
    private String field;
    private String fieldName;
    private Long fieldId;

    /**
     * Default constructor for ResourceAlreadyExistsException.
     */
    public ResourceAlreadyExistsException() {
        super();
    }

    /**
     * Constructs a new ResourceAlreadyExistsException with string field value.
     *
     * @param resourceName the name of the resource type (e.g., "User", "Product")
     * @param field the field name that caused the conflict (e.g., "username", "email")
     * @param fieldName the field value that already exists
     */
    public ResourceAlreadyExistsException(String resourceName, String field, String fieldName) {
        super(String.format("%s already exists with %s : %s", resourceName, field, fieldName));
        this.resourceName = resourceName;
        this.field = field;
        this.fieldName = fieldName;
    }

    /**
     * Constructs a new ResourceAlreadyExistsException with numeric field value.
     *
     * @param resourceName the name of the resource type (e.g., "User", "Product")
     * @param field the field name that caused the conflict
     * @param fieldId the field value that already exists
     */
    public ResourceAlreadyExistsException(String resourceName, String field, Long fieldId) {
        super(String.format("%s already exists with %s : %d", resourceName, field, fieldId));
        this.resourceName = resourceName;
        this.field = field;
        this.fieldId = fieldId;
    }

    /**
     * Constructs a new ResourceAlreadyExistsException without specific field value.
     *
     * @param resourceName the name of the resource type
     * @param field the field name that caused the conflict
     */
    public ResourceAlreadyExistsException(String resourceName, String field) {
        super(String.format("%s already exists %s", resourceName, field));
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