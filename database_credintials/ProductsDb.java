package com.example.demo2;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProductsDb {
    public static List<Product> getProduct() throws ClassNotFoundException, SQLException {
        String url = "jdbc:mysql://localhost:3306/products?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC";
        String username= "root";
        String password= "mohamed999MB";
        ArrayList<Product> products= new ArrayList<>();
        Class.forName("com.mysql.cj.jdbc.Driver");
        Connection connection= DriverManager.getConnection(url,username,password);
        Statement statement= connection.createStatement();
        ResultSet resultSet= statement.executeQuery("SELECT * FROM product_cards");
        while(resultSet.next()){
            int id= resultSet.getInt("id");
            String item= resultSet.getString("item");
            float price= resultSet.getFloat("price");

            products.add( new Product(id, item, price));
        }
        connection.close();
        return products;
    }

}

