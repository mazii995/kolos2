package pl.umcs;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DatabaseHandler {
    private final Connection connection;

    public DatabaseHandler() throws SQLException{
        connection = DriverManager.getConnection("jdbc:sqlite:warehouse.db");
    }

    public List<Product> getProducts() throws SQLException{

        List<Product> products = new ArrayList<>();

        String sql = "SELECT id, name, price FROM product";

        PreparedStatement statement = connection.prepareStatement(sql);

        ResultSet result = statement.executeQuery();

        while(result.next()){
            Product product = new Product(
                    result.getInt("id"),
                    result.getString("name"),
                    result.getInt("price")
            );

            products.add(product);
        }

        return products;
    }

    public int getQuality(int id) throws SQLException{

        String sql = "SELECT quality FROM product WHERE id = ?";

        PreparedStatement statement = connection.prepareStatement(sql);

        statement.setInt(1, id);

        ResultSet result = statement.executeQuery();

        if(result.next()){
            return result.getInt("quality");
        }

        return 0;
    }

    public void setQuality(int id, int quality) throws SQLException{

        String sql = "UPDATE product SET quality = ? WHERE id = ?";

        PreparedStatement statement = connection.prepareStatement(sql);

        statement.setInt(1, quality);
        statement.setInt(2, id);

        statement.executeQuery();
    }
}
