package bll.validators;

import dao.ProductDAO;
import model.Product;

public class ProductUniqueNameValidator implements Validator<Product> {

    private final ProductDAO productDAO;

    public ProductUniqueNameValidator(ProductDAO productDAO) {
        this.productDAO = productDAO;
    }

    @Override
    public void validate(Product product) {
        if (product == null || product.getName() == null) {
            throw new IllegalArgumentException("Product or product name cannot be null.");
        }

        Product existingProduct = productDAO.findByName(product.getName().trim());
        if (existingProduct != null && existingProduct.getId() != product.getId()) {
            throw new IllegalArgumentException("Product name must be unique.");
        }
    }
}
