package main;

import Controller.ProductController;
import Service.ProductService;
import Service.ProductServiceImpl;
import view.ProductView;

public class Main {
    public static void main(String[] args) {
        ProductService productService = new ProductServiceImpl();
        ProductController productController = new ProductController(productService);
        ProductView productView = new ProductView(productController);

        productView.showMenu();
    }
}
