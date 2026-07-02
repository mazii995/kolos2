package pl.umcs;

import java.sql.SQLException;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

public class Warehouse {

    private final DatabaseHandler databaseHandler;

    private final Map<Integer, Product> products = new HashMap<>();

    private final Map<Integer, Integer> quantities = new HashMap<>();

    private final Map<Integer, Integer> discounts = new HashMap<>();

    public Warehouse(DatabaseHandler databaseHandler) throws SQLException {

        this.databaseHandler = databaseHandler;

        for(Product product : databaseHandler.getProducts()){

            products.put(product.id(), product);
            quantities.put(product.id(), databaseHandler.getQuality(product.id()));

        }
    }

    public Collection<Product> getProducts() {
        return products.values();
    }

    public int getQuantities(int id) {
        return quantities.get(id);
    }

    public void setDiscount(int id, int discount){
        discounts.put(id, discount);
    }

    public int getPrice(int id){
        Product product = products.get(id);

        int price = product.price();
        int discount = discounts.getOrDefault(id, 0);

        return Math.round(price * (100 - discount) / 100.0f);
    }

    public void setQuantity(int id, int quantity) {
        quantities.put(id, quantity);
    }

    public void saveQuantityToDatabase(int id, int quantity) throws SQLException {
        databaseHandler.setQuantity(id, quantity);
    }
}
