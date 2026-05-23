/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;
import DAO.BukuDAO;
import helper.Session;
import model.Buku;
import model.Genre;
import java.util.List;

/**
 *
 * @author ASUS
 */
public class BukuController {
    private BukuDAO bukuDAO;
    
    public BukuController(){
        this.bukuDAO = new BukuDAO();
    }
    
    //ambil semua buku
    public List<Buku> getAllBuku(){
        return bukuDAO.getAll();
    }
    
    //ambil buku berdasarkan ID
    public Buku getBukuByID(int buku_id){
        return bukuDAO.getById(buku_id);
    }
    
    //ambil buku berdasarkan genre
    public List<Buku> getBukuByGenre(int id_genre){
        return bukuDAO.getByGenre(id_genre);
    }
    
    //cari buku berdasarkan judul
    public List<Buku> searchBuku(String keyword){
        return bukuDAO.searchByJudul(keyword);
    }
    
    //ambil genre dari sebuah buku
    public List<Genre> getGenreByBuku(int buku_id){
        return bukuDAO.getGenreByBuku(buku_id);
    }
    
    //tambah buku baru yang hanya bisa oleh admin
    public boolean tambahBuku(Buku buku){
        if(!Session.isAdmin()){
            System.err.println("Akses ditolak: hanya admin yang bisa menambahkan buku");
            return false;
        }
        return bukuDAO.insert(buku);
    }
    
    //edit buku oleh admin
    public boolean editBuku(Buku buku){
        if(!Session.isAdmin()){
            System.err.println("Akses ditolak: hanya admin yang bisa mengedit buku");
            return false;
        }
        return bukuDAO.update(buku);
    }
    
    //hapus buku oleh admin
    public boolean hapusBuku(int buku_id){
        if(!Session.isAdmin()){
            System.err.println("Akses ditolak : hanya admin yang bisa menghapus buku");
            return false;
        }
        return bukuDAO.delete(buku_id);
    }
    
    //cek apakah stok buku tersedia
    public boolean isBukuTersedia(int buku_id){
        Buku buku = bukuDAO.getById(buku_id);
        return buku != null && buku.isTersedia();
    }
}
