package JdbcOopsCollections.Task18;

import java.util.HashMap;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ProductService service = new ProductService();

        try {
            HashMap<Integer, Product> products = service.getProducts();

            System.out.println("1. Display All Products");
            System.out.println("2. Search Product by ID");
            System.out.println("3. Display Products with Low Stock");
            System.out.println("4. Update Product Quantity");

            System.out.print("Enter Choice: ");
            int choice = sc.nextInt();

            if(choice == 1) {
                service.displayProducts(products);

            } else if(choice == 2) {
                System.out.print("Enter Product ID: ");
                int id = sc.nextInt();

                service.searchProduct(products, id);

            } else if(choice == 3) {
                service.lowStock(products);

            } else if(choice == 4) {
                System.out.print("Enter Product ID: ");
                int id = sc.nextInt();

                System.out.print("Enter New Quantity: ");
                int quantity = sc.nextInt();

                service.updateQuantity(products, id, quantity);

                System.out.println("Updated Product Details:");
                service.displayProducts(products);
            }

        } catch(Exception e) {
            System.out.println(e);
        }

        sc.close();
    }
}
