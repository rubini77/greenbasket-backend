package com.hcl.ecommerce.exception;

/**
 * Exception thrown when a product is out of stock or has insufficient quantity
 * to fulfill a request in the e-commerce system.
 * 
 * @author Rubini S
 * @version 1.0
 */
public class OutOfStockException extends RuntimeException {

    private static final long serialVersionUID = 1L;
    private String resourceName;
    private int requestedQuantity;
    private int availableQuantity;

    /**
     * Default constructor for OutOfStockException.
     */
    public OutOfStockException() {
        super();
    }

    /**
     * Constructs a new OutOfStockException with detailed product stock information.
     *
     * @param resourceName the name of the product that is out of stock
     * @param requestedQuantity the quantity that was requested
     * @param availableQuantity the quantity that is currently available
     */
    public OutOfStockException(String resourceName, int requestedQuantity, int availableQuantity) {
        super(String.format(
            "Product '%s' is out of stock. Requested: %d, Available: %d",
            resourceName, requestedQuantity, availableQuantity
        ));
        this.resourceName = resourceName;
        this.requestedQuantity = requestedQuantity;
        this.availableQuantity = availableQuantity;
    }

    /**
     * Gets the name of the resource that is out of stock.
     *
     * @return the resource name
     */
    public String getResourceName() {
        return resourceName;
    }

    /**
     * Gets the quantity that was requested.
     *
     * @return the requested quantity
     */
    public int getRequestedQuantity() {
        return requestedQuantity;
    }

    /**
     * Gets the quantity that is currently available.
     *
     * @return the available quantity
     */
    public int getAvailableQuantity() {
        return availableQuantity;
    }
}