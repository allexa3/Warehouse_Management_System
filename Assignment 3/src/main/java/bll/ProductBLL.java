package bll;

import bll.validators.ProductUniqueNameValidator;
import dao.ProductDAO;
import model.Product;

import java.util.List;

/**
 * Business Logic Layer for Product operations.
 * Validates product data before performing DAO operations.
 */
public class ProductBLL {

    private final ProductDAO productDAO;
    private final ProductUniqueNameValidator uniqueNameValidator;

    /**
     * Constructor initializes data access object and validators.
     */
    public ProductBLL() {
        this.productDAO = new ProductDAO();
        this.uniqueNameValidator = new ProductUniqueNameValidator(productDAO);
    }

    /**
     * Get all products.
     * @return list of all products
     */
    public List<Product> findAllProducts() {
        return productDAO.findAll();
    }

    /**
     * Find product by ID.
     * @param id product ID
     * @return product or null if not found
     */
    public Product findProductById(int id) {
        return productDAO.findById(id);
    }

    /**
     * Add a new product after validation.
     * @param product product to add
     * @return true if added successfully
     * @throws IllegalArgumentException if validation fails
     */
    public boolean addProduct(Product product) {
        validateProduct(product);
        uniqueNameValidator.validate(product);
        return productDAO.insert(product);
    }

    /**
     * Update existing product after validation.
     * @param product product with updates
     * @return true if updated successfully
     * @throws IllegalArgumentException if validation fails
     */
    public boolean updateProduct(Product product) {
        validateProduct(product);
        uniqueNameValidator.validate(product);
        return productDAO.update(product);
    }

    /**
     * Delete a product by ID.
     * @param id product ID
     * @return true if deleted, false if product does not exist
     */
    public boolean deleteProduct(int id) {
        Product existing = productDAO.findById(id);
        if (existing == null) {
            return false;
        }
        return productDAO.delete(id);
    }

    /**
     * Update stock quantity for a product.
     * @param productId product ID
     * @param quantityChange change in stock (positive or negative)
     * @return true if updated, false if not enough stock or product missing
     */
    public boolean updateStock(int productId, int quantityChange) {
        Product product = productDAO.findById(productId);
        if (product == null) {
            return false;
        }

        int newStock = product.getStock() + quantityChange;
        if (newStock < 0) {
            return false; // Not enough stock
        }

        product.setStock(newStock);
        return productDAO.update(product);
    }

    /**
     * Check if a product has enough stock.
     * @param productId product ID
     * @param quantity required quantity
     * @return true if enough stock, false otherwise
     */
    public boolean hasEnoughStock(int productId, int quantity) {
        Product product = productDAO.findById(productId);
        return product != null && product.getStock() >= quantity;
    }

    /**
     * Validate basic product data fields.
     * Throws IllegalArgumentException if invalid.
     * @param product product to validate
     */
    private void validateProduct(Product product) {
        if (product == null) {
            throw new IllegalArgumentException("Product cannot be null.");
        }

        if (product.getName() == null || product.getName().trim().isEmpty()) {
            throw new IllegalArgumentException("Product name cannot be empty.");
        }

        if (product.getDescription() == null) {
            throw new IllegalArgumentException("Product description cannot be null.");
        }

        if (product.getPrice() <= 0) {
            throw new IllegalArgumentException("Product price must be greater than zero.");
        }

        if (product.getStock() <= 0) {
            throw new IllegalArgumentException("Product stock cannot be negative or zero.");
        }
    }
}
