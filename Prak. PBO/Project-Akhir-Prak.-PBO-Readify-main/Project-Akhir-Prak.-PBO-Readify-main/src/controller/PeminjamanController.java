/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;
import DAO.BukuDAO;
import DAO.PeminjamanDAO;
import helper.Session;
import model.Buku;
import model.Peminjaman;
import model.User;
import java.sql.Date;
import java.time.LocalDate;
import java.util.List;

/**
 *
 * @author ASUS
 */
public class PeminjamanController {
    private PeminjamanDAO peminjamanDAO;
    private BukuDAO bukuDAO;
    
    //buat durasi peminjaman 7 hari
    private static final int DurasiPinjamHari = 7;
    
    public PeminjamanController() {
        this.peminjamanDAO = new PeminjamanDAO();
        this.bukuDAO = new BukuDAO();
    }
    
    //pinjam buku
    public boolean pinjamBuku(int buku_id){
        if(!Session.isLoggedIn()){
            System.err.println("Akses ditolak: user belum login");
            return false;
        }
        
        User user = Session.getCurrentUser();
        
        //cek apakah buku tersedia
        Buku buku = bukuDAO.getById(buku_id);
        if(buku == null || !buku.isTersedia()){
            System.err.println("Buku tidak tersedia");
            return false;
        }
        
        //cek apakah user sudah meminjam buku yang sama
        if(peminjamanDAO.isSedangMeminjam(user.getIdUser(), buku_id)){
            System.err.println("Kamu sudah meminjam buku ini");
            return false;
        }
        
        //buat peminjaman baru
        Date tanggal_pinjam = Date.valueOf(LocalDate.now());
        Date tanggal_kembali = Date.valueOf(LocalDate.now().plusDays(DurasiPinjamHari));
        Peminjaman peminjaman = new Peminjaman(user, buku, tanggal_pinjam, tanggal_kembali);
        
        boolean berhasil = peminjamanDAO.insert(peminjaman);
        
        //kurangi stok buku jika ada yang meminjam
        if(berhasil){
            bukuDAO.updateStok(buku_id, buku.getStok() - 1);
        }
        return berhasil;
    
    }
    
    //kembalikan buku
    public boolean kembalikanBuku(int id_peminjaman){
        if(!Session.isLoggedIn()) {
            System.err.println("Akses ditolak: user belum login");
            return false;
        }
        
        Peminjaman peminjaman = peminjamanDAO.getById(id_peminjaman);
        if(peminjaman == null){
            System.err.println("Data peminjaman tidak ditemukan");
            return false;
        }
        
        //memastikan peminjaman milik user yang sedang login
        if(peminjaman.getUser().getIdUser() != Session.getCurrentUser().getIdUser()){
            System.err.println("Akses ditolak: bukan peminjaman milikmu");
            return false;
        }
        
        boolean berhasil = peminjamanDAO.kembalikanBuku(id_peminjaman);
        
        //tambah kembali stok jika berhasil dikembalikan
        if(berhasil){
            Buku buku = peminjaman.getBuku();
            bukuDAO.updateStok(buku.getBukuId(), buku.getStok() + 1);
        }
        return berhasil;
    }
    
    //ambil semua peminjaman user yang sedang login
    public List<Peminjaman> getRiwayatPeminjaman(){
        if(!Session.isLoggedIn()) return List.of();
        return peminjamanDAO.getByUser(Session.getCurrentUser().getIdUser());
    }
    
    //ambil peminjaman aktif (buku sedang dipinjam) user yang sedang login
    public List<Peminjaman> getPeminjamanAktif(){
        if(!Session.isLoggedIn()) return List.of();
        return peminjamanDAO.getAktifByUser(Session.getCurrentUser().getIdUser());
    }
    
    //cek apakah user sedang meminjam buku tertentu
    public boolean isSedangMeminjam(int buku_id){
        if(!Session.isLoggedIn()) return false;
        return peminjamanDAO.isSedangMeminjam(Session.getCurrentUser().getIdUser(), buku_id);
    }
    
    //ambil semua peminjaman (admin
    public List<Peminjaman> getAllPeminjaman(){
        if(!Session.isAdmin()){
            System.err.println("Akses ditolak: hanya admin yang bisa");
            return List.of();
        }
        return peminjamanDAO.getAll();
    }
}
