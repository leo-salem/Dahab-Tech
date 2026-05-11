package com.saloom.task.dao;

import com.saloom.task.exception.AppException;
import com.saloom.task.model.Review;
import com.saloom.task.util.DBUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ReviewDao {

    public Review findById(int id) {
        String sql = "SELECT id, product_id, username, comment, created_at FROM reviews WHERE id=?";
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
            throw new AppException(500, "Database error while loading review");
        }
    }

    public boolean deleteByIdAndUsername(int id, String username) {
        String sql = "DELETE FROM reviews WHERE id=? AND username=?";
        try (Connection c = DBUtil.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.setString(2, username);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new AppException(500, "Database error while deleting review");
        }
    }

    public List<Review> findByProduct(int productId) {
        List<Review> reviews = new ArrayList<>();
        String sql = "SELECT id, product_id, username, comment, created_at " +
                "FROM reviews WHERE product_id=? ORDER BY created_at DESC";
        try (Connection c = DBUtil.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, productId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    reviews.add(mapRow(rs));
                }
            }
            return reviews;
        } catch (SQLException e) {
            throw new AppException(500, "Database error while loading reviews");
        }
    }

    public int countByProduct(int productId) {
        String sql = "SELECT COUNT(*) FROM reviews WHERE product_id=?";
        try (Connection c = DBUtil.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, productId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1);
                }
                return 0;
            }
        } catch (SQLException e) {
            throw new AppException(500, "Database error while counting reviews");
        }
    }

    public void create(int productId, String username, String comment) {
        String sql = "INSERT INTO reviews (product_id, username, comment) VALUES (?, ?, ?)";
        try (Connection c = DBUtil.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, productId);
            ps.setString(2, username);
            ps.setString(3, comment);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new AppException(500, "Database error while saving review");
        }
    }

    public void deleteByUsername(String username) {
        String sql = "DELETE FROM reviews WHERE username=?";
        try (Connection c = DBUtil.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, username);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new AppException(500, "Database error while deleting reviews");
        }
    }

    public void deleteByProduct(int productId) {
        String sql = "DELETE FROM reviews WHERE product_id=?";
        try (Connection c = DBUtil.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, productId);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new AppException(500, "Database error while deleting product reviews");
        }
    }

    private Review mapRow(ResultSet rs) throws SQLException {
        String created = rs.getTimestamp("created_at") != null
                ? rs.getTimestamp("created_at").toString()
                : "";
        return new Review(
                rs.getInt("id"),
                rs.getInt("product_id"),
                rs.getString("username"),
                rs.getString("comment"),
                created);
    }
}
