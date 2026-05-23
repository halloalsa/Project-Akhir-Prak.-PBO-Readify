/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;
import java.sql.Timestamp;

/**
 *
 * @author ASUS
 */
public class Review {
    private int id_review;
    private User user;
    private Buku buku;
    private String komentar;
    private Timestamp createdAt;
    
    //constructor
    public Review(int id_review, User user, Buku buku, String komentar, Timestamp createdAt) {
        this.id_review = id_review;
        this.user = user;
        this.buku = buku;
        this.komentar = komentar;
        this.createdAt = createdAt;
    }
    
    //constructor untuk membuat review baru
    public Review(User user, Buku buku, String komentar) {
        this.user = user;
        this.buku = buku;
        this.komentar = komentar;
    }
    
    public int getIdReview() {return id_review;}
    public void setIdReview(int id_review) {this.id_review = id_review;}
    
    public User getUser() {return user;}
    public void setUser(User user) {this.user = user;}
    
    public Buku getBuku() {return buku;}
    public void setBuku(Buku buku) {this.buku = buku;}
    
    public String getKomentar() {return komentar;}
    public void setKomentar(String komentar) {this.komentar = komentar;}
    
    public Timestamp getCreatedAt() {return createdAt;}
    public void setCreatedAt(Timestamp createdAt) {this.createdAt = createdAt;}
    
    @Override
    public String toString(){
        return "=== Review ==="
                + "\nId Review          = " + id_review
                + "\nUser        = " + user.getNamaLengkap()
                + "\nBuku       = " + buku.getJudul()
                + "\nKomentar   = " + komentar;
    }
}
