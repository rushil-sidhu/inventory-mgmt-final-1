package org.example.form;

import org.example.db.User;
import org.example.db.UserDB;

import java.awt.EventQueue;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import java.awt.Color;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.JPasswordField;
import javax.swing.JComboBox;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JButton;
import javax.swing.SwingConstants;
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

public class Register_frame extends JFrame {

    private static final long serialVersionUID = 1L;
    private JPanel contentPane;
    private JTextField usernameField;
    private JTextField emailField;
    private JPasswordField passwordField;
    private JPasswordField repeatPasswordField;
    private JLabel lblMessage;

    /**
     * Launch the application.
     */
    public static void main(String[] args) {
        EventQueue.invokeLater(new Runnable() {
            public void run() {
                try {
                    Register_frame frame = new Register_frame();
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
    public Register_frame() {
        setTitle("Java Mug - Create Account");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 450, 650); // Made it a bit taller for the extra fields
        setLocationRelativeTo(null); // Center the frame
        contentPane = new JPanel();
        contentPane.setBackground(new Color(253, 245, 230)); // A light cream background
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        setContentPane(contentPane);
        contentPane.setLayout(null);

        // Main container panel
        JPanel mainPanel = new JPanel();
        mainPanel.setBackground(new Color(255, 255, 255, 200)); // Semi-transparent white
        mainPanel.setBounds(50, 50, 350, 530);
        mainPanel.setLayout(null);
        contentPane.add(mainPanel);

        // Title Label
        JLabel lblTitle = new JLabel("JAVA MUG");
        lblTitle.setHorizontalAlignment(SwingConstants.CENTER);
        lblTitle.setFont(new Font("Arial Rounded MT Bold", Font.BOLD, 36));
        lblTitle.setForeground(new Color(90, 50, 30)); // Brown color
        lblTitle.setBounds(10, 20, 330, 45);
        mainPanel.add(lblTitle);

        // Subtitle Label
        JLabel lblSubtitle = new JLabel("Create Account");
        lblSubtitle.setHorizontalAlignment(SwingConstants.CENTER);
        lblSubtitle.setFont(new Font("Arial", Font.PLAIN, 18));
        lblSubtitle.setForeground(new Color(150, 120, 100)); // Lighter brown
        lblSubtitle.setBounds(10, 65, 330, 25);
        mainPanel.add(lblSubtitle);

        // --- Form Fields ---

        // Username
        JLabel lblUsername = new JLabel("Username");
        lblUsername.setFont(new Font("Arial", Font.PLAIN, 12));
        lblUsername.setForeground(new Color(90, 50, 30));
        lblUsername.setBounds(40, 110, 100, 15);
        mainPanel.add(lblUsername);

        usernameField = new JTextField();
        usernameField.setFont(new Font("Arial", Font.PLAIN, 14));
        usernameField.setColumns(10);
        usernameField.setBounds(40, 130, 270, 35);
        usernameField.setBackground(new Color(240, 220, 180));
        usernameField.setBorder(new RoundBorder(15, new Color(220, 220, 220)));
        mainPanel.add(usernameField);

        // Email Address
        JLabel lblEmail = new JLabel("Email Address");
        lblEmail.setFont(new Font("Arial", Font.PLAIN, 12));
        lblEmail.setForeground(new Color(90, 50, 30));
        lblEmail.setBounds(40, 175, 100, 15);
        mainPanel.add(lblEmail);

        emailField = new JTextField();
        emailField.setFont(new Font("Arial", Font.PLAIN, 14));
        emailField.setColumns(10);
        emailField.setBounds(40, 195, 270, 35);
        emailField.setBackground(new Color(240, 220, 180));
        emailField.setBorder(new RoundBorder(15, new Color(220, 220, 220)));
        mainPanel.add(emailField);

        // Password
        JLabel lblPassword = new JLabel("Password");
        lblPassword.setFont(new Font("Arial", Font.PLAIN, 12));
        lblPassword.setForeground(new Color(90, 50, 30));
        lblPassword.setBounds(40, 240, 100, 15);
        mainPanel.add(lblPassword);

        passwordField = new JPasswordField();
        passwordField.setFont(new Font("Arial", Font.PLAIN, 14));
        passwordField.setBounds(40, 260, 270, 35);
        passwordField.setBackground(new Color(240, 220, 180));
        passwordField.setBorder(new RoundBorder(15, new Color(220, 220, 220)));
        mainPanel.add(passwordField);

        // Repeat Password
        JLabel lblRepeatPassword = new JLabel("Repeat Password");
        lblRepeatPassword.setFont(new Font("Arial", Font.PLAIN, 12));
        lblRepeatPassword.setForeground(new Color(90, 50, 30));
        lblRepeatPassword.setBounds(40, 305, 120, 15);
        mainPanel.add(lblRepeatPassword);

        repeatPasswordField = new JPasswordField();
        repeatPasswordField.setFont(new Font("Arial", Font.PLAIN, 14));
        repeatPasswordField.setBounds(40, 325, 270, 35);
        repeatPasswordField.setBackground(new Color(240, 220, 180));
        repeatPasswordField.setBorder(new RoundBorder(15, new Color(220, 220, 220)));
        mainPanel.add(repeatPasswordField);

        // Staff Role Dropdown
        JLabel lblStaffRole = new JLabel("Job Role");
        lblStaffRole.setFont(new Font("Arial", Font.PLAIN, 12));
        lblStaffRole.setForeground(new Color(90, 50, 30));
        lblStaffRole.setBounds(40, 370, 120, 15);
        mainPanel.add(lblStaffRole);

        JComboBox<String> roleComboBox = new JComboBox<>();
        roleComboBox.setModel(new DefaultComboBoxModel<>(new String[] {"Staff", "Manager", "Owner"}));
        roleComboBox.setBounds(40, 390, 270, 35);
        roleComboBox.setBackground(new Color(240, 220, 180));
        // Note: Styling JComboBox border is more complex, so we use the default look.
        mainPanel.add(roleComboBox);

        // Message Label
        lblMessage = new JLabel();
        lblMessage.setHorizontalAlignment(SwingConstants.CENTER);
        lblMessage.setFont(new Font("Arial", Font.ITALIC, 11));
        lblMessage.setForeground(Color.RED);
        lblMessage.setBounds(40, 430, 270, 15);
        mainPanel.add(lblMessage);

        // Create Account Button
        JButton btnCreateAccount = new JButton("CREATE ACCOUNT");
        btnCreateAccount.setFont(new Font("Arial Rounded MT Bold", Font.BOLD, 16));
        btnCreateAccount.setForeground(new Color(90, 50, 30));
        btnCreateAccount.setBackground(new Color(240, 220, 180));
        btnCreateAccount.setBounds(40, 450, 270, 40);
        btnCreateAccount.setFocusPainted(false);
        btnCreateAccount.setBorder(new RoundBorder(25, new Color(240, 220, 180)));
        mainPanel.add(btnCreateAccount);
        btnCreateAccount.addActionListener(e -> {
            // Add account creation logic here
            System.out.println("Create Account button clicked!");
        });

        // Login Link
        // Login Link
        JLabel lblLoginLink = new JLabel("Already have an account?  Login here");
        lblLoginLink.setHorizontalAlignment(SwingConstants.CENTER);
        lblLoginLink.setCursor(new Cursor(Cursor.HAND_CURSOR));
        lblLoginLink.setFont(new Font("Arial", Font.PLAIN, 11));
        lblLoginLink.setForeground(new Color(0, 128, 192));
        lblLoginLink.setBounds(40, 500, 270, 15);
        mainPanel.add(lblLoginLink);

        // === WIRE TO LOGIN PAGE ===
        lblLoginLink.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                // Close the current registration page
                Register_frame.this.dispose();

                // Open the login page
                Loginpage login = new Loginpage();
                login.setVisible(true);
            }
        });


        btnCreateAccount.addActionListener(e -> {
            String username = usernameField.getText();
            String email = emailField.getText();
            String password = new String(passwordField.getPassword());
            String repeatPassword = new String(repeatPasswordField.getPassword());

            if (!password.equals(repeatPassword)) {
                lblMessage.setText("Passwords do not match");
                return; // stop here
            }

            lblMessage.setText(""); // clear any previous message
            registerUser(username, email, password, (String) roleComboBox.getSelectedItem());
        });



    }
    private void registerUser(String username, String email, String password, String role) {
        UserDB registrationDB = new UserDB();
        boolean success = registrationDB.registerUser(username.toLowerCase(), password, email, role);
        if (success) {
            User user = registrationDB.getUserByUsername(username.toLowerCase());
            this.dispose();
            Home_frame home = new Home_frame(user);
            home.setVisible(true);
        } else {
            JOptionPane.showMessageDialog(this, "Registration failed. Please try again.");
        }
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
