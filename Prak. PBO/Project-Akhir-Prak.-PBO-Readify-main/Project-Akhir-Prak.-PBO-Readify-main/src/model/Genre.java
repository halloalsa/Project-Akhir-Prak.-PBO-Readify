/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author ASUS
 */
public class Genre {
    private int id_genre;
    private String namaGenre;
    
    public Genre(int id_genre, String namaGenre){
        this.id_genre = id_genre;
        this.namaGenre = namaGenre;
    }
    
    public int getIdGenre() {return id_genre;}
    public void setIdGenre(int id_genre) {this.id_genre = id_genre;}
    
    public String getNamaGenre() {return namaGenre;}
    public void setNamaGenre(String namaGenre) {this.namaGenre = namaGenre;}
    
    @Override
    public String toString(){
        return namaGenre;
    }
}
