package org.example.form;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.example.db.InventoryDB;
import org.example.db.Item;
import org.example.db.User;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.EventQueue;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Insets;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.io.File;
import java.io.FileOutputStream;
import java.sql.SQLOutput;
import java.text.SimpleDateFormat;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.List;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.filechooser.FileNameExtensionFilter;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import javax.swing.table.TableCellEditor;
import javax.swing.table.TableCellRenderer;

public class Home_frame extends JFrame {

    private JPanel contentPane;
    private JTable table;



    // Theme colors
    public static final Color COLOR_CRITICAL = new Color(255, 204, 203); // Soft Coral
    public static final Color COLOR_WARNING  = new Color(255, 242, 170); // Warm Yellow
    public static final Color COLOR_OK       = new Color(204, 240, 214); // Fresh Mint
    public static final Color HEADER_BROWN   = new Color(90, 50, 30);
    public static final Color SELECTION_COLOR = new Color(200, 220, 240);
    public static final Color BACKGROUND_CREAM = new Color(253, 245, 230);


    public Home_frame(User user) {
        setTitle("Java Mug - Home");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setLocationRelativeTo(null);

        // Content pane
        contentPane = new JPanel(new BorderLayout(10, 20));
        contentPane.setBackground(BACKGROUND_CREAM);
        contentPane.setBorder(new EmptyBorder(20, 20, 20, 20));
        setContentPane(contentPane);

        // ===== TOP PANEL =====
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setOpaque(false);

        JPanel titlePanel = new JPanel(new java.awt.GridLayout(2, 1));
        titlePanel.setOpaque(false);
        JLabel lblWelcome = new JLabel("Welcome to Java Mug!");
        lblWelcome.setFont(new Font("Arial Rounded MT Bold", Font.BOLD, 32));
        lblWelcome.setForeground(HEADER_BROWN);
        JLabel lblUser = new JLabel("Welcome, " + user.getUsername() + " (" + user.getRole() + ")");
        lblUser.setFont(new Font("Arial", Font.PLAIN, 16));
        lblUser.setForeground(new Color(150, 120, 100));
        titlePanel.add(lblWelcome);
        titlePanel.add(lblUser);

        JLabel lblLogout = new JLabel("Log Out");
        lblLogout.setFont(new Font("Arial", Font.BOLD, 14));
        lblLogout.setForeground(new Color(0, 128, 192));
        lblLogout.setCursor(new Cursor(Cursor.HAND_CURSOR));
        lblLogout.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                dispose(); // close Home_frame
                Loginpage login = new Loginpage();
                login.setVisible(true);
            }
        });


        topPanel.add(titlePanel, BorderLayout.WEST);
        topPanel.add(lblLogout, BorderLayout.EAST);
        contentPane.add(topPanel, BorderLayout.NORTH);

        // Inventory header
        JPanel centerPanel = new JPanel(new BorderLayout(0, 10));
        centerPanel.setOpaque(false);
        JLabel lblInventory = new JLabel("Inventory Status");
        lblInventory.setFont(new Font("Arial Rounded MT Bold", Font.BOLD, 20));
        lblInventory.setForeground(HEADER_BROWN);
        lblInventory.setBorder(new EmptyBorder(0, 0, 5, 0));
        centerPanel.add(lblInventory, BorderLayout.NORTH);

        // Fetch items from DB
        InventoryDB db = new InventoryDB();
        List<Item> items = db.getAllItems();

