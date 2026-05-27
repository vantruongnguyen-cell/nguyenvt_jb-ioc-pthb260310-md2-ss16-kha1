package baikha1.presentation;

import baikha1.model.Product;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class ProductManagementSystem {
    static HashMap<Integer, Product> products = new HashMap<>();
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        // Dữ liệu mẫu
        products.put(1, new Product(1, "Bánh", 50));
        products.put(2, new Product(2, "Khoai tây chiên", 20000));
        products.put(3, new Product(3, "Kẹo cốm", 50));

        while (true) {

            System.out.println("\n--- Product Management System ---");
            System.out.println("1. Add Product");
            System.out.println("2. Edit Product");
            System.out.println("3. Delete Product");
            System.out.println("4. Display Products");
            System.out.println("5. Filter Products (Price > 100)");
            System.out.println("6. Total Value of Products");
            System.out.println("0. Exit");

            System.out.print("Enter your choice: ");
            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {

                case 1:
                    addProduct();
                    break;

                case 2:
                    updateProduct();
                    break;

                case 3:
                    deleteProduct();
                    break;

                case 4:
                    showProducts();
                    break;

                case 5:
                    filterProducts();
                    break;

                case 6:
                    totalValue();
                    break;

                case 0:
                    System.out.println("Exiting program...");
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    // Thêm sản phẩm
    public static void addProduct() {

        System.out.print("Enter Product ID: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        if (products.containsKey(id)) {
            System.out.println("Product ID already exists!");
            return;
        }

        System.out.print("Enter Product Name: ");
        String name = scanner.nextLine();

        System.out.print("Enter Product Price: ");
        double price = scanner.nextDouble();

        Product product = new Product(id, name, price);
        products.put(id, product);

        System.out.println("Product added successfully.");
    }

    // Sửa sản phẩm
    public static void updateProduct() {

        System.out.print("Enter Product ID to edit: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        Product product = products.get(id);

        if (product == null) {
            System.out.println("Product not found.");
            return;
        }

        System.out.print("Enter new Product Name: ");
        String newName = scanner.nextLine();

        System.out.print("Enter new Product Price: ");
        double newPrice = scanner.nextDouble();

        product.setName(newName);
        product.setPrice(newPrice);

        System.out.println("Product updated successfully.");
    }

    // Xóa sản phẩm
    public static void deleteProduct() {

        System.out.print("Enter Product ID to delete: ");
        int id = scanner.nextInt();

        if (products.remove(id) != null) {
            System.out.println("Product deleted successfully.");
        } else {
            System.out.println("Product not found.");
        }
    }

    // Hiển thị danh sách sản phẩm
    public static void showProducts() {

        if (products.isEmpty()) {
            System.out.println("No products available.");
            return;
        }

        for (Map.Entry<Integer, Product> entry : products.entrySet()) {
            System.out.println(entry.getValue());
        }
    }

    // Lọc sản phẩm giá > 100
    public static void filterProducts() {

        System.out.println("Products with price greater than 100:");

        products.values()
                .stream()
                .filter(product -> product.getPrice() > 100)
                .forEach(System.out::println);
    }

    // Tính tổng giá trị sản phẩm
    public static void totalValue() {

        double total = products.values()
                .stream()
                .mapToDouble(Product::getPrice)
                .sum();

        System.out.println("Total value of products: " + total);
    }
}
