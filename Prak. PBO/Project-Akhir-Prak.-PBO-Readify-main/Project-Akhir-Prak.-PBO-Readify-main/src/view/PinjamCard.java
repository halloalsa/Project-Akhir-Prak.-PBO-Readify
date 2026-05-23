/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package view;
import controller.PeminjamanController;
import helper.ColorTheme;
import helper.DateHelper;
import helper.UiUtil;
import model.Peminjaman;

import javax.swing.*;
import java.awt.*;

/**
 *
 * @author ASUS
 */
public class PinjamCard extends JPanel {

     public PinjamCard(Peminjaman peminjaman, Runnable onKembali) {

        setPreferredSize(new Dimension(700, 180));
        setBackground(ColorTheme.BACKGROUND);
        setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));
        setLayout(new BorderLayout(15, 0));

        // Cover buku
        try {
            ImageIcon icon = new ImageIcon(
                getClass().getResource(peminjaman.getBuku().getCoverPath())
            );
            Image img = icon.getImage().getScaledInstance(100, 140, Image.SCALE_SMOOTH);
            JLabel lblCover = new JLabel(new ImageIcon(img));
            add(lblCover, BorderLayout.WEST);
        } catch (Exception e) {
            JLabel noImg = new JLabel("No Image", JLabel.CENTER);
            noImg.setPreferredSize(new Dimension(100, 140));
            add(noImg, BorderLayout.WEST);
        }

        // Info peminjaman
        JPanel panelInfo = new JPanel(new GridLayout(5, 1, 0, 4));
        panelInfo.setBackground(ColorTheme.BACKGROUND);

        Font fontLabel = new Font("Arial Rounded MT Bold", Font.PLAIN, 13);
        Font fontValue = new Font("Arial", Font.PLAIN, 13);

        JLabel lblJudul = new JLabel(peminjaman.getBuku().getJudul());
        lblJudul.setFont(new Font("Arial Rounded MT Bold", Font.PLAIN, 15));
        lblJudul.setForeground(ColorTheme.PRIMARY);

        JLabel lblPinjam = new JLabel("Tanggal Pinjam  : " +
                DateHelper.formatTanggal(peminjaman.getTanggalPinjam()));
        lblPinjam.setFont(fontValue);

        JLabel lblKembali = new JLabel("Tanggal Kembali : " +
                DateHelper.formatTanggal(peminjaman.getTanggalKembali()));
        lblKembali.setFont(fontValue);

        // Label sisa hari dengan warna
        String labelSisa = DateHelper.labelSisaHari(peminjaman.getTanggalKembali());
        JLabel lblSisa = new JLabel(labelSisa);
        lblSisa.setFont(fontLabel);
        lblSisa.setForeground(DateHelper.isTerlambat(peminjaman.getTanggalKembali())
                ? ColorTheme.DANGER : ColorTheme.SUCCESS);

        JLabel lblStatus = new JLabel("Status : " + peminjaman.getStatus().getValue());
        lblStatus.setFont(fontValue);

        panelInfo.add(lblJudul);
        panelInfo.add(lblPinjam);
        panelInfo.add(lblKembali);
        panelInfo.add(lblSisa);
        panelInfo.add(lblStatus);

        add(panelInfo, BorderLayout.CENTER);

        // Tombol kembalikan
        if (!peminjaman.isDikembalikan()) {
            JButton btnKembali = new JButton("Kembalikan");
            btnKembali.setBackground(ColorTheme.PRIMARY);
            btnKembali.setForeground(Color.WHITE);
            btnKembali.setFont(new Font("Arial Rounded MT Bold", Font.PLAIN, 12));
            btnKembali.setFocusPainted(false);
            btnKembali.setBorderPainted(false);
            btnKembali.setCursor(new Cursor(Cursor.HAND_CURSOR));
            btnKembali.addActionListener(e -> {
                PeminjamanController controller = new PeminjamanController();
                boolean berhasil = controller.kembalikanBuku(peminjaman.getPeminjamanId());
                if (berhasil) {
                    UiUtil.showInfo(this, "Buku berhasil dikembalikan.");
                    if (onKembali != null) onKembali.run();
                } else {
                    UiUtil.showError(this, "Gagal mengembalikan buku.");
                }
            });

            JPanel panelBtn = new JPanel(new FlowLayout(FlowLayout.CENTER));
            panelBtn.setBackground(ColorTheme.BACKGROUND);
            panelBtn.add(btnKembali);
            add(panelBtn, BorderLayout.EAST);
        }
    }
}