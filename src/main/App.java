/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package main;

import config.DatabaseConnection;
import helper.ColorTheme;
import view.LoginFrame;

import javax.swing.*;

/**
 *
 * @author ASUS
 */
public class App {

    public static void main(String[] args) {

        // Set Look and Feel
        try {

            UIManager.setLookAndFeel(
                    UIManager.getSystemLookAndFeelClassName()
            );

            UIManager.put(
                    "OptionPane.background",
                    ColorTheme.BACKGROUND
            );

            UIManager.put(
                    "Panel.background",
                    ColorTheme.BACKGROUND
            );

        } catch (Exception e) {

            e.printStackTrace();
        }

        SwingUtilities.invokeLater(() -> {

            // TEST DATABASE
            if (!DatabaseConnection.testConnection()) {

                JOptionPane.showMessageDialog(
                        null,
                        "Koneksi database gagal!",
                        "Error",
                        JOptionPane.ERROR_MESSAGE
                );

                return;
            }

            // OPEN LOGIN
            new LoginFrame().setVisible(true);
        });

        // CLOSE CONNECTION SAAT APP DITUTUP
        Runtime.getRuntime().addShutdownHook(
                new Thread(DatabaseConnection::closeConnection)
        );
    }
}