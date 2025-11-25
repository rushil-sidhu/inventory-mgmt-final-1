package org.example.form;


import org.example.db.UserDB;

import java.awt.EventQueue;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.Color;
import java.awt.Font;
import java.awt.geom.RoundRectangle2D;
import javax.swing.border.AbstractBorder;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Insets;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class Newpassword_frame extends JFrame {

    private static final long serialVersionUID = 1L;
    private JPanel contentPane;
    private JPasswordField newPasswordField;
    private JPasswordField repeatPasswordField;

    /**
     * Launch the application.
     */
    public static void main(String[] args) {
        EventQueue.invokeLater(new Runnable() {
            public void run() {
                String email = "testemail@gmail.com";
                try {
                    Newpassword_frame frame = new Newpassword_frame(email);
                    frame.setVisible(true);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }

    /**
     * Create the frame.
     */
    public Newpassword_frame(String email) {
        setTitle("Java Mug - New Password");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 450, 550);
        setLocationRelativeTo(null);
        contentPane = new JPanel();
        contentPane.setBackground(new Color(253, 245, 230)); // Light cream
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        setContentPane(contentPane);
        contentPane.setLayout(null);

        // Main Panel
        JPanel mainPanel = new JPanel();
        mainPanel.setBackground(new Color(255, 255, 255, 200));
        mainPanel.setBounds(50, 50, 350, 430);
        mainPanel.setLayout(null);
        contentPane.add(mainPanel);

        // Title
        JLabel lblTitle = new JLabel("JAVA MUG");
        lblTitle.setHorizontalAlignment(SwingConstants.CENTER);
        lblTitle.setFont(new Font("Arial Rounded MT Bold", Font.BOLD, 36));
        lblTitle.setForeground(new Color(90, 50, 30));
        lblTitle.setBounds(10, 30, 330, 45);
        mainPanel.add(lblTitle);

        // Subtitle
        JLabel lblSubtitle = new JLabel("Reset Password");
        lblSubtitle.setHorizontalAlignment(SwingConstants.CENTER);
        lblSubtitle.setFont(new Font("Arial", Font.PLAIN, 18));
        lblSubtitle.setForeground(new Color(150, 120, 100));
        lblSubtitle.setBounds(10, 75, 330, 25);
        mainPanel.add(lblSubtitle);

        // New Password Field
        newPasswordField = new JPasswordField();
        newPasswordField.setFont(new Font("Arial", Font.PLAIN, 14));
        newPasswordField.setBounds(40, 130, 270, 40);
        newPasswordField.setBackground(new Color(240, 220, 180));
        newPasswordField.setBorder(new RoundBorder(15, new Color(220, 220, 220)));
        mainPanel.add(newPasswordField);

        JLabel lblNewPassword = new JLabel("Enter New Password");
        lblNewPassword.setFont(new Font("Arial", Font.PLAIN, 12));
        lblNewPassword.setForeground(new Color(90, 50, 30));
        lblNewPassword.setBounds(40, 115, 200, 15);
        mainPanel.add(lblNewPassword);

        // Repeat Password Field
        repeatPasswordField = new JPasswordField();
        repeatPasswordField.setFont(new Font("Arial", Font.PLAIN, 14));
        repeatPasswordField.setBounds(40, 210, 270, 40);
        repeatPasswordField.setBackground(new Color(240, 220, 180));
        repeatPasswordField.setBorder(new RoundBorder(15, new Color(220, 220, 220)));
        mainPanel.add(repeatPasswordField);

        JLabel lblRepeatPassword = new JLabel("Repeat Password");
        lblRepeatPassword.setFont(new Font("Arial", Font.PLAIN, 12));
        lblRepeatPassword.setForeground(new Color(90, 50, 30));
        lblRepeatPassword.setBounds(40, 195, 200, 15);
        mainPanel.add(lblRepeatPassword);

        // Message Label
        JLabel lblMessage = new JLabel("");
        lblMessage.setHorizontalAlignment(SwingConstants.CENTER);
        lblMessage.setFont(new Font("Arial", Font.ITALIC, 11));
        lblMessage.setForeground(Color.RED);
        lblMessage.setBounds(40, 263, 270, 15);
        mainPanel.add(lblMessage);

        // Reset Button
        JButton btnReset = new JButton("RESET");
        btnReset.setFont(new Font("Arial Rounded MT Bold", Font.BOLD, 16));
        btnReset.setForeground(new Color(90, 50, 30));
        btnReset.setBackground(new Color(240, 220, 180));
        btnReset.setBounds(40, 290, 270, 45);
        btnReset.setFocusPainted(false);
        btnReset.setBorder(new RoundBorder(25, new Color(240, 220, 180)));
        mainPanel.add(btnReset);

        btnReset.addActionListener(e -> {
            String pass1 = new String(newPasswordField.getPassword());
            String pass2 = new String(repeatPasswordField.getPassword());

            if (!pass1.equals(pass2)) {
                lblMessage.setText("Passwords do not match!");
            } else if (pass1.isEmpty()) {
                lblMessage.setText("Password cannot be empty!");
            } else {
                resetPasssword(email, pass1);
            }
        });

        // Back to Login
        JLabel lblLoginLink = new JLabel("Back to Login");
        lblLoginLink.setHorizontalAlignment(SwingConstants.CENTER);
        lblLoginLink.setCursor(new Cursor(Cursor.HAND_CURSOR));
        lblLoginLink.setFont(new Font("Arial", Font.PLAIN, 11));
        lblLoginLink.setForeground(new Color(0, 128, 192));
        lblLoginLink.setBounds(40, 365, 270, 15);
        mainPanel.add(lblLoginLink);

        lblLoginLink.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                // Close the current new password frame
                Newpassword_frame.this.dispose();

                // Open the Login page
                Loginpage login = new Loginpage();
                login.setVisible(true);
            }
        });

    }

    private void resetPasssword( String email, String newPassword) {
        UserDB db = new UserDB();
        boolean success = db.resetPassword(email, newPassword);
        if (!success) {
            JOptionPane.showMessageDialog(this, "Reset password failed. Please try again.");
        }
        else {
            JOptionPane.showMessageDialog(this, "Password reset successfully! Please login with your new password.");
            // Close the current new password frame
            Newpassword_frame.this.dispose();

            // Open the Login page
            Loginpage login = new Loginpage();
            login.setVisible(true);
        }
    }


    /**
     * Rounded border class
     */
    private static class RoundBorder extends AbstractBorder {
        private int radius;
        private Color color;

        RoundBorder(int radius, Color color) {
            this.radius = radius;
            this.color = color;
        }

        @Override
        public void paintBorder(Component c, Graphics g, int x, int y, int width, int height) {
            Graphics2D g2d = (Graphics2D) g.create();
            g2d.setColor(color);
            g2d.draw(new RoundRectangle2D.Double(x, y, width - 1, height - 1, radius, radius));
            g2d.dispose();
        }

        @Override
        public Insets getBorderInsets(Component c) {
            return new Insets(this.radius / 2, this.radius / 2, this.radius / 2, this.radius / 2);
        }

        @Override
        public Insets getBorderInsets(Component c, Insets insets) {
            insets.left = insets.top = insets.right = insets.bottom = this.radius / 2;
            return insets;
        }
    }
}
