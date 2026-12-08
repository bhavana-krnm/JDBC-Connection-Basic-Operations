package JdbcOopsCollections.Task18;

import java.util.HashMap;

public class ProductService {
    ProductDAO dao = new ProductDAO();

    public HashMap<Integer, Product> getProducts() throws Exception {
        return dao.getAllProducts();
    }

    public void searchProduct(HashMap<Integer, Product> products, int id) {
        if(products.containsKey(id)) {
            products.get(id).display();
        } else {
            System.out.println("Product Not Found");
        }
    }

    public void displayProducts(HashMap<Integer, Product> products) {
        for(Integer id : products.keySet()) {
            products.get(id).display();
        }
    }

    public void lowStock(HashMap<Integer, Product> products) {
        for(Integer id : products.keySet()) {
            if(products.get(id).getQuantity() < 10) {
                products.get(id).display();
            }
        }
    }

    public void updateQuantity(HashMap<Integer, Product> products, int id, int quantity) throws Exception {
        if(quantity < 0) {
            System.out.println("Invalid Quantity");
            return;
        }

        dao.updateQuantity(id, quantity);

        if(products.containsKey(id)) {
            products.get(id).setQuantity(quantity);
        }
    }
}