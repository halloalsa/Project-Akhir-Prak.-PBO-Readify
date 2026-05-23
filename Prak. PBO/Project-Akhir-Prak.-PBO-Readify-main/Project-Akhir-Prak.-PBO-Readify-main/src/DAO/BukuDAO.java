/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;
import config.DatabaseConnection;
import model.Buku;
import model.Genre;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author ASUS
 */
public class BukuDAO {
    private Connection connection;

    public BukuDAO() {
        this.connection = DatabaseConnection.getConnection();
    }

    // Mapping ResultSet ke objek Buku
    private Buku mapToBuku(ResultSet rs) throws SQLException {
        return new Buku(
            rs.getInt("buku_id"),
            rs.getString("judul"),
            rs.getString("pengarang"),
            rs.getString("penerbit"),
            rs.getInt("tahun_terbit"),
            rs.getString("deskripsi"),
            rs.getString("cover_path"),
            rs.getInt("stok")
        );
    }

    // Ambil semua buku
    public List<Buku> getAll() {
        List<Buku> list = new ArrayList<>();
        String sql = "SELECT * FROM buku";
        try (Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                list.add(mapToBuku(rs));
            }
        } catch (SQLException e) {
            System.err.println("Gagal mengambil data buku: " + e.getMessage());
        }
        return list;
    }

    // Ambil buku berdasarkan ID
    public Buku getById(int buku_id) {
        String sql = "SELECT * FROM buku WHERE buku_id = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, buku_id);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return mapToBuku(rs);
            }
        } catch (SQLException e) {
            System.err.println("Gagal mengambil buku: " + e.getMessage());
        }
        return null;
    }

    // Ambil buku berdasarkan tipe (ebook / audio)
    public List<Buku> getByTipe(String tipe) {
        List<Buku> list = new ArrayList<>();
        String sql = "SELECT * FROM buku WHERE tipe_buku = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, tipe);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                list.add(mapToBuku(rs));
            }
        } catch (SQLException e) {
            System.err.println("Gagal mengambil buku berdasarkan tipe: " + e.getMessage());
        }
        return list;
    }

    // Ambil buku berdasarkan genre
    public List<Buku> getByGenre(int id_genre) {
        List<Buku> list = new ArrayList<>();
        String sql = "SELECT b.* FROM buku b " +
                     "JOIN buku_genre bg ON b.buku_id = bg.buku_id " +
                     "WHERE bg.genre_id = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, id_genre);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                list.add(mapToBuku(rs));
            }
        } catch (SQLException e) {
            System.err.println("Gagal mengambil buku berdasarkan genre: " + e.getMessage());
        }
        return list;
    }

    // Cari buku berdasarkan judul (search)
    public List<Buku> searchByJudul(String keyword) {
        List<Buku> list = new ArrayList<>();
        String sql = "SELECT * FROM buku WHERE judul LIKE ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, "%" + keyword + "%");
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                list.add(mapToBuku(rs));
            }
        } catch (SQLException e) {
            System.err.println("Gagal mencari buku: " + e.getMessage());
        }
        return list;
    }

    // Ambil genre dari sebuah buku
    public List<Genre> getGenreByBuku(int buku_id) {
        List<Genre> list = new ArrayList<>();
        String sql = "SELECT g.* FROM genre g " +
                     "JOIN buku_genre bg ON g.genre_id = bg.genre_id " +
                     "WHERE bg.buku_id = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, buku_id);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                list.add(new Genre(rs.getInt("genre_id"), rs.getString("nama_genre")));
            }
        } catch (SQLException e) {
            System.err.println("Gagal mengambil genre buku: " + e.getMessage());
        }
        return list;
    }

    // Tambah buku baru (hanya admin)
    public boolean insert(Buku buku) {
        String sql = "INSERT INTO buku (judul, pengarang, penerbit, tahun_terbit, " +
                     "cover_path, stok, deskripsi) VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, buku.getJudul());
            stmt.setString(2, buku.getPenulis());
            stmt.setString(3, buku.getPenerbit());
            stmt.setInt(4, buku.getTahunTerbit());
            stmt.setString(5, buku.getCoverPath());
            stmt.setInt(6, buku.getStok());
            stmt.setString(7, buku.getDeskripsi());
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Gagal menambah buku: " + e.getMessage());
        }
        return false;
    }

    // Update data buku (hanya admin)
    public boolean update(Buku buku) {
        String sql = "UPDATE buku SET judul = ?, pengarang = ?, penerbit = ?, tahun_terbit = ?, " +
                     "cover_path = ?, stok = ?, deskripsi = ? " +
                     "WHERE buku_id = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, buku.getJudul());
            stmt.setString(2, buku.getPenulis());
            stmt.setString(3, buku.getPenerbit());
            stmt.setInt(4, buku.getTahunTerbit());
            stmt.setString(5, buku.getCoverPath());
            stmt.setInt(6, buku.getStok());
            stmt.setString(7, buku.getDeskripsi());
            stmt.setInt(8, buku.getBukuId());
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Gagal mengupdate buku: " + e.getMessage());
        }
        return false;
    }

    // Hapus buku (hanya admin)
    public boolean delete(int buku_id) {
        String sql = "DELETE FROM buku WHERE buku_id = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, buku_id);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Gagal menghapus buku: " + e.getMessage());
        }
        return false;
    }

    // Update stok buku
    public boolean updateStok(int buku_id, int stokBaru) {
        String sql = "UPDATE buku SET stok = ? WHERE buku_id = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, stokBaru);
            stmt.setInt(2, buku_id);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Gagal mengupdate stok: " + e.getMessage());
        }
        return false;
    }
}
