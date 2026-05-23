/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;
import config.DatabaseConnection;
import enums.statusPeminjaman;
import model.Buku;
import model.Peminjaman;
import model.User;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author ASUS
 */
public class PeminjamanDAO {
    private Connection connection;
    private UserDAO userDAO;
    private BukuDAO bukuDAO;
    
    public PeminjamanDAO() {
        this.connection = DatabaseConnection.getConnection();
        this.userDAO   = new UserDAO();
        this.bukuDAO   = new BukuDAO();
    }
    
    // Mapping ResultSet ke objek Peminjaman
    private Peminjaman mapToPeminjaman(ResultSet rs) throws SQLException {
        User user = userDAO.getById(rs.getInt("user_id"));
        Buku buku = bukuDAO.getById(rs.getInt("buku_id"));
        return new Peminjaman(
            rs.getInt("peminjaman_id"),
            user,
            buku,
            rs.getDate("tanggal_pinjam"),
            rs.getDate("tanggal_kembali"),
            statusPeminjaman.fromString(rs.getString("status"))
        );
    }
    
    // Ambil semua peminjaman
    public List<Peminjaman> getAll() {
        List<Peminjaman> list = new ArrayList<>();
        String sql = "SELECT * FROM peminjaman";
        try (Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                list.add(mapToPeminjaman(rs));
            }
        } catch (SQLException e) {
            System.err.println("Gagal mengambil data peminjaman: " + e.getMessage());
        }
        return list;
    }
    
    // Ambil peminjaman berdasarkan ID
    public Peminjaman getById(int id_peminjaman) {
        String sql = "SELECT * FROM peminjaman WHERE peminjaman_id = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, id_peminjaman);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return mapToPeminjaman(rs);
            }
        } catch (SQLException e) {
            System.err.println("Gagal mengambil peminjaman: " + e.getMessage());
        }
        return null;
    }
    
    // Ambil semua peminjaman milik satu user
    public List<Peminjaman> getByUser(int id_user) {
        List<Peminjaman> list = new ArrayList<>();
        String sql = "SELECT * FROM peminjaman WHERE user_id = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, id_user);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                list.add(mapToPeminjaman(rs));
            }
        } catch (SQLException e) {
            System.err.println("Gagal mengambil peminjaman user: " + e.getMessage());
        }
        return list;
    }
    
    // Ambil peminjaman aktif (status dipinjam) milik satu user
    public List<Peminjaman> getAktifByUser(int userId) {
        List<Peminjaman> list = new ArrayList<>();
        String sql = "SELECT * FROM peminjaman WHERE user_id = ? AND status = 'dipinjam'";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, userId);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                list.add(mapToPeminjaman(rs));
            }
        } catch (SQLException e) {
            System.err.println("Gagal mengambil peminjaman aktif: " + e.getMessage());
        }
        return list;
    }
    
    // Tambah peminjaman baru
    public boolean insert(Peminjaman peminjaman) {
        String sql = "INSERT INTO peminjaman (user_id, buku_id, tanggal_pinjam, tanggal_kembali, status) " +
                     "VALUES (?, ?, ?, ?, ?)";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, peminjaman.getUser().getIdUser());
            stmt.setInt(2, peminjaman.getBuku().getBukuId());
            stmt.setDate(3, peminjaman.getTanggalPinjam());
            stmt.setDate(4, peminjaman.getTanggalKembali());
            stmt.setString(5, peminjaman.getStatus().getValue());
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Gagal menambah peminjaman: " + e.getMessage());
        }
        return false;
    }
    
    // Update status peminjaman menjadi dikembalikan
    public boolean kembalikanBuku(int id_peminjaman) {
        String sql = "UPDATE peminjaman SET status = 'dikembalikan' WHERE peminjaman_id = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, id_peminjaman);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Gagal mengembalikan buku: " + e.getMessage());
        }
        return false;
    }
    
     // Cek apakah user sedang meminjam buku tertentu
    public boolean isSedangMeminjam(int id_user, int buku_id) {
        String sql = "SELECT COUNT(*) FROM peminjaman WHERE user_id = ? AND buku_id = ? AND status = 'dipinjam'";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, id_user);
            stmt.setInt(2, buku_id);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return rs.getInt(1) > 0;
            }
        } catch (SQLException e) {
            System.err.println("Gagal mengecek status peminjaman: " + e.getMessage());
        }
        return false;
    }
}
