/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package view;
import helper.Session;
import helper.UiUtil;
import helper.Validator;
import controller.PeminjamanController;
import model.User;
import model.Peminjaman;

import javax.swing.*;
import java.awt.*;
import java.util.List;

/**
 *
 * @author ASUS
 */
public class ProfileFrame extends javax.swing.JFrame {
    private User user;
    private PeminjamanController peminjamanController;

    public ProfileFrame() {
        initComponents();
        setSize(1366, 768);
        setLocationRelativeTo(null);
        setResizable(false);

        user = Session.getCurrentUser();
        peminjamanController = new PeminjamanController();

        loadProfile();
        
        btnWishlist.addActionListener(e -> { new WishlistFrame().setVisible(true); dispose(); });
        btnRiwayat.addActionListener(e -> { new RiwayatFrame().setVisible(true); dispose(); });
        btnProfile.addActionListener(e -> { new ProfileFrame().setVisible(true); dispose(); });
        btnLogout.addActionListener(e -> { Session.logout(); new LoginFrame().setVisible(true); dispose(); });
    }

    private void loadProfile() {
        panelDetail.setLayout(new BorderLayout(0, 20));
        panelDetail.setBackground(new Color(255, 252, 236));
        panelDetail.setBorder(BorderFactory.createEmptyBorder(30, 40, 30, 40));

        // ── Info User ──
        JPanel panelInfo = new JPanel(new GridLayout(0, 1, 0, 10));
        panelInfo.setBackground(new Color(255, 252, 236));

        JLabel lblJudul = new JLabel("Profil Saya");
        lblJudul.setFont(new Font("Arial Rounded MT Bold", Font.PLAIN, 22));
        lblJudul.setForeground(new Color(107, 79, 78));

        JLabel lblNama     = new JLabel("Nama     : " + user.getNamaLengkap());
        JLabel lblUsername = new JLabel("Username : " + user.getUsername());
        JLabel lblRole     = new JLabel("Role     : " + user.getRoleUser().getValue());

        Font fontInfo = new Font("Arial", Font.PLAIN, 14);
        for (JLabel lbl : new JLabel[]{ lblNama, lblUsername, lblRole }) {
            lbl.setFont(fontInfo);
            lbl.setForeground(new Color(33, 33, 33));
        }

        panelInfo.add(lblJudul);
        panelInfo.add(Box.createVerticalStrut(5));
        panelInfo.add(lblNama);
        panelInfo.add(lblUsername);
        panelInfo.add(lblRole);

        // ── Ganti Password ──
        JPanel panelGantiPass = new JPanel(new GridLayout(0, 1, 0, 8));
        panelGantiPass.setBackground(new Color(255, 252, 236));
        panelGantiPass.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(new Color(107, 79, 78)),
            "Ganti Password",
            javax.swing.border.TitledBorder.LEFT,
            javax.swing.border.TitledBorder.TOP,
            new Font("Arial Rounded MT Bold", Font.PLAIN, 13),
            new Color(107, 79, 78)
        ));

        JPasswordField txtPassBaru    = new JPasswordField();
        JPasswordField txtKonfirmPass = new JPasswordField();

        panelGantiPass.add(new JLabel("Password Baru:"));
        panelGantiPass.add(txtPassBaru);
        panelGantiPass.add(new JLabel("Konfirmasi Password:"));
        panelGantiPass.add(txtKonfirmPass);

        JButton btnSimpan = new JButton("Simpan Password");
        btnSimpan.setBackground(new Color(107, 79, 78));
        btnSimpan.setForeground(Color.WHITE);
        btnSimpan.setFocusPainted(false);
        btnSimpan.setBorderPainted(false);
        btnSimpan.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnSimpan.setFont(new Font("Arial Rounded MT Bold", Font.PLAIN, 13));
        btnSimpan.addActionListener(e -> {
            String passBaru   = new String(txtPassBaru.getPassword());
            String konfirmasi = new String(txtKonfirmPass.getPassword());
            if (!Validator.isRequired(this, passBaru, "Password baru")) return;
            if (!Validator.isMinLength(this, passBaru, 6, "Password baru")) return;
            if (!Validator.isPasswordMatch(this, passBaru, konfirmasi)) return;
            // TODO: update via UserDAO
            UiUtil.showInfo(this, "Password berhasil diubah!");
            txtPassBaru.setText("");
            txtKonfirmPass.setText("");
        });
        panelGantiPass.add(btnSimpan);

        // ── Ringkasan Peminjaman ──
        List<Peminjaman> aktif = peminjamanController.getPeminjamanAktif();
        JLabel lblRingkasan = new JLabel("Peminjaman Aktif: " + aktif.size() + " buku");
        lblRingkasan.setFont(new Font("Arial Rounded MT Bold", Font.PLAIN, 14));
        lblRingkasan.setForeground(new Color(107, 79, 78));

        JPanel panelRingkasan = new JPanel(new FlowLayout(FlowLayout.LEFT));
        panelRingkasan.setBackground(new Color(244, 241, 226));
        panelRingkasan.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        panelRingkasan.add(lblRingkasan);

        // ── Susun ke panelDetail ──
        JPanel panelKonten = new JPanel();
        panelKonten.setLayout(new BoxLayout(panelKonten, BoxLayout.Y_AXIS));
        panelKonten.setBackground(new Color(255, 252, 236));
        panelKonten.add(panelInfo);
        panelKonten.add(Box.createVerticalStrut(20));
        panelKonten.add(panelRingkasan);
        panelKonten.add(Box.createVerticalStrut(20));
        panelKonten.add(panelGantiPass);

        panelDetail.add(panelKonten, BorderLayout.NORTH);
    }
    
    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel3 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        btnBeranda = new javax.swing.JButton();
        btnPeminjaman = new javax.swing.JButton();
        btnWishlist = new javax.swing.JButton();
        btnRiwayat = new javax.swing.JButton();
        btnProfile = new javax.swing.JButton();
        btnLogout = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        panelDetail = new javax.swing.JPanel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel3.setBackground(new java.awt.Color(107, 79, 78));
        jPanel3.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setBackground(new java.awt.Color(254, 255, 236));
        jLabel1.setFont(new java.awt.Font("Birds of Paradise  Personal use", 2, 36)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(254, 255, 236));
        jLabel1.setText("R");
        jLabel1.setIconTextGap(0);
        jPanel3.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 40, 60, 70));

        jLabel2.setFont(new java.awt.Font("Apple Garamond", 0, 36)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(254, 255, 236));
        jLabel2.setText("eadify");
        jPanel3.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(90, 50, 90, 40));

        btnBeranda.setBackground(new java.awt.Color(255, 255, 225));
        btnBeranda.setFont(new java.awt.Font("Apple Garamond", 0, 18)); // NOI18N
        btnBeranda.setText("Beranda");
        btnBeranda.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBerandaActionPerformed(evt);
            }
        });
        jPanel3.add(btnBeranda, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 110, 130, 30));

        btnPeminjaman.setBackground(new java.awt.Color(255, 255, 225));
        btnPeminjaman.setFont(new java.awt.Font("Apple Garamond", 0, 18)); // NOI18N
        btnPeminjaman.setText("Peminjaman");
        btnPeminjaman.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnPeminjamanActionPerformed(evt);
            }
        });
        jPanel3.add(btnPeminjaman, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 150, 130, 30));

        btnWishlist.setBackground(new java.awt.Color(255, 255, 225));
        btnWishlist.setFont(new java.awt.Font("Apple Garamond", 0, 18)); // NOI18N
        btnWishlist.setText("Wishlist");
        btnWishlist.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnWishlistActionPerformed(evt);
            }
        });
        jPanel3.add(btnWishlist, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 190, 130, 30));

        btnRiwayat.setBackground(new java.awt.Color(255, 255, 225));
        btnRiwayat.setFont(new java.awt.Font("Apple Garamond", 0, 18)); // NOI18N
        btnRiwayat.setText("Riwayat");
        btnRiwayat.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRiwayatActionPerformed(evt);
            }
        });
        jPanel3.add(btnRiwayat, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 230, 130, 30));

        btnProfile.setBackground(new java.awt.Color(255, 255, 225));
        btnProfile.setFont(new java.awt.Font("Apple Garamond", 0, 18)); // NOI18N
        btnProfile.setText("Profile");
        btnProfile.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnProfileActionPerformed(evt);
            }
        });
        jPanel3.add(btnProfile, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 270, 130, 30));

        btnLogout.setBackground(new java.awt.Color(255, 255, 225));
        btnLogout.setFont(new java.awt.Font("Apple Garamond", 0, 18)); // NOI18N
        btnLogout.setText("Logout");
        btnLogout.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLogoutActionPerformed(evt);
            }
        });
        jPanel3.add(btnLogout, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 310, 130, 30));

        panelDetail.setBackground(new java.awt.Color(255, 252, 236));

        javax.swing.GroupLayout panelDetailLayout = new javax.swing.GroupLayout(panelDetail);
        panelDetail.setLayout(panelDetailLayout);
        panelDetailLayout.setHorizontalGroup(
            panelDetailLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 742, Short.MAX_VALUE)
        );
        panelDetailLayout.setVerticalGroup(
            panelDetailLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 525, Short.MAX_VALUE)
        );

        jScrollPane1.setViewportView(panelDetail);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, 216, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 578, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(jScrollPane1)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnBerandaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBerandaActionPerformed
        new MainFrame().setVisible(true);
        dispose();
    }//GEN-LAST:event_btnBerandaActionPerformed

    private void btnPeminjamanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPeminjamanActionPerformed
        new PeminjamanFrame().setVisible(true);
            dispose();
    }//GEN-LAST:event_btnPeminjamanActionPerformed

    private void btnWishlistActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnWishlistActionPerformed
        new WishlistFrame().setVisible(true);
            dispose();
    }//GEN-LAST:event_btnWishlistActionPerformed

    private void btnRiwayatActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRiwayatActionPerformed
        new RiwayatFrame().setVisible(true);
            dispose();
    }//GEN-LAST:event_btnRiwayatActionPerformed

    private void btnProfileActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnProfileActionPerformed
        new ProfileFrame().setVisible(true);
            dispose();
    }//GEN-LAST:event_btnProfileActionPerformed

    private void btnLogoutActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLogoutActionPerformed
        Session.logout();
        new LoginFrame().setVisible(true);
            dispose();
    }//GEN-LAST:event_btnLogoutActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(ProfileFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(ProfileFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(ProfileFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(ProfileFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new ProfileFrame().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnBeranda;
    private javax.swing.JButton btnLogout;
    private javax.swing.JButton btnPeminjaman;
    private javax.swing.JButton btnProfile;
    private javax.swing.JButton btnRiwayat;
    private javax.swing.JButton btnWishlist;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JPanel panelDetail;
    // End of variables declaration//GEN-END:variables
}
