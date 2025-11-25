package org.example.form;

import org.example.db.InventoryDB;
import org.example.db.Item;

import java.awt.Color;
import java.awt.EventQueue;
import java.awt.Font;
import java.util.List;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import javax.swing.table.DefaultTableModel;

public class Additem_frame extends JFrame {

    private static final long serialVersionUID = 1L;
    private JPanel contentPane;
    private JTextField itemNameField;
    private JTextField unitField;
    private JTextField currentQuantityField;
    private JTextField lowStockField;
    private JTextField avgSaleField;
    private Home_frame home_frame;
    private Runnable refreshCallback;

    public void setRefreshCallback(Runnable callback) {
        this.refreshCallback = callback;
    }


    /**
     * Launch the application.
     */
    public static void main(String[] args) {
        EventQueue.invokeLater(new Runnable() {
            public void run() {
                try {
                    Additem_frame frame = new Additem_frame();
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
    public Additem_frame() {

        setTitle("Add New Item");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE); // Closes only this window
        setBounds(100, 100, 450, 480);
        setLocationRelativeTo(null); // Center the frame
        contentPane = new JPanel();
        contentPane.setBackground(new Color(253, 245, 230)); // Beige background
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        setContentPane(contentPane);
        contentPane.setLayout(null);

        // Main container panel that looks like a dialog
        JPanel mainPanel = new JPanel();
        mainPanel.setBackground(Color.WHITE);
        mainPanel.setBounds(25, 25, 385, 390);
        mainPanel.setLayout(null);
        contentPane.add(mainPanel);

        // Title Label
        JLabel lblTitle = new JLabel("Add New Item");
        lblTitle.setHorizontalAlignment(SwingConstants.LEFT);
        lblTitle.setFont(new Font("Arial Rounded MT Bold", Font.BOLD, 20));
        lblTitle.setForeground(new Color(90, 50, 30));
        lblTitle.setBounds(20, 20, 200, 30);
        mainPanel.add(lblTitle);

        // --- Form Fields ---

        // Item Name
        JLabel lblItemName = new JLabel("Item Name");
        lblItemName.setFont(new Font("Arial", Font.PLAIN, 12));
        lblItemName.setBounds(20, 70, 150, 15);
        mainPanel.add(lblItemName);

        itemNameField = new JTextField();
        itemNameField.setFont(new Font("Arial", Font.PLAIN, 12));
        itemNameField.setBounds(20, 90, 160, 30);
        itemNameField.setBorder(new LineBorder(new Color(200, 200, 200)));
        mainPanel.add(itemNameField);

        // Unit
        JLabel lblUnit = new JLabel("Unit (e.g., kg, pcs)");
        lblUnit.setFont(new Font("Arial", Font.PLAIN, 12));
        lblUnit.setBounds(200, 70, 150, 15);
        mainPanel.add(lblUnit);

        unitField = new JTextField();
        unitField.setFont(new Font("Arial", Font.PLAIN, 12));
        unitField.setBounds(200, 90, 160, 30);
        unitField.setBorder(new LineBorder(new Color(200, 200, 200)));
        mainPanel.add(unitField);

        // Current Quantity
        JLabel lblCurrentQuantity = new JLabel("Current Quantity");
        lblCurrentQuantity.setFont(new Font("Arial", Font.PLAIN, 12));
        lblCurrentQuantity.setBounds(20, 140, 150, 15);
        mainPanel.add(lblCurrentQuantity);

        currentQuantityField = new JTextField();
        currentQuantityField.setFont(new Font("Arial", Font.PLAIN, 12));
        currentQuantityField.setBounds(20, 160, 100, 30);
        currentQuantityField.setBorder(new LineBorder(new Color(200, 200, 200)));
        mainPanel.add(currentQuantityField);

        // Low Stock At
        JLabel lblLowStock = new JLabel("Low Stock At");
        lblLowStock.setFont(new Font("Arial", Font.PLAIN, 12));
        lblLowStock.setBounds(140, 140, 100, 15);
        mainPanel.add(lblLowStock);

        lowStockField = new JTextField();
        lowStockField.setFont(new Font("Arial", Font.PLAIN, 12));
        lowStockField.setBounds(140, 160, 100, 30);
        lowStockField.setBorder(new LineBorder(new Color(200, 200, 200)));
        mainPanel.add(lowStockField);

        // Avg. Daily Sale
        JLabel lblAvgSale = new JLabel("Avg. Daily Sale");
        lblAvgSale.setFont(new Font("Arial", Font.PLAIN, 12));
        lblAvgSale.setBounds(260, 140, 100, 15);
        mainPanel.add(lblAvgSale);

        avgSaleField = new JTextField();
        avgSaleField.setFont(new Font("Arial", Font.PLAIN, 12));
        avgSaleField.setBounds(260, 160, 100, 30);
        avgSaleField.setBorder(new LineBorder(new Color(200, 200, 200)));
        mainPanel.add(avgSaleField);

        // Notes
        JLabel lblNotes = new JLabel("Notes (optional)");
        lblNotes.setFont(new Font("Arial", Font.PLAIN, 12));
        lblNotes.setBounds(20, 210, 150, 15);
        mainPanel.add(lblNotes);

        JTextArea notesArea = new JTextArea();
        notesArea.setFont(new Font("Arial", Font.PLAIN, 12));
        notesArea.setBorder(new LineBorder(new Color(200, 200, 200)));

        JScrollPane notesScrollPane = new JScrollPane(notesArea);
        notesScrollPane.setBounds(20, 230, 340, 80);
        mainPanel.add(notesScrollPane);

        // --- Buttons ---

        // Cancel Button
        JButton btnCancel = new JButton("Cancel");
        btnCancel.setFont(new Font("Arial Rounded MT Bold", Font.PLAIN, 12));
        btnCancel.setBounds(180, 330, 80, 35);
        btnCancel.setBackground(new Color(230, 230, 230));
        btnCancel.addActionListener(e -> dispose()); // Closes the window
        mainPanel.add(btnCancel);

        // Save Item Button
        JButton btnSave = new JButton("Save Item");
        btnSave.setFont(new Font("Arial Rounded MT Bold", Font.BOLD, 12));
        btnSave.setBounds(270, 330, 90, 35);
        btnSave.setBackground(new Color(200, 180, 140)); // Beige color
        btnSave.setForeground(new Color(90, 50, 30));
        btnSave.addActionListener(e -> {
            // Add logic to save the new item here
            System.out.println("Save Item clicked!");
            dispose();
        });
        mainPanel.add(btnSave);
        btnSave.addActionListener(e -> {
            String name = itemNameField.getText().trim();
            String unit = unitField.getText().trim();
            int quantity = Integer.parseInt(currentQuantityField.getText().trim());
            int lowThreshold = Integer.parseInt(lowStockField.getText().trim());
            double avgSale = Double.parseDouble(avgSaleField.getText().trim());
            String notes = notesArea.getText().trim();

            org.example.db.InventoryDB db = new org.example.db.InventoryDB();
            boolean success = db.createItem(name, quantity, unit, avgSale, lowThreshold, notes);

            if (success) {
                if (refreshCallback != null) {
                    SwingUtilities.invokeLater(refreshCallback);
                    javax.swing.JOptionPane.showMessageDialog(this, "Item added successfully!");
                }
                  dispose();
            } else {
                javax.swing.JOptionPane.showMessageDialog(this, "Failed to add item.", "Error", javax.swing.JOptionPane.ERROR_MESSAGE);
            }
        });
    }


}
