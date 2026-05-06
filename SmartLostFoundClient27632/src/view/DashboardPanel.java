package view;

import connection.RMIConnection;
import java.awt.*;
import java.util.List;
import javax.swing.*;
import model.Claim;
import model.Item;
import model.User;
import service.ClaimService;
import service.ItemService;

/**
 *
 * @author Tessy
 */

public class DashboardPanel extends JPanel {

    private User loggedInUser;

    private JLabel lblTotalItems;
    private JLabel lblFoundItems;
    private JLabel lblLostItems;
    private JLabel lblClaims;

    private final Color NIGHT = new Color(6, 24, 38);
    private final Color SIDEBAR = new Color(11, 44, 61);
    private final Color BLUE = new Color(27, 79, 114);
    private final Color ACCENT = new Color(52, 152, 219);
    private final Color CARD_BG = new Color(244, 248, 251);
    private final Color WHITE = Color.WHITE;

    public DashboardPanel(User user) {
        this.loggedInUser = user;
        initUI();
        loadStatistics();
    }

    private void initUI() {
        setLayout(null);
        setBackground(CARD_BG);

        JPanel header = new JPanel(null);
        header.setBackground(NIGHT);
        header.setBounds(30, 25, 790, 110);
        add(header);

        JLabel title = new JLabel("Dashboard Overview");
        title.setFont(new Font("Segoe UI", Font.BOLD, 28));
        title.setForeground(WHITE);
        title.setBounds(30, 20, 400, 35);
        header.add(title);

        JLabel welcome = new JLabel("Welcome back, " + loggedInUser.getFullName());
        welcome.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        welcome.setForeground(new Color(210, 225, 235));
        welcome.setBounds(30, 60, 500, 25);
        header.add(welcome);

        lblTotalItems = createStatCard("Total Items", "0", "All recorded lost and found items", 30, 170, BLUE);
        lblFoundItems = createStatCard("Found Items", "0", "Items available for claiming", 295, 170, ACCENT);
        lblLostItems = createStatCard("Lost Items", "0", "Items reported as lost", 560, 170, SIDEBAR);
        lblClaims = createStatCard("Total Claims", "0", "Submitted ownership claims", 30, 350, new Color(39, 174, 96));

        JPanel infoBox = new JPanel(null);
        infoBox.setBackground(WHITE);
        infoBox.setBounds(295, 350, 525, 150);
        add(infoBox);

        JLabel infoTitle = new JLabel("System Workflow");
        infoTitle.setFont(new Font("Segoe UI", Font.BOLD, 20));
        infoTitle.setForeground(NIGHT);
        infoTitle.setBounds(25, 20, 250, 30);
        infoBox.add(infoTitle);

        JLabel infoText = new JLabel("<html>"
                + "1. Users report lost or found items.<br>"
                + "2. Found items can be claimed with proof details.<br>"
                + "3. Admin approves or rejects claims.<br>"
                + "4. Reports can be exported for record keeping."
                + "</html>");
        infoText.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        infoText.setForeground(new Color(70, 70, 70));
        infoText.setBounds(25, 55, 460, 80);
        infoBox.add(infoText);
    }

    private JLabel createStatCard(String title, String value, String description, int x, int y, Color color) {
        JPanel card = new JPanel(null);
        card.setBackground(color);
        card.setBounds(x, y, 235, 140);
        add(card);

        JLabel lblTitle = new JLabel(title);
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 16));
        lblTitle.setForeground(WHITE);
        lblTitle.setBounds(22, 18, 190, 25);
        card.add(lblTitle);

        JLabel lblValue = new JLabel(value);
        lblValue.setFont(new Font("Segoe UI", Font.BOLD, 42));
        lblValue.setForeground(WHITE);
        lblValue.setBounds(22, 48, 160, 50);
        card.add(lblValue);

        JLabel lblDesc = new JLabel("<html>" + description + "</html>");
        lblDesc.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        lblDesc.setForeground(new Color(230, 240, 245));
        lblDesc.setBounds(22, 100, 185, 35);
        card.add(lblDesc);

        return lblValue;
    }

    private void loadStatistics() {
        try {
            ItemService itemService = RMIConnection.getItemService();
            ClaimService claimService = RMIConnection.getClaimService();

            List<Item> allItems = itemService.getAllItems();
            List<Item> foundItems = itemService.getItemsByType("FOUND");
            List<Item> lostItems = itemService.getItemsByType("LOST");
            List<Claim> claims = claimService.getAllClaims();

            lblTotalItems.setText(String.valueOf(allItems.size()));
            lblFoundItems.setText(String.valueOf(foundItems.size()));
            lblLostItems.setText(String.valueOf(lostItems.size()));
            lblClaims.setText(String.valueOf(claims.size()));

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error loading dashboard data: " + ex.getMessage());
        }
    }
}