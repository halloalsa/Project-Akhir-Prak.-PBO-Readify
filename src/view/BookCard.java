/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package view;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
/**
 *
 * @author ASUS
 */

public class BookCard extends JPanel {

    public BookCard(
            String judul,
            String imagePath
    ) {

        setPreferredSize(
            new Dimension(150, 250)
        );

        setBackground(
            new Color(107,79,78)
        );

        setLayout(
            new BorderLayout()
        );

        try {

            ImageIcon icon = new ImageIcon(
                getClass().getResource(
                    imagePath
                )
            );

            Image img = icon.getImage().getScaledInstance(
                140,
                200,
                Image.SCALE_SMOOTH
            );

JLabel lblCover = new JLabel(
    new ImageIcon(img)
);

lblCover.setHorizontalAlignment(
    JLabel.CENTER
);

lblCover.setCursor(
    new Cursor(Cursor.HAND_CURSOR)
);

lblCover.addMouseListener(
    new MouseAdapter() {

        @Override
        public void mouseClicked(
                MouseEvent e
        ) {

        new DetailFrame(judul, imagePath).setVisible(true);
            
        }
    }
);

add(
    lblCover,
    BorderLayout.CENTER
);

        } catch (Exception e) {

            JLabel error = new JLabel(
                "No Image",
                JLabel.CENTER
            );

            error.setForeground(
                Color.WHITE
            );

            add(
                error,
                BorderLayout.CENTER
            );
        }

        JLabel lblJudul = new JLabel(
            judul,
            JLabel.CENTER
        );

        lblJudul.setForeground(
            Color.WHITE
        );

        lblJudul.setFont(
            new Font(
                "Arial",
                Font.PLAIN,
                12
            )
        );

        add(
            lblJudul,
            BorderLayout.SOUTH
        );
    }
}