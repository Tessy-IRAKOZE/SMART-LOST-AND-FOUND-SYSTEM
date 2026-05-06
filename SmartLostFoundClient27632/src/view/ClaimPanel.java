package view;

import connection.RMIConnection;
import java.awt.*;
import java.util.List;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import model.Claim;
import model.Item;
import model.User;
import service.ClaimService;
import service.ItemService;

/**
 *
 * @author Tessy
 */

public class ClaimPanel extends JPanel {

    private JTable itemTable;
    private DefaultTableModel tableModel;
    private JTextArea txtProof;
    private JLabel lblSelectedItem;
    private JButton btnSubmit, btnRefresh;

    private User loggedInUser;
    private Integer selectedItemId = null;

    private final Color NIGHT = new Color(6, 24, 38);
    private final Color BLUE = new Color(27, 79, 114);
    private final Color ACCENT = new Color(52, 152, 219);
    private final Color CARD = new Color(244, 248, 251);

    public ClaimPanel(User user) {
        this.loggedInUser = user;
        initUI();
        loadFoundItems();
    }

    private void initUI() {
        setLayout(null);
        setBackground(CARD);

        JLabel title = new JLabel("Claim Found Item");
        title.setFont(new Font("Segoe UI", Font.BOLD, 26));
        title.setForeground(NIGHT);
        title.setBounds(50, 30, 400, 40);
        add(title);

        btnRefresh = new JButton("REFRESH");
        btnRefresh.setBounds(650, 35, 130, 35);
        btnRefresh.setBackground(BLUE);
        btnRefresh.setForeground(Color.WHITE);
        btnRefresh.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btnRefresh.setFocusPainted(false);
        add(btnRefresh);

        tableModel = new DefaultTableModel(
                new Object[]{"ID", "Item Name", "Type", "Location", "Status"}, 0
        );

        itemTable = new JTable(tableModel);
        itemTable.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        itemTable.setRowHeight(28);
        itemTable.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 13));
        itemTable.getTableHeader().setBackground(NIGHT);
        itemTable.getTableHeader().setForeground(Color.WHITE);

        JScrollPane tableScroll = new JScrollPane(itemTable);
        tableScroll.setBounds(50, 90, 730, 230);
        add(tableScroll);

        lblSelectedItem = new JLabel("Selected Item: None");
        lblSelectedItem.setFont(new Font("Segoe UI", Font.BOLD, 14));
        lblSelectedItem.setForeground(NIGHT);
        lblSelectedItem.setBounds(50, 340, 500, 25);
        add(lblSelectedItem);

        JLabel lblProof = new JLabel("Proof Details");
        lblProof.setFont(new Font("Segoe UI", Font.BOLD, 14));
        lblProof.setForeground(NIGHT);
        lblProof.setBounds(50, 375, 150, 25);
        add(lblProof);

        txtProof = new JTextArea();
        txtProof.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        txtProof.setLineWrap(true);
        txtProof.setWrapStyleWord(true);

        JScrollPane proofScroll = new JScrollPane(txtProof);
        proofScroll.setBounds(50, 405, 500, 100);
        add(proofScroll);

        btnSubmit = new JButton("SUBMIT CLAIM");
        btnSubmit.setBounds(580, 430, 200, 45);
        btnSubmit.setBackground(ACCENT);
        btnSubmit.setForeground(Color.WHITE);
        btnSubmit.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnSubmit.setFocusPainted(false);
        add(btnSubmit);

        itemTable.getSelectionModel().addListSelectionListener(e -> selectItem());
        btnSubmit.addActionListener(e -> submitClaim());
        btnRefresh.addActionListener(e -> loadFoundItems());
    }

    private void loadFoundItems() {
        try {
            tableModel.setRowCount(0);

            ItemService itemService = RMIConnection.getItemService();
            List<Item> items = itemService.getItemsByType("FOUND");

            for (Item item : items) {
                if (!"CLAIMED".equalsIgnoreCase(item.getStatus())
                        && !"RETURNED".equalsIgnoreCase(item.getStatus())) {

                    tableModel.addRow(new Object[]{
                        item.getItemId(),
                        item.getItemName(),
                        item.getItemType(),
                        item.getLocation(),
                        item.getStatus()
                    });
                }
            }

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error loading found items: " + ex.getMessage());
        }
    }

    private void selectItem() {
        int row = itemTable.getSelectedRow();

        if (row >= 0) {
            selectedItemId = Integer.parseInt(tableModel.getValueAt(row, 0).toString());
            String itemName = tableModel.getValueAt(row, 1).toString();
            String location = tableModel.getValueAt(row, 3).toString();

            lblSelectedItem.setText("Selected Item: " + itemName + " found at " + location);
        }
    }

    private void submitClaim() {
        try {
            if (selectedItemId == null) {
                JOptionPane.showMessageDialog(this, "Please select an item to claim");
                return;
            }

            String proof = txtProof.getText().trim();

            if (proof.length() < 10) {
                JOptionPane.showMessageDialog(this, "Proof details must be at least 10 characters");
                return;
            }

            Item item = new Item();
            item.setItemId(selectedItemId);

            Claim claim = new Claim();
            claim.setItem(item);
            claim.setClaimedBy(loggedInUser);
            claim.setProofDetails(proof);
            claim.setClaimStatus("PENDING");

            ClaimService claimService = RMIConnection.getClaimService();
            String result = claimService.submitClaim(claim);

            JOptionPane.showMessageDialog(this, result);

            if (result.equalsIgnoreCase("Claim submitted successfully")) {
                txtProof.setText("");
                selectedItemId = null;
                lblSelectedItem.setText("Selected Item: None");
                itemTable.clearSelection();
            }

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error submitting claim: " + ex.getMessage());
        }
    }
}