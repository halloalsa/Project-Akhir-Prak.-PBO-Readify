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
public class Wishlist {
    private int id_wishlist;
    private User user;
    private Buku buku;
    private Timestamp createdAt;
    
    // Constructor 
    public Wishlist(int id_wishlist, User user, Buku buku, Timestamp createdAt) {
        this.id_wishlist = id_wishlist;
        this.user = user;
        this.buku = buku;
        this.createdAt = createdAt;
    }

    // Constructor untuk menambah wishlist baru
    public Wishlist(User user, Buku buku) {
        this.user = user;
        this.buku = buku;
    }
    
    public int getIdWishlist() {return id_wishlist;}
    public void setIdWishlist(int id_wishlist) {this.id_wishlist = id_wishlist;}
    
    public User getUser() {return user;}
    public void setUser(User user) {this.user = user;}
    
    public Buku getBuku() {return buku;}
    public void setBuku(Buku buku) {this.buku = buku;}
    
    public Timestamp getCreatedAt() {return createdAt;}
    public void setCreatedAt(Timestamp createdAt) {this.createdAt = createdAt;}
    
    @Override
    public String toString(){
    return "=== Data Buku ==="
                + "\nId Wishlist        = " + id_wishlist
                + "\nUser               = " + user.getNamaLengkap()
                + "\nBuku               = " + buku.getJudul()
                + "\nDibuat pada        = " + createdAt;
    }
    
}
