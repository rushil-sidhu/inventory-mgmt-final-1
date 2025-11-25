// src/main/java/org/example/form/Loginpage.java
package org.example.form;

import org.example.db.User;
import org.example.db.UserDB;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.AbstractBorder;
import java.awt.*;
import java.awt.event.*;
import java.awt.geom.RoundRectangle2D;
import java.util.Arrays;

public class Loginpage extends JFrame {

    private static final long serialVersionUID = 1L;
    private JPanel contentPane;
    private JTextField usernameField;
    private JPasswordField passwordField;
    private JLabel lblMessage;

//    public static void main(String[] args) {
//        EventQueue.invokeLater(() -> {
//            try {
//                Loginpage frame = new Loginpage();
//                frame.setVisible(true);
//            } catch (Exception e) {
//                e.printStackTrace();
//            }
//        });
//    }

    public Loginpage() {
        setTitle("Java Mug - Login");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 450, 600);
        setLocationRelativeTo(null);
        contentPane = new JPanel(new GridBagLayout());
        contentPane.setBackground(new Color(253, 245, 230));
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        setContentPane(contentPane);

        setupUI();
    }

    private void setupUI() {
        JPanel mainPanel = new JPanel(new GridBagLayout());
        mainPanel.setBackground(new Color(255, 255, 255, 200));
        mainPanel.setPreferredSize(new Dimension(350, 480));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel lblTitle = new JLabel("JAVA MUG", SwingConstants.CENTER);
        lblTitle.setFont(new Font("Arial Rounded MT Bold", Font.BOLD, 36));
        lblTitle.setForeground(new Color(90, 50, 30));
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        mainPanel.add(lblTitle, gbc);

        JLabel lblSubtitle = new JLabel("Caffeine Bean Inventory", SwingConstants.CENTER);
        lblSubtitle.setFont(new Font("Arial", Font.PLAIN, 14));
        lblSubtitle.setForeground(new Color(150, 120, 100));
        gbc.gridy = 1;
        mainPanel.add(lblSubtitle, gbc);

        JLabel lblUsername = new JLabel("Username");
        lblUsername.setFont(new Font("Arial", Font.PLAIN, 12));
        lblUsername.setForeground(new Color(90, 50, 30));
        gbc.gridy = 2; gbc.gridwidth = 1;
        mainPanel.add(lblUsername, gbc);

        usernameField = new JTextField();
        usernameField.setPreferredSize(new Dimension(250, 40));
        usernameField.setFont(new Font("Arial", Font.PLAIN, 18));
        usernameField.setBackground(new Color(240, 220, 180));
        usernameField.setForeground(Color.BLACK);
        usernameField.setFont(new Font("Arial", Font.PLAIN, 14));
        usernameField.setBorder(new RoundBorder(15, new Color(253, 245, 230)));
        gbc.gridy = 3; gbc.gridwidth = 2;
        mainPanel.add(usernameField, gbc);

        JLabel lblPassword = new JLabel("Password");
        lblPassword.setFont(new Font("Arial", Font.PLAIN, 12));
        lblPassword.setForeground(new Color(90, 50, 30));
        gbc.gridy = 4; gbc.gridwidth = 1;
        mainPanel.add(lblPassword, gbc);

        passwordField = new JPasswordField();
        passwordField.setPreferredSize(new Dimension(250, 40));
        passwordField.setFont(new Font("Arial", Font.PLAIN, 18));
        passwordField.setBackground(new Color(240, 220, 180));
        passwordField.setForeground(Color.BLACK);
        passwordField.setFont(new Font("Arial", Font.PLAIN, 14));
        passwordField.setBorder(new RoundBorder(15, new Color(220, 220, 220)));
        gbc.gridy = 5; gbc.gridwidth = 2;
        mainPanel.add(passwordField, gbc);

        lblMessage = new JLabel(" ", SwingConstants.CENTER);
        lblMessage.setFont(new Font("Arial", Font.ITALIC, 11));
        lblMessage.setForeground(Color.RED);
        gbc.gridy = 6;
        mainPanel.add(lblMessage, gbc);

        JPanel linkPanel = new JPanel(new BorderLayout());
        linkPanel.setOpaque(false);

        JLabel lblForgotPassword = new JLabel("Forgot Password?");
        lblForgotPassword.setFont(new Font("Arial", Font.PLAIN, 11));
        lblForgotPassword.setForeground(new Color(0, 128, 192));
        lblForgotPassword.setCursor(new Cursor(Cursor.HAND_CURSOR));
        lblForgotPassword.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                Loginpage.this.dispose();
                new Resetpassword_frame().setVisible(true);
            }
        });
        linkPanel.add(lblForgotPassword, BorderLayout.WEST);

        JLabel lblRegisterNow = new JLabel("Register Now", SwingConstants.RIGHT);
        lblRegisterNow.setFont(new Font("Arial", Font.PLAIN, 11));
        lblRegisterNow.setForeground(new Color(0, 128, 192));
        lblRegisterNow.setCursor(new Cursor(Cursor.HAND_CURSOR));
        lblRegisterNow.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                Loginpage.this.dispose();
                new Register_frame().setVisible(true);
            }
        });
        linkPanel.add(lblRegisterNow, BorderLayout.EAST);

        gbc.gridy = 7; gbc.gridwidth = 2;
        mainPanel.add(linkPanel, gbc);

        JButton btnLogin = new JButton("LOGIN");
        btnLogin.setPreferredSize(new Dimension(250, 50));
        btnLogin.setFont(new Font("Arial Rounded MT Bold", Font.BOLD, 22));
        btnLogin.setFont(new Font("Arial Rounded MT Bold", Font.BOLD, 16));
        btnLogin.setForeground(new Color(90, 50, 30));
        btnLogin.setBackground(new Color(222, 184, 135));
        btnLogin.setFocusPainted(false);
        btnLogin.setBorder(new RoundBorder(25, new Color(240, 220, 180)));
        btnLogin.addActionListener(e -> {
            btnLogin.setEnabled(false);
            loginUser(usernameField.getText().trim(), passwordField.getPassword());
            btnLogin.setEnabled(true);
        });
        gbc.gridy = 8; gbc.gridwidth = 2;
        mainPanel.add(btnLogin, gbc);

        contentPane.add(mainPanel);
    }

    private void loginUser(String username, char[] password) {
        if (username.isEmpty() || password.length == 0) {
            lblMessage.setText("Please enter username and password.");
            Arrays.fill(password, '\0');
            return;
        }
        try {
            UserDB userDB = new UserDB();
            boolean success = userDB.signInUser(username.toLowerCase(), new String(password));
            if (success) {
                User user = userDB.getUserByUsername(username.toLowerCase());
                Home_frame homeFrame = new Home_frame(user);
                lblMessage.setText("");
                this.dispose();
                homeFrame.setVisible(true);
            } else {
                lblMessage.setText("Incorrect username or password");
            }
        } catch (Exception ex) {
            lblMessage.setText("Login failed. Please try again.");
        } finally {
            Arrays.fill(password, '\0');
        }
    }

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
    }
}