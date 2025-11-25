package org.example.form;

import org.example.db.InventoryDB;
import org.example.db.Item;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import java.awt.*;

public class Edititem_frame extends JFrame {
    private Runnable refreshCallback;

    public void setRefreshCallback(Runnable refreshCallback) {
        this.refreshCallback = refreshCallback;
    }

    public interface EditItemHandler {
        void onSave(Item item);
        void onDelete(Item item);
        void onCancel();
    }

    private EditItemHandler handler;
    private JTextField nameField, unitField, quantityField, lowStockField, avgSaleField;
    private JTextArea notesArea;
    private Item originalItem;

    // Default constructor (no-arg) so Home_frame can call it
    public Edititem_frame() {
        this(true); // default: delete button visible
    }

    // Original constructor
    public Edititem_frame(boolean canDelete) {
        setTitle("Edit Item");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setBounds(100, 100, 450, 480);
        setLocationRelativeTo(null);

        JPanel contentPane = new JPanel();
        contentPane.setBackground(new Color(253, 245, 230));
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        setContentPane(contentPane);
        contentPane.setLayout(null);

        JPanel mainPanel = new JPanel();
        mainPanel.setBackground(Color.WHITE);
        mainPanel.setBounds(25, 25, 385, 390);
        mainPanel.setLayout(null);
        contentPane.add(mainPanel);

        JLabel lblTitle = new JLabel("Edit Item");
        lblTitle.setFont(new Font("Arial Rounded MT Bold", Font.BOLD, 20));
        lblTitle.setForeground(new Color(90, 50, 30));
        lblTitle.setBounds(20, 20, 200, 30);
        mainPanel.add(lblTitle);

        nameField = addLabelAndField(mainPanel, "Item Name", 20, 70, 240, 30);
        unitField = addLabelAndField(mainPanel, "Unit", 270, 70, 90, 30);
        quantityField = addLabelAndField(mainPanel, "Quantity", 20, 150, 90, 30);
        lowStockField = addLabelAndField(mainPanel, "Low Stock At", 120, 150, 90, 30);
        avgSaleField = addLabelAndField(mainPanel, "Avg. Daily Sale", 220, 150, 90, 30);

        JLabel lblNotes = new JLabel("Notes (optional)");
        lblNotes.setFont(new Font("Arial", Font.PLAIN, 12));
        lblNotes.setBounds(20, 190, 100, 15);
        mainPanel.add(lblNotes);

        notesArea = new JTextArea();
        notesArea.setFont(new Font("Arial", Font.PLAIN, 12));
        notesArea.setLineWrap(true);
        notesArea.setWrapStyleWord(true);
        JScrollPane notesScrollPane = new JScrollPane(notesArea);
        notesScrollPane.setBounds(20, 210, 340, 80);
        notesScrollPane.setBorder(new LineBorder(new Color(200, 200, 200)));
        mainPanel.add(notesScrollPane);

        JButton cancelBtn = new JButton("Cancel");
        cancelBtn.setFont(new Font("Arial Rounded MT Bold", Font.PLAIN, 12));
        cancelBtn.setBounds(170, 320, 80, 35);
        cancelBtn.setBackground(new Color(230, 230, 230));
        mainPanel.add(cancelBtn);

        JButton saveBtn = new JButton("Save Item");
        saveBtn.setFont(new Font("Arial Rounded MT Bold", Font.BOLD, 12));
        saveBtn.setBounds(260, 320, 100, 35);
        saveBtn.setBackground(new Color(200, 180, 140));
        saveBtn.setForeground(new Color(90, 50, 30));
        mainPanel.add(saveBtn);

        JButton deleteBtn = new JButton("Delete Item");
        deleteBtn.setBounds(23, 320, 124, 35);
        deleteBtn.setFont(new Font("Arial Rounded MT Bold", Font.PLAIN, 12));
        deleteBtn.setBackground(new Color(220, 20, 60));
        deleteBtn.setForeground(new Color(90, 50, 30));
        deleteBtn.setVisible(canDelete);
        mainPanel.add(deleteBtn);

        // Actions
        cancelBtn.addActionListener(e -> { if(handler!=null) handler.onCancel(); dispose(); });
        saveBtn.addActionListener(e -> {
            if (!validateInput()) return;
            Item item = getItem();
            InventoryDB inventoryDB = new InventoryDB();
            boolean saved = inventoryDB.updateItem(item);
            if (saved) {
                JOptionPane.showMessageDialog(this, "Item saved successfully.", "Success", JOptionPane.INFORMATION_MESSAGE);
                // Refresh home page after successful save
                if (refreshCallback != null) {
                    SwingUtilities.invokeLater(refreshCallback);
                }
                dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Failed to save item.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        deleteBtn.addActionListener(e -> {
            int confirm = JOptionPane.showConfirmDialog(
                    this,
                    "Are you sure you want to delete this item?",
                    "Confirm Delete",
                    JOptionPane.YES_NO_OPTION
            );

            if (confirm == JOptionPane.YES_OPTION && originalItem != null) {
                InventoryDB inventoryDB = new InventoryDB();
                boolean deleted = inventoryDB.deleteItemById(originalItem.getId());
                if (deleted) {
                    JOptionPane.showMessageDialog(this, "Item deleted successfully.", "Success", JOptionPane.INFORMATION_MESSAGE);

                    // Refresh home page after successful delete
                    if (refreshCallback != null) {
                        SwingUtilities.invokeLater(refreshCallback);
                    }
                    dispose();
                } else {
                    JOptionPane.showMessageDialog(this, "Failed to delete item.", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

    }

    public Edititem_frame(String itemName) {
        // TODO Auto-generated constructor stub
    }

    private JTextField addLabelAndField(JPanel panel, String label, int x, int y, int width, int height){
        JLabel lbl = new JLabel(label);
        lbl.setFont(new Font("Arial", Font.PLAIN, 12));
        lbl.setBounds(x, y-20, width, 15);
        panel.add(lbl);
        JTextField field = new JTextField();
        field.setFont(new Font("Arial", Font.PLAIN, 12));
        field.setBounds(x, y, width, height);
        field.setBorder(new LineBorder(new Color(200,200,200)));
        panel.add(field);
        return field;
    }

    private boolean validateInput(){
        if(nameField.getText().trim().isEmpty()){
            JOptionPane.showMessageDialog(this,"Item name cannot be empty.","Validation Error",JOptionPane.WARNING_MESSAGE);
            return false;
        }
        try{
            Double.parseDouble(quantityField.getText());
            Double.parseDouble(lowStockField.getText());
            Double.parseDouble(avgSaleField.getText());
        }catch(NumberFormatException e){
            JOptionPane.showMessageDialog(this,"Quantity, Low Stock, and Avg. Sale must be valid numbers.","Validation Error",JOptionPane.WARNING_MESSAGE);
            return false;
        }
        return true;
    }

    public void setHandler(EditItemHandler handler){ this.handler = handler; }
    public void setItem(Item item){
        this.originalItem = item;
        nameField.setText(item.getName());
        unitField.setText(item.getUnit());
        quantityField.setText(String.valueOf(item.getQuantity()));
        lowStockField.setText(String.valueOf(item.getLowThresholdLimit()));
        avgSaleField.setText(String.valueOf(item.getAverageDailyConsumption()));
        notesArea.setText(item.getNotes());

    }
    public Item getItem() {
        long itemId = (originalItem != null) ? originalItem.getId() : 0;
        return new Item(
                itemId, // Use the original item's ID
                nameField.getText().trim(),
                Integer.parseInt(quantityField.getText()),
                unitField.getText().trim(),
                Double.parseDouble(avgSaleField.getText()),
                Integer.parseInt(lowStockField.getText()),
                notesArea.getText().trim(),
                0

        );
    }

    public static void main(String[] args){
        SwingUtilities.invokeLater(() -> {
            Edititem_frame frame = new Edititem_frame();
            frame.setHandler(new EditItemHandler(){
                public void onSave(Item item){ System.out.println("Saved "+item.getName()); }
                public void onDelete(Item item){ System.out.println("Deleted "+item.getName()); }
                public void onCancel(){ System.out.println("Cancelled"); }
            });
            frame.setVisible(true);
        });
    }
}
