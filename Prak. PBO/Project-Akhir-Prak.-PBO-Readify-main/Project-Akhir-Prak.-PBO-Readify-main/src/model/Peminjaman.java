/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import enums.statusPeminjaman;
import java.sql.Date;

/**
 *
 * @author ASUS
 */
public class Peminjaman {
    private int id_peminjaman;
    private User user;
    private Buku buku;
    private Date tanggal_pinjam, tanggal_kembali;
    private statusPeminjaman statuspeminjaman;
    
    public Peminjaman(int id_peminjaman, User user, Buku buku, Date tanggal_pinjam, Date tanggal_kembali, statusPeminjaman statuspeminjaman){
        this.id_peminjaman = id_peminjaman;
        this.user = user;
        this.buku = buku;
        this.tanggal_pinjam = tanggal_pinjam;
        this.tanggal_kembali = tanggal_kembali;
        this.statuspeminjaman = statuspeminjaman;
    }
    
    // Constructor untuk membuat peminjaman baru
    public Peminjaman(User user, Buku buku, Date tanggalPinjam, Date tanggalKembali) {
        this.user = user;
        this.buku = buku;
        this.tanggal_pinjam = tanggalPinjam;
        this.tanggal_kembali = tanggalKembali;
        this.statuspeminjaman = statusPeminjaman.DIPINJAM;
    }
    
    // Getters
    public int getPeminjamanId() { return id_peminjaman; }
    public User getUser() { return user; }
    public Buku getBuku() { return buku; }
    public Date getTanggalPinjam() { return tanggal_pinjam; }
    public Date getTanggalKembali() { return tanggal_kembali; }
    public statusPeminjaman getStatus() { return statuspeminjaman; }

    // Setters
    public void setPeminjamanId(int id_peminjaman) { this.id_peminjaman = id_peminjaman; }
    public void setUser(User user) { this.user = user; }
    public void setBuku(Buku buku) { this.buku = buku; }
    public void setTanggalPinjam(Date tanggalPinjam) { this.tanggal_pinjam = tanggal_pinjam; }
    public void setTanggalKembali(Date tanggalKembali) { this.tanggal_kembali = tanggal_kembali; }
    public void setStatus(statusPeminjaman statuspeminjaman) { this.statuspeminjaman = statuspeminjaman; }

    // Cek apakah buku sudah dikembalikan
    public boolean isDikembalikan() {
        return this.statuspeminjaman == statusPeminjaman.DIKEMBALIKAN;
    }

    @Override
    public String toString() {
        return "=== Data Buku ==="
                + "\nId Peminjaman      = " + id_peminjaman
                + "\nUser               = " + user.getNamaLengkap()
                + "\nBuku               = " + buku.getJudul()
                + "\nTanggal Pinjam     = " + tanggal_pinjam
                + "\nTanggal Kembali    = " + tanggal_kembali
                + "\nStatus             = " + statuspeminjaman;
               
    }
}