// Prepare table data
        String[] columnNames = {"Item Name", "Quantity", "Unit", "Est. Empty (Days)", "Last Update", "Quick Adjust", "Edit", "ID"};
        Object[][] data = new Object[items.size()][8];
        for (int i = 0; i < items.size(); i++) {
            Item item = items.get(i);
            data[i][0] = item.getName();
            data[i][1] = item.getQuantity();
            data[i][2] = item.getUnit();
            data[i][3] = item.getAverageDailyConsumption() > 0 ?
                    String.valueOf((int)Math.ceil(item.getQuantity() / item.getAverageDailyConsumption())) : "N/A";
            System.out.println("Rajendra " + item.getUpdatedTime());
            data[i][4] = item.getUpdatedTime()> 0 ?
                    new SimpleDateFormat("yyyy-MM-dd HH:mm").format(item.getUpdatedTime()) : "N/A";
            data[i][5] = "";
            data[i][6] = "Edit";
            data[i][7] = item.getId(); // Hidden ID column

        }



        DefaultTableModel model = new DefaultTableModel(data, columnNames) {
            @Override
            public boolean isCellEditable(int row, int column) {
                // Only Quick Adjust is editable (we attach a custom editor there)
                return column == 5;
            }
        };

        // Table
        table = new JTable(model);
        table.removeColumn(table.getColumnModel().getColumn(7));
        table.setFont(new Font("Arial", Font.PLAIN, 14));
        table.setRowHeight(40);
        table.setShowGrid(false);
        table.setIntercellSpacing(new Dimension(0, 1));
        table.setSelectionBackground(SELECTION_COLOR);
        table.setFocusable(false);             // Kill focus ring
        table.setBorder(null);
      //  table.removeColumn(table.getColumnModel().getColumn(7));// Kill any table border

        // Column widths
        table.getColumnModel().getColumn(0).setPreferredWidth(150);
        table.getColumnModel().getColumn(5).setPreferredWidth(150);
        table.getColumnModel().getColumn(6).setPreferredWidth(80);

        // Cell renderers
        table.setDefaultRenderer(Object.class, new InventoryCellRenderer());

        // Header
        JTableHeader header = table.getTableHeader();
        header.setReorderingAllowed(false);
        header.setPreferredSize(new Dimension(header.getWidth(), 45));
        header.setDefaultRenderer(new HeaderRenderer());

        // ScrollPane
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(null);                             // No border on scrollpane
        scrollPane.getViewport().setBackground(BACKGROUND_CREAM);
        scrollPane.getViewport().setBorder(null);               // No viewport border

        // Keep a sensible height so Manage Stock sits closer under the table
        int headerH = header.getPreferredSize().height;
        int visibleRows = Math.min(8, model.getRowCount());     // show up to 8 rows before scrolling
        int prefH = headerH + table.getRowHeight() * visibleRows + 2;
        scrollPane.setPreferredSize(new Dimension(0, prefH));

        centerPanel.add(scrollPane, BorderLayout.CENTER);

        // Custom Quick Adjust column (renderer + editor)
        table.getColumnModel().getColumn(5).setCellRenderer(new AdjustCellRenderer());
        table.getColumnModel().getColumn(5).setCellEditor(new AdjustCellEditor());

        // Manage Stock panel (placed right below the table)
        JPanel managePanel = new JPanel(new BorderLayout(0, 10));
        managePanel.setOpaque(false);

        JLabel lblManage = new JLabel("Manage Stock");
        lblManage.setFont(new Font("Arial Rounded MT Bold", Font.BOLD, 18));
        lblManage.setForeground(HEADER_BROWN);
        if (!"Staff".equalsIgnoreCase(user.getRole())) {
            managePanel.add(lblManage, BorderLayout.NORTH);
        }


        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 0));
        buttonPanel.setOpaque(false);

        JButton btnAdd = new JButton("Add Item");
        JButton btnReport = new JButton("Download Report");
        JButton btnDeleteAll = new JButton("Delete All Items");

        styleButton(btnAdd, new Color(150, 75, 0), Color.WHITE, new Dimension(140, 35));
        styleButton(btnReport, new Color(0, 120, 215), Color.WHITE, new Dimension(180, 35));
        styleButton(btnDeleteAll, new Color(220, 20, 60), Color.WHITE, new Dimension(180, 35));


        if ( user.getRole().equalsIgnoreCase("Owner") ) {
            buttonPanel.add(btnDeleteAll);
            buttonPanel.add(btnReport);
            buttonPanel.add(btnAdd);
        } else if ( user.getRole().equalsIgnoreCase("Manager") ) {
            buttonPanel.add(btnAdd);
        }
        managePanel.add(buttonPanel, BorderLayout.CENTER);
        btnReport.addActionListener(e -> downloadExcelReport());
        btnAdd.addActionListener(e -> {
            Additem_frame addItem = new Additem_frame();
            addItem.setRefreshCallback(() -> {
                System.out.println("Refresh callback executed!"); // Debug log
                refreshInventoryTable();
            });
            addItem.setVisible(true);
        });

        // Stack inventory + manage closely (brings Manage Stock "higher")
        JPanel stack = new JPanel();
        stack.setOpaque(false);
        stack.setLayout(new BoxLayout(stack, BoxLayout.PAGE_AXIS));
        stack.add(centerPanel);
        stack.add(Box.createVerticalStrut(12));
        stack.add(managePanel);

        contentPane.add(stack, BorderLayout.CENTER);
        btnDeleteAll.addActionListener(e -> {
            // Show confirmation dialog
            int option = JOptionPane.showConfirmDialog(
                    this,
                    "Are you sure you want to delete ALL items?\nThis action cannot be undone.",
                    "Confirm Delete All",
                    JOptionPane.YES_NO_OPTION,
                    JOptionPane.WARNING_MESSAGE
            );

            if (option == JOptionPane.YES_OPTION) {
                try {
                    boolean success = db.deleteAllItems();

                    if (success) {
                        // Clear the table
                        model.setRowCount(0);
                        model.fireTableDataChanged();

                        JOptionPane.showMessageDialog(
                                this,
                                "All items have been deleted successfully!",
                                "Success",
                                JOptionPane.INFORMATION_MESSAGE
                        );
                    } else {
                        JOptionPane.showMessageDialog(
                                this,
                                "Failed to delete items. Please try again.",
                                "Error",
                                JOptionPane.ERROR_MESSAGE
                        );
                    }
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(
                            this,
                            "An error occurred: " + ex.getMessage(),
                            "Error",
                            JOptionPane.ERROR_MESSAGE
                    );
                    ex.printStackTrace();
                }
            }
        });


        table.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int row = table.rowAtPoint(e.getPoint());
                int col = table.columnAtPoint(e.getPoint());
                if (col == 6 && row >= 0) {
                    if ("staff".equalsIgnoreCase(user.getRole())) {
                        JOptionPane.showMessageDialog(Home_frame.this,
                                "You do not have permission to edit items.",
                                "Access Denied",
                                JOptionPane.WARNING_MESSAGE);
                        return;
                    }
                    DefaultTableModel model = (DefaultTableModel) table.getModel();
                    Long id = Long.parseLong(model.getValueAt(row, 7).toString());

                    InventoryDB inventoryDB = new InventoryDB();
                    Item itemData = inventoryDB.getItemById(id);

                    SwingUtilities.invokeLater(() -> {
                        Edititem_frame frame = new Edititem_frame();
                        frame.setItem(itemData);
                        // ✅ Add this missing line:
                        frame.setRefreshCallback(() -> refreshInventoryTable());
                        frame.setVisible(true);
                    });
                }
            }
        });


    }


    private static List<Item> sortItemsByName(List<Item> items) {
        for (int i = 0; i < items.size() - 1; i++) {
            for (int j = 0; j < items.size() - i - 1; j++) {
                String name1 = items.get(j).getName().toLowerCase();
                String name2 = items.get(j + 1).getName().toLowerCase();
                if (name1.compareTo(name2) > 0) {
                    Item temp = items.get(j);
                    items.set(j, items.get(j + 1));
                    items.set(j + 1, temp);
                }
            }
        }
        return items;
    }
    private void styleButton(JButton button, Color bg, Color fg, Dimension size) {
        button.setFont(new Font("Arial Rounded MT Bold", Font.PLAIN, 14));
        button.setBackground(bg);
        button.setForeground(fg);
        button.setFocusPainted(false);
        button.setPreferredSize(size);
        button.setMargin(new Insets(0, 10, 0, 10));
        button.setBorderPainted(false);
        button.setOpaque(true);   // <-- ensures background shows
    }


    // Add this method to Home_frame class
    public void refreshInventoryTable() {
        InventoryDB db = new InventoryDB();
        List<Item> items = db.getAllItems();
        List<Item> sortedItems = sortItemsByName(items);
        DefaultTableModel model = (DefaultTableModel) table.getModel();
        model.setRowCount(0); // Clear existing rows

        for (Item item : sortedItems) {
            Object[] row = {
                    item.getName(),
                    item.getQuantity(),
                    item.getUnit(),
                    item.getAverageDailyConsumption() > 0 ?
                            String.valueOf((int)Math.ceil(item.getQuantity() / item.getAverageDailyConsumption())) : "N/A",
                    item.getUpdatedTime() > 0 ?
                            new SimpleDateFormat("yyyy-MM-dd HH:mm").format(item.getUpdatedTime()) : "N/A",
                    "",
                    "Edit",
                    item.getId() // Hidden ID column
            };
            model.addRow(row);
        }
        model.fireTableDataChanged();
    }

    private void downloadExcelReport() {
        try {
            // Get all items from database
            InventoryDB db = new InventoryDB();
            List<Item> items = db.getAllItems();

            // Create workbook and sheet
            Workbook workbook = new XSSFWorkbook();
            Sheet sheet = workbook.createSheet("Inventory Report");

            // Create header style
            CellStyle headerStyle = workbook.createCellStyle();
            headerStyle.setFillForegroundColor(IndexedColors.GREY_25_PERCENT.getIndex());
            headerStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);

            // Create header row
            Row headerRow = sheet.createRow(0);
            String[] headers = {"Item Name", "Quantity", "Unit", "Est. Empty (Days)", "Low Threshold", "Avg Daily Consumption"};

            for (int i = 0; i < headers.length; i++) {
                Cell cell = headerRow.createCell(i);
                cell.setCellValue(headers[i]);
                cell.setCellStyle(headerStyle);
            }

            // Fill data rows
            for (int i = 0; i < items.size(); i++) {
                Row row = sheet.createRow(i + 1);
                Item item = items.get(i);

                row.createCell(0).setCellValue(item.getName());
                row.createCell(1).setCellValue(item.getQuantity());
                row.createCell(2).setCellValue(item.getUnit());

                // Calculate estimated empty days
                String estimatedDays = item.getAverageDailyConsumption() > 0 ?
                        String.valueOf((int)Math.ceil(item.getQuantity() / item.getAverageDailyConsumption())) : "N/A";
                row.createCell(3).setCellValue(estimatedDays);

                row.createCell(4).setCellValue(item.getLowThresholdLimit());
                row.createCell(5).setCellValue(item.getAverageDailyConsumption());
            }

            // Auto-size columns
            for (int i = 0; i < headers.length; i++) {
                sheet.autoSizeColumn(i);
            }

            // Show file save dialog
            JFileChooser fileChooser = new JFileChooser();
            fileChooser.setDialogTitle("Save Inventory Report");
            fileChooser.setSelectedFile(new File("Inventory_Report_" +
                    new SimpleDateFormat("yyyy-MM-dd_HH-mm-ss").format(new Date()) + ".xlsx"));

            FileNameExtensionFilter filter = new FileNameExtensionFilter("Excel Files (*.xlsx)", "xlsx");
            fileChooser.setFileFilter(filter);

            int userSelection = fileChooser.showSaveDialog(this);

            if (userSelection == JFileChooser.APPROVE_OPTION) {
                File fileToSave = fileChooser.getSelectedFile();

                // Ensure .xlsx extension
                if (!fileToSave.getName().toLowerCase().endsWith(".xlsx")) {
                    fileToSave = new File(fileToSave.getAbsolutePath() + ".xlsx");
                }

                // Write to file
                try (FileOutputStream fileOut = new FileOutputStream(fileToSave)) {
                    workbook.write(fileOut);
                    JOptionPane.showMessageDialog(this,
                            "Report saved successfully!\nLocation: " + fileToSave.getAbsolutePath(),
                            "Success",
                            JOptionPane.INFORMATION_MESSAGE);
                }
            }

            workbook.close();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this,
                    "Failed to generate report: " + e.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
    }

}


