package Service;


import model.Product;
import java.util.ArrayList;
import java.util.List;

public class ProductServiceImpl implements ProductService {
	
    public ProductServiceImpl() {
		
	}

	private final List<Product> products = new ArrayList<>();

    @Override
    public void addProduct(Product product) {
        products.add(product);
    }

    @Override
    public List<Product> getAllProducts() {
        return products;
    }

    @Override
    public void updateProductQuantity(int id, int quantity) {
        Product product = findProductById(id);
        if (product != null) {
            product.setQuantity(quantity);
        }
    }

    @Override
    public void deleteProduct(int id) {
        products.removeIf(p -> p.getId() == id);
    }

    @Override
    public Product findProductById(int id) {
        return products.stream()
                .filter(p -> p.getId() == id)
                .findFirst()
                .orElse(null);
    }
}



