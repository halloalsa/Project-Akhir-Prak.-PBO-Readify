/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package helper;
import model.User;

/**
 *
 * @author ASUS
 */
public class Session {
    private static User currentUser = null;
    
    //menyimpan user yang sedang login
    public static void login(User user) {
        currentUser = user;
    }
    
    //mengambil user yang sedang login
    public static User getCurrentUser(){
        return currentUser;
    }
    
    //hapus sesi saat logout
    public static void logout(){
        currentUser = null;
    }
    
    //mengecek apakah ada user yang sedang login
    public static boolean isLoggedIn(){
        return currentUser !=null;
    }
    
    //mengecek apakah user yang login adalah seorang admin
    public static boolean isAdmin(){
        return currentUser !=null && currentUser.isAdmin(); 
    }
}
