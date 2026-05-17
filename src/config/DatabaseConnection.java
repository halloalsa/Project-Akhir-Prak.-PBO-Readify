/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 *
 * @author ASUS
 */
public class DatabaseConnection {

    private static final String URL =
            "jdbc:mysql://localhost:3306/readify_db";

    private static final String USER =
            "root";

    private static final String PASSWORD =
            "";

    // SIMPAN CONNECTION
    private static Connection connection;

    // GET CONNECTION
    public static Connection getConnection() {

        try {

            Class.forName(
                    "com.mysql.cj.jdbc.Driver"
            );

            connection =
                    DriverManager.getConnection(
                            URL,
                            USER,
                            PASSWORD
                    );

            System.out.println(
                    "Koneksi database berhasil!"
            );

            return connection;

        } catch (ClassNotFoundException | SQLException e) {

            System.out.println(
                    "Koneksi gagal: " + e.getMessage()
            );

            return null;
        }
    }

    // TEST CONNECTION
    public static boolean testConnection() {

        try {

            getConnection();

            return true;

        } catch (Exception e) {

            return false;
        }
    }

    // CLOSE CONNECTION
    public static void closeConnection() {

        try {

            if (connection != null) {

                connection.close();

                System.out.println(
                        "Koneksi ditutup."
                );
            }

        } catch (Exception e) {

            e.printStackTrace();
        }
    }
}