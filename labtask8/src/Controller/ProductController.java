package Controller;


import model.Product;
import java.util.List;

import Service.ProductService;

public class ProductController {
    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    public void addProduct(int id, String name, int quantity) {
        Product product = new Product(id, name, quantity);
        productService.addProduct(product);
    }

    public List<Product> getAllProducts() {
        return productService.getAllProducts();
    }

    public void updateProductQuantity(int id, int quantity) {
        productService.updateProductQuantity(id, quantity);
    }

    public void deleteProduct(int id) {
        productService.deleteProduct(id);
    }

    public Product getProductById(int id) {
        return productService.findProductById(id);
    }
}

