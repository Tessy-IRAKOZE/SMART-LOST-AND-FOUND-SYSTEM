package view;

import java.awt.*;
import javax.swing.*;

/**
 *
 * @author Tessy
 */

public class AdminMainFrame extends JFrame {

    private JPanel mainPanel;
    private CardLayout cardLayout;

    private final Color NIGHT = new Color(6, 24, 38);
    private final Color SIDEBAR = new Color(11, 44, 61);
    private final Color CARD = new Color(244, 248, 251);
    private final Color HOVER = new Color(33, 97, 140);

    public AdminMainFrame() {
        initUI();
    }

    private void initUI() {

        setTitle("Admin Dashboard - Smart Lost and Found");
        setSize(1100, 650);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);
        setResizable(false);

        JPanel sidebar = new JPanel();
        sidebar.setBackground(SIDEBAR);
        sidebar.setBounds(0, 0, 250, 650);
        sidebar.setLayout(null);
        add(sidebar);

        JLabel title = new JLabel("ADMIN PANEL");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Segoe UI", Font.BOLD, 20));
        title.setBounds(40, 40, 200, 30);
        sidebar.add(title);

        JLabel subtitle = new JLabel("Smart Lost & Found");
        subtitle.setForeground(Color.WHITE);
        subtitle.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        subtitle.setBounds(40, 75, 180, 25);
        sidebar.add(subtitle);

        JButton btnClaims = createMenuButton("Manage Claims", 170);
        JButton btnItems = createMenuButton("Manage Items", 220);
        sidebar.add(btnItems);
        JButton btnReports = createMenuButton("Reports", 270);
        sidebar.add(btnReports);
        JButton btnLogout = createMenuButton("Logout", 520);

        sidebar.add(btnClaims);
        sidebar.add(btnLogout);

        cardLayout = new CardLayout();

        mainPanel = new JPanel(cardLayout);
        mainPanel.setBounds(250, 0, 850, 650);
        add(mainPanel);

        mainPanel.add(new AdminClaimsPanel(), "claims");
        mainPanel.add(new AdminItemsPanel(), "items");
        mainPanel.add(new ReportPanel(), "reports");

        btnClaims.addActionListener(e ->
                cardLayout.show(mainPanel, "claims")
        );
        
        btnItems.addActionListener(e ->
        cardLayout.show(mainPanel, "items")
        );
        
        btnReports.addActionListener(e ->
        cardLayout.show(mainPanel, "reports")
        );

        btnLogout.addActionListener(e -> {
            new LoginForm().setVisible(true);
            this.dispose();
        });
    }

    private JButton createMenuButton(String text, int y) {

        JButton btn = new JButton(text);
        

        btn.setBounds(20, y, 210, 40);

        btn.setBackground(SIDEBAR);
        btn.setForeground(Color.WHITE);

        btn.setFont(new Font("Segoe UI", Font.BOLD, 14));

        btn.setFocusPainted(false);
        btn.setBorderPainted(false);

        btn.addMouseListener(new java.awt.event.MouseAdapter() {

            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btn.setBackground(HOVER);
            }

            public void mouseExited(java.awt.event.MouseEvent evt) {
                btn.setBackground(SIDEBAR);
            }
        });

        return btn;
    }
}