/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import DAO.UserDAO;
import helper.Session;
import model.User;

/**
 *
 * @author ASUS
 */
public class LoginController {
    private UserDAO userDAO;

    public LoginController() {
        this.userDAO = new UserDAO();
    }

    // Login, kembalikan true jika berhasil, false jika gagal
    public boolean login(String username, String password) {
        if (username == null || username.isBlank() ||
            password == null || password.isBlank()) {
            return false;
        }

        User user = userDAO.login(username, password);
        if (user != null) {
            Session.login(user);
            return true;
        }
        return false;
    }

    // Logout hapus sesi
    public void logout() {
        Session.logout();
    }

    // Ambil nama user yang sedang login (untuk ditampilkan di UI)
    public String getNamaUserLogin() {
        if (Session.isLoggedIn()) {
            return Session.getCurrentUser().getNamaLengkap();
        }
        return "";
    }

    // Cek apakah user yang login adalah admin
    public boolean isAdmin() {
        return Session.isAdmin();
    }
}
