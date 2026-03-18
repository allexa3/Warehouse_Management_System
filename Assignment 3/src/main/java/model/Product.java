package model;

/**
 * Product model class representing a product in the system
 */
public class Product {
    private int id;
    private String name;
    private String description;
    private double price;
    private int stock;

    /**
     * Default constructor
     */
    public Product() {
    }

    /**
     * Constructor with fields except id
     * @param name product name
     * @param description product description
     * @param price product price
     * @param stock product stock
     */
    public Product(String name, String description, double price, int stock) {
        this.name = name;
        this.description = description;
        this.price = price;
        this.stock = stock;
    }

    /**
     * Full constructor
     * @param id product id
     * @param name product name
     * @param description product description
     * @param price product price
     * @param stock product stock
     */
    public Product(int id, String name, String description, double price, int stock) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.price = price;
        this.stock = stock;
    }

    /**
     * Get product id
     * @return product id
     */
    public int getId() {
        return id;
    }

    /**
     * Set product id
     * @param id product id
     */
    public void setId(int id) {
        this.id = id;
    }

    /**
     * Get product name
     * @return product name
     */
    public String getName() {
        return name;
    }

    /**
     * Set product name
     * @param name product name
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Get product description
     * @return product description
     */
    public String getDescription() {
        return description;
    }

    /**
     * Set product description
     * @param description product description
     */
    public void setDescription(String description) {
        this.description = description;
    }

    /**
     * Get product price
     * @return product price
     */
    public double getPrice() {
        return price;
    }

    /**
     * Set product price
     * @param price product price
     */
    public void setPrice(double price) {
        this.price = price;
    }

    /**
     * Get product stock
     * @return product stock
     */
    public int getStock() {
        return stock;
    }

    /**
     * Set product stock
     * @param stock product stock
     */
    public void setStock(int stock) {
        this.stock = stock;
    }

    /**
     * String representation of product
     * @return string with product details
     */
    @Override
    public String toString() {
        return "Product [id=" + id + ", name=" + name + ", description=" + description +
                ", price=" + price + ", stock=" + stock + "]";
    }
}