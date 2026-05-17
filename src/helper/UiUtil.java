/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package helper;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.geom.RoundRectangle2D;

/**
 *
 * @author ASUS
 */
public class UiUtil {

    // Rounded Button
    public static void styleButton(JButton button, Color bgColor, Color fgColor) {

        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setContentAreaFilled(false);
        button.setOpaque(false);

        button.setForeground(fgColor);
        button.setFont(new Font("Segoe UI", Font.BOLD, 14));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));

        button.setBorder(new EmptyBorder(10, 20, 10, 20));

        button.setUI(new javax.swing.plaf.basic.BasicButtonUI() {
            @Override
            public void paint(Graphics g, JComponent c) {

                Graphics2D g2 = (Graphics2D) g.create();

                g2.setRenderingHint(
                        RenderingHints.KEY_ANTIALIASING,
                        RenderingHints.VALUE_ANTIALIAS_ON
                );

                g2.setColor(bgColor);

                g2.fillRoundRect(
                        0,
                        0,
                        c.getWidth(),
                        c.getHeight(),
                        20,
                        20
                );

                super.paint(g2, c);

                g2.dispose();
            }
        });
    }

    // Rounded Panel
    public static JPanel createRoundedPanel(Color color, int radius) {

        return new JPanel() {

            @Override
            protected void paintComponent(Graphics g) {

                Graphics2D g2 = (Graphics2D) g.create();

                g2.setRenderingHint(
                        RenderingHints.KEY_ANTIALIASING,
                        RenderingHints.VALUE_ANTIALIAS_ON
                );

                g2.setColor(color);

                g2.fill(new RoundRectangle2D.Double(
                        0,
                        0,
                        getWidth(),
                        getHeight(),
                        radius,
                        radius
                ));

                g2.dispose();

                super.paintComponent(g);
            }
        };
    }

    // Resize Image
    public static ImageIcon resizeIcon(String path, int width, int height) {

        ImageIcon icon = new ImageIcon(path);

        Image image = icon.getImage();

        Image scaled = image.getScaledInstance(
                width,
                height,
                Image.SCALE_SMOOTH
        );

        return new ImageIcon(scaled);
    }

    // Custom Message Dialog
    public static void showInfo(Component parent, String message) {

        JOptionPane.showMessageDialog(
                parent,
                message,
                "Readify",
                JOptionPane.INFORMATION_MESSAGE
        );
    }

    public static void showError(Component parent, String message) {

        JOptionPane.showMessageDialog(
                parent,
                message,
                "Error",
                JOptionPane.ERROR_MESSAGE
        );
    }
}