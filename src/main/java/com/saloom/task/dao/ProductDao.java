package com.saloom.task.dao;

import com.saloom.task.exception.AppException;
import com.saloom.task.model.Product;
import com.saloom.task.util.DBUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class ProductDao {

    public List<Product> findAll() {
        List<Product> products = new ArrayList<>();
        String sql = "SELECT id, item, price, description FROM product_cards ORDER BY id";
        try (Connection c = DBUtil.getConnection();
             Statement st = c.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                products.add(mapRow(rs));
            }
            return products;
        } catch (SQLException e) {
            throw new AppException(500, "Database error while loading products");
        }
    }

    public Product findById(int id) {
        String sql = "SELECT id, item, price, description FROM product_cards WHERE id=?";
        try (Connection c = DBUtil.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapRow(rs);
                }
                return null;
            }
        } catch (SQLException e) {
            throw new AppException(500, "Database error while loading product");
        }
    }

    public void create(String item, float price, String description) {
        String sql = "INSERT INTO product_cards (item, price, description) VALUES (?, ?, ?)";
        try (Connection c = DBUtil.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, item);
            ps.setFloat(2, price);
            ps.setString(3, description);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new AppException(500, "Database error while creating product");
        }
    }

    public boolean delete(int id) {
        String sql = "DELETE FROM product_cards WHERE id=?";
        try (Connection c = DBUtil.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new AppException(500, "Database error while deleting product");
        }
    }

    private Product mapRow(ResultSet rs) throws SQLException {
        return new Product(
                rs.getInt("id"),
                rs.getString("item"),
                rs.getFloat("price"),
                rs.getString("description"));
    }
}