//Inventory cell renderer: colors rows and removes focus border "blue box"
class InventoryCellRenderer extends DefaultTableCellRenderer {
    @Override
    public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected,
                                                   boolean hasFocus, int row, int column) {
        Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);

        if (!isSelected) {
            try {
                int daysLeft = Integer.parseInt(table.getValueAt(row, 3).toString());
                if (daysLeft <= 2) {
                    c.setBackground(Home_frame.COLOR_CRITICAL);
                } else if (daysLeft <= 5) {
                    c.setBackground(Home_frame.COLOR_WARNING);
                } else {
                    c.setBackground(Home_frame.COLOR_OK);
                }
            } catch (NumberFormatException e) {
                c.setBackground(Home_frame.COLOR_OK);
            }
        }

        // Style text for action columns
        if (column >= 5) {
            setForeground(new Color(0, 100, 200));
            setFont(new Font("Arial", Font.BOLD, 12));
        } else {
            setForeground(Color.BLACK);
            setFont(new Font("Arial", Font.PLAIN, 14));
        }

        setHorizontalAlignment((column == 0) ? SwingConstants.LEFT : SwingConstants.CENTER);

        // Ensure no focus border (kills lingering blue outline)
        setBorder(new EmptyBorder(8, 12, 8, 12));

        return c;
    }

}

