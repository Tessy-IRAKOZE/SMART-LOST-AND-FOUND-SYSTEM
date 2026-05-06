package view;

import connection.RMIConnection;
import java.awt.*;
import java.util.Date;
import javax.swing.*;
import model.Category;
import model.Item;
import model.User;
import service.ItemService;

/**
 *
 * @author Tessy
 */

public class ReportItemPanel extends JPanel {

    private JTextField txtItemName, txtLocation, txtCategory;
    private JTextArea txtDescription;
    private JComboBox<String> cmbType;
    private JButton btnSave, btnClear;

    private User loggedInUser;

    private final Color NIGHT = new Color(6, 24, 38);
    private final Color BLUE = new Color(27, 79, 114);
    private final Color ACCENT = new Color(52, 152, 219);
    private final Color CARD = new Color(244, 248, 251);

    public ReportItemPanel(User user) {
        this.loggedInUser = user;
        initUI();
    }

    private void initUI() {
        setLayout(null);
        setBackground(CARD);

        JLabel title = new JLabel("Report Lost / Found Item");
        title.setFont(new Font("Segoe UI", Font.BOLD, 26));
        title.setForeground(NIGHT);
        title.setBounds(50, 35, 400, 40);
        add(title);

        JPanel formCard = new JPanel(null);
        formCard.setBackground(Color.WHITE);
        formCard.setBounds(50, 100, 720, 430);
        add(formCard);

        txtItemName = addField(formCard, "Item Name", 40);
        txtLocation = addField(formCard, "Location", 110);
        txtCategory = addField(formCard, "Category", 180);

        JLabel lblType = new JLabel("Item Type");
        lblType.setFont(new Font("Segoe UI", Font.BOLD, 13));
        lblType.setBounds(390, 40, 150, 20);
        formCard.add(lblType);

        cmbType = new JComboBox<>(new String[]{"LOST", "FOUND"});
        cmbType.setBounds(390, 65, 260, 35);
        cmbType.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        formCard.add(cmbType);

        JLabel lblDesc = new JLabel("Description");
        lblDesc.setFont(new Font("Segoe UI", Font.BOLD, 13));
        lblDesc.setBounds(390, 120, 150, 20);
        formCard.add(lblDesc);

        txtDescription = new JTextArea();
        txtDescription.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        txtDescription.setLineWrap(true);
        txtDescription.setWrapStyleWord(true);

        JScrollPane scroll = new JScrollPane(txtDescription);
        scroll.setBounds(390, 145, 260, 105);
        formCard.add(scroll);

        btnSave = new JButton("SAVE ITEM");
        btnSave.setBounds(80, 330, 260, 42);
        btnSave.setBackground(BLUE);
        btnSave.setForeground(Color.WHITE);
        btnSave.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnSave.setFocusPainted(false);
        formCard.add(btnSave);

        btnClear = new JButton("CLEAR");
        btnClear.setBounds(390, 330, 260, 42);
        btnClear.setBackground(ACCENT);
        btnClear.setForeground(Color.WHITE);
        btnClear.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnClear.setFocusPainted(false);
        formCard.add(btnClear);

        btnSave.addActionListener(e -> saveItem());
        btnClear.addActionListener(e -> clearFields());
    }

    private JTextField addField(JPanel panel, String label, int y) {
        JLabel lbl = new JLabel(label);
        lbl.setBounds(80, y, 200, 20);
        lbl.setFont(new Font("Segoe UI", Font.BOLD, 13));
        panel.add(lbl);

        JTextField field = new JTextField();
        field.setBounds(80, y + 25, 260, 35);
        field.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        panel.add(field);

        return field;
    }

    private void saveItem() {
        try {
            if (loggedInUser == null) {
                JOptionPane.showMessageDialog(this, "No logged-in user found");
                return;
            }

            Category category = new Category();
            category.setCategoryName(txtCategory.getText().trim());
            category.setDescription("Manual category");

            Item item = new Item();
            item.setItemName(txtItemName.getText().trim());
            item.setLocation(txtLocation.getText().trim());
            item.setDescription(txtDescription.getText().trim());
            item.setItemType(cmbType.getSelectedItem().toString());
            item.setStatus("PENDING");
            item.setDateReported(new Date());
            item.setReportedBy(loggedInUser);
            item.setCategory(category);

            ItemService itemService = RMIConnection.getItemService();

            String result = itemService.reportItem(item);
            JOptionPane.showMessageDialog(this, result);

            if (result.equalsIgnoreCase("Item reported successfully")) {
                clearFields();
            }

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error saving item: " + ex.getMessage());
        }
    }

    private void clearFields() {
        txtItemName.setText("");
        txtLocation.setText("");
        txtCategory.setText("");
        txtDescription.setText("");
        cmbType.setSelectedIndex(0);
    }
}