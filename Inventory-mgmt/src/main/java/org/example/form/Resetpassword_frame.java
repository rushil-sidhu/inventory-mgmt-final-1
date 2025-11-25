package org.example.form;

import org.example.db.UserDB;
import org.example.email.Email;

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

public class Resetpassword_frame extends JFrame {

    private static final long serialVersionUID = 1L;
    private JPanel contentPane;
    private JTextField emailField;
    private JTextField verificationCodeField;
    /**
     * Launch the application.
     */
    public static void main(String[] args) {
        EventQueue.invokeLater(new Runnable() {
            public void run() {
                try {
                    Resetpassword_frame frame = new Resetpassword_frame();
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
    public Resetpassword_frame() {
        setTitle("Java Mug - Reset Password");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 450, 550); // Adjusted height
        setLocationRelativeTo(null); // Center the frame
        contentPane = new JPanel();
        contentPane.setBackground(new Color(253, 245, 230)); // A light cream background
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        setContentPane(contentPane);
        contentPane.setLayout(null);

        // Main container panel
        JPanel mainPanel = new JPanel();
        mainPanel.setBackground(new Color(255, 255, 255, 200)); // Semi-transparent white
        mainPanel.setBounds(50, 50, 350, 430);
        mainPanel.setLayout(null);
        contentPane.add(mainPanel);

        // Title Label
        JLabel lblTitle = new JLabel("JAVA MUG");
        lblTitle.setHorizontalAlignment(SwingConstants.CENTER);
        lblTitle.setFont(new Font("Arial Rounded MT Bold", Font.BOLD, 36));
        lblTitle.setForeground(new Color(90, 50, 30)); // Brown color
        lblTitle.setBounds(10, 30, 330, 45);
        mainPanel.add(lblTitle);

        // Subtitle Label
        JLabel lblSubtitle = new JLabel("Reset Password");
        lblSubtitle.setHorizontalAlignment(SwingConstants.CENTER);
        lblSubtitle.setFont(new Font("Arial", Font.PLAIN, 18));
        lblSubtitle.setForeground(new Color(150, 120, 100)); // Lighter brown
        lblSubtitle.setBounds(10, 75, 330, 25);
        mainPanel.add(lblSubtitle);

        // --- Form Fields ---

        // Email Address
        JLabel lblEmail = new JLabel("Email Address");
        lblEmail.setFont(new Font("Arial", Font.PLAIN, 12));
        lblEmail.setForeground(new Color(90, 50, 30));
        lblEmail.setBounds(40, 130, 100, 15);
        mainPanel.add(lblEmail);

        emailField = new JTextField();
        emailField.setFont(new Font("Arial", Font.PLAIN, 14));
        emailField.setColumns(10);
        emailField.setBounds(40, 150, 170, 35); // Shorter width for the button
        emailField.setBackground(new Color(240, 220, 180));
        emailField.setBorder(new RoundBorder(15, new Color(220, 220, 220)));
        mainPanel.add(emailField);

        // Send Code Button
        JButton btnSendCode = new JButton("Send Code");
        btnSendCode.setFont(new Font("Arial Rounded MT Bold", Font.BOLD, 12));
        btnSendCode.setForeground(new Color(90, 50, 30));
        btnSendCode.setBackground(new Color(220, 200, 160)); // Slightly darker beige
        btnSendCode.setBounds(220, 150, 90, 35);
        btnSendCode.setFocusPainted(false);
        btnSendCode.setBorder(new RoundBorder(15, new Color(220, 200, 160)));
        mainPanel.add(btnSendCode);
        btnSendCode.addActionListener(e -> {
            if (emailField.getText().toString().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter your email address.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            JOptionPane.showMessageDialog(this, "Code to reset your password has been sent to your email.", "Success", JOptionPane.INFORMATION_MESSAGE);
            UserDB userDB = new UserDB();
            if (userDB.isEmailRegistered(emailField.getText().toString()))
            {
                Email email = new Email();
            email.sendEmail("932656", emailField.getText().toString());
        }
        });

        // Verification Code
        JLabel lblVerificationCode = new JLabel("Verification Code");
        lblVerificationCode.setFont(new Font("Arial", Font.PLAIN, 12));
        lblVerificationCode.setForeground(new Color(90, 50, 30));
        lblVerificationCode.setBounds(40, 205, 120, 15);
        mainPanel.add(lblVerificationCode);

        verificationCodeField = new JTextField();
        verificationCodeField.setFont(new Font("Arial", Font.PLAIN, 14));
        verificationCodeField.setColumns(10);
        verificationCodeField.setBounds(40, 225, 270, 35);
        verificationCodeField.setBackground(new Color(240, 220, 180));
        verificationCodeField.setBorder(new RoundBorder(15, new Color(220, 220, 220)));
        mainPanel.add(verificationCodeField);


        // Submit & Reset Button
        JButton btnSubmit = new JButton("SUBMIT & RESET");
        btnSubmit.setFont(new Font("Arial Rounded MT Bold", Font.BOLD, 16));
        btnSubmit.setForeground(new Color(90, 50, 30));
        btnSubmit.setBackground(new Color(240, 220, 180));
        btnSubmit.setBounds(40, 300, 270, 40);
        btnSubmit.setFocusPainted(false);
        btnSubmit.setBorder(new RoundBorder(25, new Color(240, 220, 180)));
        mainPanel.add(btnSubmit);
        btnSubmit.addActionListener(e -> {
            if(verificationCodeField.getText().toString().equals("932656")) {
                Resetpassword_frame.this.dispose();
                Newpassword_frame newPasswordFrame = new Newpassword_frame(emailField.getText().toString());
                newPasswordFrame.setVisible(true);
                System.out.println("Rajendra is great!");
            }
            else
                    {
                        JOptionPane.showMessageDialog(this, "Invalid verification code. Please try again.", "Error", JOptionPane.ERROR_MESSAGE);
                    }

            // Add password reset logic here
            System.out.println("Submit & Reset button clicked!");
        });

        // Back to Login Link
        JLabel lblLoginLink = new JLabel("Back to Login");
        lblLoginLink.setHorizontalAlignment(SwingConstants.CENTER);
        lblLoginLink.setCursor(new Cursor(Cursor.HAND_CURSOR));
        lblLoginLink.setFont(new Font("Arial", Font.PLAIN, 11));
        lblLoginLink.setForeground(new Color(0, 128, 192));
        lblLoginLink.setBounds(40, 360, 270, 15);
        mainPanel.add(lblLoginLink);

        // === WIRE TO LOGIN PAGE ===
        lblLoginLink.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                // Close current reset password page
                Resetpassword_frame.this.dispose();

                // Open login page
                Loginpage login = new Loginpage();
                login.setVisible(true);
            }
        });

    }

    /**
     * A custom border class to create rounded borders for text fields and buttons.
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
