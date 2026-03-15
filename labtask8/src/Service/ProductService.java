package Service;


import model.Product;
import java.util.List;

public interface ProductService {
    void addProduct(Product product);
    List<Product> getAllProducts();
    void updateProductQuantity(int id, int quantity);
    void deleteProduct(int id);
    Product findProductById(int id);
}

