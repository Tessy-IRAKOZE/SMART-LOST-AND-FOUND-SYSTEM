package view;

import connection.RMIConnection;
import java.awt.*;
import java.util.List;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;
import javax.swing.RowFilter;
import model.Item;
import service.ItemService;

/**
 *
 * @author Tessy
 */

public class ViewItemsPanel extends JPanel {

    private JTable itemTable;
    private DefaultTableModel tableModel;
    private JButton btnRefresh;
    private JTextField txtSearch;
    private JComboBox<String> cmbFilter;
    private TableRowSorter<DefaultTableModel> sorter;

    private final Color NIGHT = new Color(6, 24, 38);
    private final Color BLUE = new Color(27, 79, 114);
    private final Color CARD = new Color(244, 248, 251);

    public ViewItemsPanel() {
        initUI();
        loadItems();
    }

    private void initUI() {
        setLayout(null);
        setBackground(CARD);

        JLabel title = new JLabel("View Reported Items");
        title.setFont(new Font("Segoe UI", Font.BOLD, 26));
        title.setForeground(NIGHT);
        title.setBounds(50, 30, 400, 40);
        add(title);

        JLabel lblSearch = new JLabel("Search");
        lblSearch.setFont(new Font("Segoe UI", Font.BOLD, 13));
        lblSearch.setForeground(NIGHT);
        lblSearch.setBounds(50, 85, 80, 25);
        add(lblSearch);

        txtSearch = new JTextField();
        txtSearch.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        txtSearch.setBounds(110, 85, 250, 32);
        add(txtSearch);

        cmbFilter = new JComboBox<>(new String[]{
            "All Columns", "Item Name", "Type", "Location", "Status", "Date Reported"
        });
        cmbFilter.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        cmbFilter.setBounds(375, 85, 150, 32);
        add(cmbFilter);

        btnRefresh = new JButton("REFRESH");
        btnRefresh.setBounds(650, 85, 130, 32);
        btnRefresh.setBackground(BLUE);
        btnRefresh.setForeground(Color.WHITE);
        btnRefresh.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btnRefresh.setFocusPainted(false);
        add(btnRefresh);

        tableModel = new DefaultTableModel(
                new Object[]{"ID", "Item Name", "Type", "Location", "Status", "Date Reported"}, 0
        );

        itemTable = new JTable(tableModel);
        itemTable.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        itemTable.setRowHeight(28);
        itemTable.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 13));
        itemTable.getTableHeader().setBackground(NIGHT);
        itemTable.getTableHeader().setForeground(Color.WHITE);

        sorter = new TableRowSorter<>(tableModel);
        itemTable.setRowSorter(sorter);

        JScrollPane scrollPane = new JScrollPane(itemTable);
        scrollPane.setBounds(50, 135, 730, 390);
        add(scrollPane);

        btnRefresh.addActionListener(e -> loadItems());
        txtSearch.getDocument().addDocumentListener(new javax.swing.event.DocumentListener() {
            public void insertUpdate(javax.swing.event.DocumentEvent e) {
                filterTable();
            }

            public void removeUpdate(javax.swing.event.DocumentEvent e) {
                filterTable();
            }

            public void changedUpdate(javax.swing.event.DocumentEvent e) {
                filterTable();
            }
        });

        cmbFilter.addActionListener(e -> filterTable());
    }

    private void loadItems() {
        try {
            tableModel.setRowCount(0);

            ItemService itemService = RMIConnection.getItemService();
            List<Item> items = itemService.getAllItems();

            for (Item item : items) {
                tableModel.addRow(new Object[]{
                    item.getItemId(),
                    item.getItemName(),
                    item.getItemType(),
                    item.getLocation(),
                    item.getStatus(),
                    item.getDateReported()
                });
            }

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error loading items: " + ex.getMessage());
        }
    }

    private void filterTable() {
        String keyword = txtSearch.getText().trim();

        if (keyword.isEmpty()) {
            sorter.setRowFilter(null);
            return;
        }

        int selectedIndex = cmbFilter.getSelectedIndex();

        try {
            if (selectedIndex == 0) {
                sorter.setRowFilter(RowFilter.regexFilter("(?i)" + keyword));
            } else {
                int columnIndex = selectedIndex; 
                sorter.setRowFilter(RowFilter.regexFilter("(?i)" + keyword, columnIndex));
            }
        } catch (Exception ex) {
            sorter.setRowFilter(null);
        }
    }
}