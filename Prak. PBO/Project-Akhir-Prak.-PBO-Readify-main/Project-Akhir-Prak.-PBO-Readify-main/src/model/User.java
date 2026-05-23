/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import enums.roleUser;
import java.sql.Timestamp;

/**
 *
 * @author ASUS
 */
public class User {
    private int id_user;
    private String username, password, namaLengkap;
    private roleUser roleuser;
    private Timestamp createdAt;
    
    public User(int id_user, String username, String password, String namaLengkap, roleUser roleuser, Timestamp createdAt){
        this.id_user = id_user;
        this.username = username;
        this.password = password;
        this.namaLengkap = namaLengkap;
        this.roleuser = roleuser;
        this.createdAt = createdAt;
    }
    
    public int getIdUser() {return id_user;}
    public void setIdUser(int id_user) {this.id_user = id_user;}
    
    public String getUsername() {return username;}
    public void setUsername(String username) {this.username = username;}
    
    public String getPassword() {return password;}
    public void setPassword (String password) {this.password = password;}
        
    
    public String getNamaLengkap() {return namaLengkap;}
    public void setNamaLengkap(String namaLengkap) {this.namaLengkap = namaLengkap;}
    
    public roleUser getRoleUser() {return roleuser;}
    public void setRoleUser(roleUser roleuser) {this.roleuser = roleuser;}
    
    
    public Timestamp getCreatedAt() {return createdAt;}
    public void setCreatedAt(Timestamp createdAt) {this.createdAt = createdAt;}
    
    //cek apakah user adalah admin
    public boolean isAdmin(){
        return this.roleuser == roleUser.ADMIN;
    }
    
    @Override
    public String toString() {
        return "=== USER ==="
                + "\nId User          = " + id_user
                + "\nUsername        = " + username
                + "\nNama       = " + namaLengkap
                + "\nRole   = " + roleuser;
    }
}
