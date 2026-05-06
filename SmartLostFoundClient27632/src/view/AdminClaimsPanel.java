package view;

import connection.RMIConnection;
import java.awt.*;
import java.util.List;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import model.Claim;
import service.ClaimService;

/**
 *
 * @author Tessy
 */

public class AdminClaimsPanel extends JPanel {

    private JTable claimsTable;
    private DefaultTableModel tableModel;

    private JButton btnApprove;
    private JButton btnReject;
    private JButton btnRefresh;

    private Integer selectedClaimId = null;

    private final Color NIGHT = new Color(6, 24, 38);
    private final Color BLUE = new Color(27, 79, 114);
    private final Color ACCENT = new Color(52, 152, 219);
    private final Color CARD = new Color(244, 248, 251);

    public AdminClaimsPanel() {
        initUI();
        loadClaims();
    }

    private void initUI() {

        setLayout(null);
        setBackground(CARD);

        JLabel title = new JLabel("Manage Claims");
        title.setFont(new Font("Segoe UI", Font.BOLD, 26));
        title.setForeground(NIGHT);
        title.setBounds(40, 30, 300, 40);
        add(title);

        btnRefresh = new JButton("REFRESH");
        btnRefresh.setBounds(650, 35, 130, 35);
        btnRefresh.setBackground(BLUE);
        btnRefresh.setForeground(Color.WHITE);
        btnRefresh.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btnRefresh.setFocusPainted(false);
        add(btnRefresh);

        tableModel = new DefaultTableModel(
                new Object[]{
                    "Claim ID",
                    "Item ID",
                    "Claimed By",
                    "Proof Details",
                    "Status"
                }, 0
        );

        claimsTable = new JTable(tableModel);

        claimsTable.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        claimsTable.setRowHeight(28);

        claimsTable.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 13));
        claimsTable.getTableHeader().setBackground(NIGHT);
        claimsTable.getTableHeader().setForeground(Color.WHITE);

        JScrollPane scrollPane = new JScrollPane(claimsTable);
        scrollPane.setBounds(40, 90, 740, 350);
        add(scrollPane);

        btnApprove = new JButton("APPROVE CLAIM");
        btnApprove.setBounds(120, 480, 220, 45);
        btnApprove.setBackground(new Color(39, 174, 96));
        btnApprove.setForeground(Color.WHITE);
        btnApprove.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnApprove.setFocusPainted(false);
        add(btnApprove);

        btnReject = new JButton("REJECT CLAIM");
        btnReject.setBounds(430, 480, 220, 45);
        btnReject.setBackground(new Color(192, 57, 43));
        btnReject.setForeground(Color.WHITE);
        btnReject.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnReject.setFocusPainted(false);
        add(btnReject);

        claimsTable.getSelectionModel().addListSelectionListener(e -> selectClaim());

        btnApprove.addActionListener(e -> approveClaim());
        btnReject.addActionListener(e -> rejectClaim());
        btnRefresh.addActionListener(e -> loadClaims());
    }

    private void loadClaims() {

        try {

            tableModel.setRowCount(0);

            ClaimService claimService = RMIConnection.getClaimService();

            List<Claim> claims = claimService.getAllClaims();

            for (Claim claim : claims) {

                tableModel.addRow(new Object[]{
                    claim.getClaimId(),
                    claim.getItem().getItemId(),
                    claim.getClaimedBy().getFullName(),
                    claim.getProofDetails(),
                    claim.getClaimStatus()
                });
            }

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this,
                    "Error loading claims: " + ex.getMessage());
        }
    }

    private void selectClaim() {

        int row = claimsTable.getSelectedRow();

        if (row >= 0) {

            selectedClaimId = Integer.parseInt(
                    tableModel.getValueAt(row, 0).toString()
            );
        }
    }

    private void approveClaim() {

        try {

            if (selectedClaimId == null) {

                JOptionPane.showMessageDialog(this,
                        "Please select a claim");

                return;
            }

            ClaimService claimService = RMIConnection.getClaimService();

            String result = claimService.approveClaim(selectedClaimId);

            JOptionPane.showMessageDialog(this, result);

            loadClaims();

        } catch (Exception ex) {

            JOptionPane.showMessageDialog(this,
                    "Error approving claim: " + ex.getMessage());
        }
    }

    private void rejectClaim() {

        try {

            if (selectedClaimId == null) {

                JOptionPane.showMessageDialog(this,
                        "Please select a claim");

                return;
            }

            ClaimService claimService = RMIConnection.getClaimService();

            String result = claimService.rejectClaim(selectedClaimId);

            JOptionPane.showMessageDialog(this, result);

            loadClaims();

        } catch (Exception ex) {

            JOptionPane.showMessageDialog(this,
                    "Error rejecting claim: " + ex.getMessage());
        }
    }
}