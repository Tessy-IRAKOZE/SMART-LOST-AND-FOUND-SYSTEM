package view;

import connection.RMIConnection;
import java.awt.*;
import java.io.FileWriter;
import java.util.List;
import javax.swing.*;
import model.Claim;
import model.Item;
import service.ClaimService;
import service.ItemService;

/**
 *
 * @author Tessy
 */


public class ReportPanel extends JPanel {

    private JButton btnExportItems;
    private JButton btnExportClaims;

    private final Color NIGHT = new Color(6, 24, 38);
    private final Color BLUE = new Color(27, 79, 114);
    private final Color ACCENT = new Color(52, 152, 219);
    private final Color CARD = new Color(244, 248, 251);

    public ReportPanel() {
        initUI();
    }

    private void initUI() {
        setLayout(null);
        setBackground(CARD);

        JLabel title = new JLabel("System Reports / Export");
        title.setFont(new Font("Segoe UI", Font.BOLD, 26));
        title.setForeground(NIGHT);
        title.setBounds(50, 40, 400, 40);
        add(title);

        JLabel desc = new JLabel("Export system data for administration and record keeping.");
        desc.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        desc.setForeground(new Color(80, 80, 80));
        desc.setBounds(50, 85, 500, 30);
        add(desc);

        btnExportItems = new JButton("EXPORT ITEMS TO CSV");
        btnExportItems.setBounds(80, 180, 280, 55);
        btnExportItems.setBackground(BLUE);
        btnExportItems.setForeground(Color.WHITE);
        btnExportItems.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnExportItems.setFocusPainted(false);
        add(btnExportItems);

        btnExportClaims = new JButton("EXPORT CLAIMS TO CSV");
        btnExportClaims.setBounds(430, 180, 280, 55);
        btnExportClaims.setBackground(ACCENT);
        btnExportClaims.setForeground(Color.WHITE);
        btnExportClaims.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnExportClaims.setFocusPainted(false);
        add(btnExportClaims);

        btnExportItems.addActionListener(e -> exportItems());
        btnExportClaims.addActionListener(e -> exportClaims());
    }

    private void exportItems() {
        try {
            ItemService itemService = RMIConnection.getItemService();
            List<Item> items = itemService.getAllItems();

            FileWriter writer = new FileWriter("items_report.csv");

            writer.write("ID,Item Name,Type,Location,Status,Date Reported\n");

            for (Item item : items) {
                writer.write(
                        item.getItemId() + "," +
                        item.getItemName() + "," +
                        item.getItemType() + "," +
                        item.getLocation() + "," +
                        item.getStatus() + "," +
                        item.getDateReported() + "\n"
                );
            }

            writer.close();

            JOptionPane.showMessageDialog(this,
                    "Items report exported successfully as items_report.csv");

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this,
                    "Error exporting items: " + ex.getMessage());
        }
    }

    private void exportClaims() {
        try {
            ClaimService claimService = RMIConnection.getClaimService();
            List<Claim> claims = claimService.getAllClaims();

            FileWriter writer = new FileWriter("claims_report.csv");

            writer.write("Claim ID,Item ID,Claimed By,Proof Details,Status\n");

            for (Claim claim : claims) {
                writer.write(
                        claim.getClaimId() + "," +
                        claim.getItem().getItemId() + "," +
                        claim.getClaimedBy().getFullName() + "," +
                        claim.getProofDetails().replace(",", " ") + "," +
                        claim.getClaimStatus() + "\n"
                );
            }

            writer.close();

            JOptionPane.showMessageDialog(this,
                    "Claims report exported successfully as claims_report.csv");

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this,
                    "Error exporting claims: " + ex.getMessage());
        }
    }
}