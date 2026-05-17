/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package view;

import javax.swing.*;
import java.awt.*;

/**
 *
 * @author ASUS
 */
public class PinjamCard extends JPanel {

    public PinjamCard(String judul, String imagePath) {

        setPreferredSize(new Dimension(700, 200));
        setBackground(new Color(107,79,78));

        setLayout(new BorderLayout());

        JPanel content = new JPanel();
        content.setBackground(new Color(255,252,236));
        content.setLayout(new BorderLayout(15,15));

        try {

            ImageIcon icon = new ImageIcon(
                getClass().getResource(imagePath)
            );

            Image img = icon.getImage().getScaledInstance(
                120,
                160,
                Image.SCALE_SMOOTH
            );

            JLabel lblCover = new JLabel(
                new ImageIcon(img)
            );

            content.add(lblCover, BorderLayout.WEST);

        } catch(Exception e) {

            content.add(new JLabel("No Image"));
        }

        JPanel kanan = new JPanel();
        kanan.setBackground(new Color(255,252,236));
        kanan.setLayout(new GridLayout(4,1));

        JLabel lblJudul = new JLabel(judul);

        JLabel lblTanggal = new JLabel(
            "Tanggal Pinjam : 17 Mei 2026"
        );

        JLabel lblStatus = new JLabel(
            "Status : Dipinjam"
        );

        JButton btnKembali = new JButton(
            "Kembalikan"
        );

        kanan.add(lblJudul);
        kanan.add(lblTanggal);
        kanan.add(lblStatus);
        kanan.add(btnKembali);

        content.add(kanan, BorderLayout.CENTER);

        add(content, BorderLayout.CENTER);
    }
}