//Header renderer
class HeaderRenderer extends DefaultTableCellRenderer {
    @Override
    public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected,
                                                   boolean hasFocus, int row, int column) {
        super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
        setBackground(Home_frame.HEADER_BROWN);
        setForeground(Color.WHITE);
        setFont(new Font("Arial Rounded MT Bold", Font.BOLD, 14));
        setHorizontalAlignment(SwingConstants.CENTER);
        setBorder(new EmptyBorder(10, 12, 10, 12));
        return this;
    }
}

//Quick Adjust renderer: empty box + + and - buttons (display only)
class AdjustCellRenderer extends JPanel implements TableCellRenderer {
    private final javax.swing.JTextField field = new javax.swing.JTextField(3);
    private final JButton plusBtn = new JButton("+");
    private final JButton minusBtn = new JButton("-");

    public AdjustCellRenderer() {
        setLayout(new FlowLayout(FlowLayout.CENTER, 3, 0));
        setOpaque(true);

        configureField(field);
        configureButton(plusBtn);
        configureButton(minusBtn);

        add(field);
        add(plusBtn);
        add(minusBtn);

        // Non-interactive in renderer
        plusBtn.setFocusable(false);
        minusBtn.setFocusable(false);
        field.setEditable(false);
        field.setFocusable(false);
        field.setBorder(new javax.swing.border.EmptyBorder(3, 6, 3, 6));
    }

