package view;

import Controller.ProductController;
import model.Product;

import java.util.List;
import java.util.Scanner;

public class ProductView {
    private final ProductController controller;
    private final Scanner scanner = new Scanner(System.in);

    public ProductView(ProductController controller) {
        this.controller = controller;
    }

    public void showMenu() {
        while (true) {
            System.out.println("\n--- Inventory Management ---");
            System.out.println("1. Add Product");
            System.out.println("2. View Products");
            System.out.println("3. Update Quantity");
            System.out.println("4. Delete Product");
            System.out.println("5. Exit");
            System.out.print("Select option: ");

            int choice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            switch (choice) {
                case 1 -> addProduct();
                case 2 -> viewProducts();
                case 3 -> updateQuantity();
                case 4 -> deleteProduct();
                case 5 -> {
                    System.out.println("Exiting...");
                    return;
                }
                default -> System.out.println("Invalid choice!");
            }
        }
    }

    private void addProduct() {
        System.out.print("Enter Product ID: ");
        int id = scanner.nextInt();
        scanner.nextLine(); // consume newline

        System.out.print("Enter Product Name: ");
        String name = scanner.nextLine();

        System.out.print("Enter Quantity: ");
        int quantity = scanner.nextInt();
        scanner.nextLine(); // consume newline

        controller.addProduct(id, name, quantity);
        System.out.println("Product added.");
    }

    private void viewProducts() {
        List<Product> products = controller.getAllProducts();
        if (products.isEmpty()) {
            System.out.println("No products found.");
        } else {
            products.forEach(System.out::println);
        }
    }

    private void updateQuantity() {
        System.out.print("Enter Product ID: ");
        int id = scanner.nextInt();
        scanner.nextLine(); // consume newline

        System.out.print("Enter New Quantity: ");
        int quantity = scanner.nextInt();
        scanner.nextLine(); // consume newline

        controller.updateProductQuantity(id, quantity);
        System.out.println("Quantity updated.");
    }

    private void deleteProduct() {
        System.out.print("Enter Product ID: ");
        int id = scanner.nextInt();
        scanner.nextLine(); // consume newline

        controller.deleteProduct(id);
        System.out.println("Product deleted.");
    }
}
