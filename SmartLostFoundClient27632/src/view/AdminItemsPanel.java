package view;

import connection.RMIConnection;
import java.awt.*;
import java.util.List;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import model.Item;
import service.ItemService;

/**
 *
 * @author Tessy
 */


public class AdminItemsPanel extends JPanel {

    private JTable itemTable;
    private DefaultTableModel tableModel;
    private JButton btnRefresh, btnUpdate, btnDelete;
    private Integer selectedItemId = null;

    private final Color NIGHT = new Color(6, 24, 38);
    private final Color BLUE = new Color(27, 79, 114);
    private final Color CARD = new Color(244, 248, 251);

    public AdminItemsPanel() {
        initUI();
        loadItems();
    }

    private void initUI() {
        setLayout(null);
        setBackground(CARD);

        JLabel title = new JLabel("Admin - Manage Items");
        title.setFont(new Font("Segoe UI", Font.BOLD, 26));
        title.setForeground(NIGHT);
        title.setBounds(50, 30, 400, 40);
        add(title);

        btnRefresh = createButton("REFRESH", 50);
        btnUpdate = createButton("UPDATE", 200);
        btnDelete = createButton("DELETE", 350);

        add(btnRefresh);
        add(btnUpdate);
        add(btnDelete);

        tableModel = new DefaultTableModel(
                new Object[]{"ID", "Item Name", "Type", "Location", "Status", "Date Reported"}, 0
        );

        itemTable = new JTable(tableModel);
        itemTable.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        itemTable.setRowHeight(28);
        itemTable.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 13));
        itemTable.getTableHeader().setBackground(NIGHT);
        itemTable.getTableHeader().setForeground(Color.WHITE);

        JScrollPane scrollPane = new JScrollPane(itemTable);
        scrollPane.setBounds(50, 120, 730, 400);
        add(scrollPane);

        itemTable.getSelectionModel().addListSelectionListener(e -> selectItem());

        btnRefresh.addActionListener(e -> loadItems());
        btnUpdate.addActionListener(e -> updateItem());
        btnDelete.addActionListener(e -> deleteItem());
    }

    private JButton createButton(String text, int x) {
        JButton btn = new JButton(text);
        btn.setBounds(x, 80, 130, 35);
        btn.setBackground(BLUE);
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btn.setFocusPainted(false);
        return btn;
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

    private void selectItem() {
        int row = itemTable.getSelectedRow();

        if (row >= 0) {
            selectedItemId = Integer.parseInt(tableModel.getValueAt(row, 0).toString());
        }
    }

    private void updateItem() {
        try {
            if (selectedItemId == null) {
                JOptionPane.showMessageDialog(this, "Please select an item to update");
                return;
            }

            int row = itemTable.getSelectedRow();

            String currentName = tableModel.getValueAt(row, 1).toString();
            String currentType = tableModel.getValueAt(row, 2).toString();
            String currentLocation = tableModel.getValueAt(row, 3).toString();
            String currentStatus = tableModel.getValueAt(row, 4).toString();

            JTextField txtName = new JTextField(currentName);
            JComboBox<String> cmbType = new JComboBox<>(new String[]{"LOST", "FOUND"});
            cmbType.setSelectedItem(currentType);

            JTextField txtLocation = new JTextField(currentLocation);
            JComboBox<String> cmbStatus = new JComboBox<>(new String[]{"PENDING", "CLAIMED", "RETURNED"});
            cmbStatus.setSelectedItem(currentStatus);

            Object[] fields = {
                "Item Name:", txtName,
                "Item Type:", cmbType,
                "Location:", txtLocation,
                "Status:", cmbStatus
            };

            int option = JOptionPane.showConfirmDialog(
                    this,
                    fields,
                    "Update Item",
                    JOptionPane.OK_CANCEL_OPTION
            );

            if (option == JOptionPane.OK_OPTION) {
                Item item = new Item();
                item.setItemId(selectedItemId);
                item.setItemName(txtName.getText().trim());
                item.setItemType(cmbType.getSelectedItem().toString());
                item.setLocation(txtLocation.getText().trim());
                item.setStatus(cmbStatus.getSelectedItem().toString());
                item.setDescription("Updated item");

                ItemService itemService = RMIConnection.getItemService();
                String result = itemService.updateItem(item);

                JOptionPane.showMessageDialog(this, result);
                loadItems();
            }

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error updating item: " + ex.getMessage());
        }
    }

    private void deleteItem() {
        try {
            if (selectedItemId == null) {
                JOptionPane.showMessageDialog(this, "Please select an item to delete");
                return;
            }

            int confirm = JOptionPane.showConfirmDialog(
                    this,
                    "Are you sure you want to delete this item?",
                    "Confirm Delete",
                    JOptionPane.YES_NO_OPTION
            );

            if (confirm == JOptionPane.YES_OPTION) {
                ItemService itemService = RMIConnection.getItemService();
                String result = itemService.deleteItem(selectedItemId);

                JOptionPane.showMessageDialog(this, result);
                selectedItemId = null;
                loadItems();
            }

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error deleting item: " + ex.getMessage());
        }
    }
}