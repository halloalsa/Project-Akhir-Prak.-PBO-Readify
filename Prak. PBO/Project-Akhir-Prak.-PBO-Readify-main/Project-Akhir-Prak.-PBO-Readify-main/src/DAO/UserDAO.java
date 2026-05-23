/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;
import enums.roleUser;
import model.User;
import config.DatabaseConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;


/**
 *
 * @author ASUS
 */
public class UserDAO {
    
    private Connection connection;

    public UserDAO() {
        this.connection = DatabaseConnection.getConnection();
    }

    // Mapping ResultSet ke objek User
    private User mapToUser(ResultSet rs) throws SQLException {
        return new User(
            rs.getInt("user_id"),
            rs.getString("username"),
            rs.getString("password"),
            rs.getString("nama"),
            roleUser.fromString(rs.getString("role")),
            rs.getTimestamp("created_at")
        );
    }

    // Login, cari user berdasarkan username dan password
    public User login(String username, String password) {
        String sql = "SELECT * FROM users WHERE username = ? AND password = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, username);
            stmt.setString(2, password);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return mapToUser(rs);
            }
        } catch (SQLException e) {
            System.err.println("Gagal login: " + e.getMessage());
        }
        return null;
    }

    // Ambil semua user
    public List<User> getAll() {
        List<User> list = new ArrayList<>();
        String sql = "SELECT * FROM users";
        try (Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                list.add(mapToUser(rs));
            }
        } catch (SQLException e) {
            System.err.println("Gagal mengambil data user: " + e.getMessage());
        }
        return list;
    }

    // Ambil user berdasarkan ID
    public User getById(int id_user) {
        String sql = "SELECT * FROM users WHERE user_id = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, id_user);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return mapToUser(rs);
            }
        } catch (SQLException e) {
            System.err.println("Gagal mengambil user: " + e.getMessage());
        }
        return null;
    }

    // Tambah user baru (registrasi)
    public boolean insert(User user) {
        String sql = "INSERT INTO users (username, password, nama, role) VALUES (?, ?, ?, ?)";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, user.getUsername());
            stmt.setString(2, user.getPassword());
            stmt.setString(3, user.getNamaLengkap());
            stmt.setString(4, user.getRoleUser().getValue());
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Gagal menambah user: " + e.getMessage());
        }
        return false;
    }

    // Update data user
    public boolean update(User user) {
        String sql = "UPDATE users SET username = ?, password = ?, nama = ?, role = ? WHERE user_id = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, user.getUsername());
            stmt.setString(2, user.getPassword());
            stmt.setString(3, user.getNamaLengkap());
            stmt.setString(4, user.getRoleUser().getValue());
            stmt.setInt(5, user.getIdUser());
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Gagal mengupdate user: " + e.getMessage());
        }
        return false;
    }

    // Hapus user berdasarkan ID
    public boolean delete(int id_user) {
        String sql = "DELETE FROM users WHERE user_id = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, id_user);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Gagal menghapus user: " + e.getMessage());
        }
        return false;
    }

    // Cek apakah username sudah dipakai
    public boolean isUsernameTaken(String username) {
        String sql = "SELECT COUNT(*) FROM users WHERE username = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, username);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return rs.getInt(1) > 0;
            }
        } catch (SQLException e) {
            System.err.println("Gagal mengecek username: " + e.getMessage());
        }
        return false;
    }
}
