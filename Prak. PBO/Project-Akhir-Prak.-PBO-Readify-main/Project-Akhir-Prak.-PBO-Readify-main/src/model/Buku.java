/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author ASUS
 */

public class Buku {

    private int buku_id;
    private String judul;
    private String penulis;
    private String penerbit;
    private int tahun_terbit;
    private String deskripsi;
    private String cover_path;
    private int stok;

    public Buku(
            int buku_id,
            String judul,
            String penulis,
            String penerbit,
            int tahun_terbit,
            String deskripsi,
            String cover_path,
            int stok
    ) {

        this.buku_id = buku_id;
        this.judul = judul;
        this.penulis = penulis;
        this.penerbit = penerbit;
        this.tahun_terbit = tahun_terbit;
        this.deskripsi = deskripsi;
        this.cover_path = cover_path;
    }

    //public void untuk setter
    public int getBukuId() {
        return buku_id;
    }
    public void setBukuId(int buku_id) {this.buku_id = buku_id;}

    public String getJudul() {
        return judul;
    }
    public void setJudul(String judul) {this.judul = judul;}

    public String getPenulis() {
        return penulis;
    }
    public void setPenulis(String penulis) {this.penulis = penulis;}

    public String getPenerbit() {
        return penerbit;
    }
    public void setPenerbit(String penerbit) {this.penerbit = penerbit;}

    public int getTahunTerbit() {
        return tahun_terbit;
    }
    public void setTahunTerbit(int tahun_terbit) {
        if(tahun_terbit < 0) {
            System.out.println("tahun terbit tidak boleh minus!!");
        } else {
        this.tahun_terbit = tahun_terbit;}
    }
    public String getDeskripsi() {
        return deskripsi;
    }
    public void setDeskripsi(String deskripsi) {this.deskripsi = deskripsi;}

    public String getCoverPath() {
        return cover_path;
    }
    public void setCoverPath(String cover_path) {this.cover_path = cover_path;}
    
    public int getStok() {
        return stok;
    }
    public void setStok(int stok) {this.stok = stok;}
    
    public boolean isTersedia(){
        return stok > 0;
    }
    
    //kutambah toString() jaga jaga misal butuh validasi saat ingin meminjam suatu buku
    public String toString(){
        return "=== Data Buku ==="
                + "\nJudul          = " + judul
                + "\nPenulis        = " + penulis
                + "\nPenerbit       = " + penerbit
                + "\nTahun terbit   = " + tahun_terbit
                + "\nStok           = " + stok;
    }
}