    @Override
    public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected,
                                                   boolean hasFocus, int row, int column) {
        // Match background with row coloring
        if (isSelected) {
            setBackground(table.getSelectionBackground());
        } else {
            try {
                int daysLeft = Integer.parseInt(table.getValueAt(row, 3).toString());
                if (daysLeft <= 2) {
                    setBackground(Home_frame.COLOR_CRITICAL);
                } else if (daysLeft <= 5) {
                    setBackground(Home_frame.COLOR_WARNING);
                } else {
                    setBackground(Home_frame.COLOR_OK);
                }
            } catch (NumberFormatException e) {
                setBackground(Home_frame.COLOR_OK);
            }
        }
        return this;
    }

    private void configureField(javax.swing.JTextField f) {
        f.setHorizontalAlignment(SwingConstants.CENTER);
        f.setText(""); // empty by default
        f.setFont(new Font("Arial", Font.PLAIN, 12));
        f.setMaximumSize(new Dimension(40, 24));
        f.setPreferredSize(new Dimension(40, 24));
    }

    private void configureButton(JButton b) {
        b.setMargin(new Insets(0, 6, 0, 6));
        b.setFont(new Font("Arial", Font.BOLD, 12));
        b.setFocusPainted(false);
        b.setBorderPainted(true);
    }
}

