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

    public Buku(
            int buku_id,
            String judul,
            String penulis,
            String penerbit,
            int tahun_terbit,
            String deskripsi,
            String cover_path
    ) {

        this.buku_id = buku_id;
        this.judul = judul;
        this.penulis = penulis;
        this.penerbit = penerbit;
        this.tahun_terbit = tahun_terbit;
        this.deskripsi = deskripsi;
        this.cover_path = cover_path;
    }

    public int getBukuId() {
        return buku_id;
    }

    public String getJudul() {
        return judul;
    }

    public String getPenulis() {
        return penulis;
    }

    public String getPenerbit() {
        return penerbit;
    }

    public int getTahunTerbit() {
        return tahun_terbit;
    }

    public String getDeskripsi() {
        return deskripsi;
    }

    public String getCoverPath() {
        return cover_path;
    }
}