//Quick Adjust editor: empty box + + and - buttons (interactive)

class AdjustCellEditor extends AbstractCellEditor implements TableCellEditor {
    private final JPanel panel = new JPanel(new FlowLayout(FlowLayout.CENTER, 3, 0));
    private final javax.swing.JTextField field = new javax.swing.JTextField(3);
    private final JButton plusBtn = new JButton("+");
    private final JButton minusBtn = new JButton("-");

    private JTable table;
    private int row;

    public AdjustCellEditor() {
        panel.setOpaque(true);

        configureField(field);
        configureButton(plusBtn);
        configureButton(minusBtn);

        plusBtn.addActionListener(e -> {
            int addVal = safeParse(field.getText(), 0);
            if (table != null && row >= 0) {
                int currentQty = safeParse(table.getValueAt(row, 1).toString(), 0);
                int newQty = currentQty + addVal;
                table.setValueAt(newQty, row, 1);

                // Get item id (assuming you add id as a hidden column at index 7)
                long itemId = Long.parseLong(table.getModel().getValueAt(row, 7).toString());
                InventoryDB db = new InventoryDB();
                Item item = db.getItemById(itemId);
                String estimatedDays = item.getAverageDailyConsumption() > 0 ?
                        String.valueOf((int)Math.ceil(item.getQuantity() / item.getAverageDailyConsumption())) : "N/A";

                table.setValueAt(estimatedDays, row, 3);
                db.updateItemQuantity(itemId, newQty);
            }
        });

        minusBtn.addActionListener(e -> {
            int subVal = safeParse(field.getText(), 0);
            if (table != null && row >= 0) {
                int currentQty = safeParse(table.getValueAt(row, 1).toString(), 0);
                int newQty = Math.max(0, currentQty - subVal);
                table.setValueAt(newQty, row, 1);
                long itemId = Long.parseLong(table.getModel().getValueAt(row, 7).toString());
                InventoryDB db = new InventoryDB();
                Item item = db.getItemById(itemId);
                String estimatedDays = item.getAverageDailyConsumption() > 0 ?
                        String.valueOf((int)Math.ceil(item.getQuantity() / item.getAverageDailyConsumption())) : "N/A";

                table.setValueAt(estimatedDays, row, 3);
                db.updateItemQuantity(itemId, newQty);
            }
        });

        panel.add(field);
        panel.add(plusBtn);
        panel.add(minusBtn);
    }

    @Override
    public Component getTableCellEditorComponent(JTable table, Object value,
                                                 boolean isSelected, int row, int column) {
        this.table = table;
        this.row = row;

        try {
            int daysLeft = Integer.parseInt(table.getValueAt(row, 3).toString());
            if (daysLeft <= 2) panel.setBackground(Home_frame.COLOR_CRITICAL);
            else if (daysLeft <= 5) panel.setBackground(Home_frame.COLOR_WARNING);
            else panel.setBackground(Home_frame.COLOR_OK);
        } catch (NumberFormatException e) {
            panel.setBackground(Home_frame.COLOR_OK);
        }

        field.setText("1"); // default number to add/subtract
        return panel;
    }

    @Override
    public Object getCellEditorValue() {
        return field.getText();
    }

    private int safeParse(String s, int def) {
        try {
            return Integer.parseInt(s.trim());
        } catch (Exception e) {
            return def;
        }
    }

    private void configureField(javax.swing.JTextField f) {
        f.setHorizontalAlignment(SwingConstants.CENTER);
        f.setFont(new Font("Arial", Font.PLAIN, 12));
        f.setMaximumSize(new Dimension(40, 24));
        f.setPreferredSize(new Dimension(40, 24));
    }

    private void configureButton(JButton b) {
        b.setMargin(new Insets(0, 6, 0, 6));
        b.setFont(new Font("Arial", Font.BOLD, 12));
        b.setFocusPainted(false);
        b.setBorderPainted(true);
    }

}