package view;

import java.awt.*;
import javax.swing.*;
import model.User;

/**
 *
 * @author Tessy
 */

public class MainFrame extends JFrame {

    private JPanel mainPanel;
    private CardLayout cardLayout;
    private User loggedInUser;

    private final Color NIGHT = new Color(6, 24, 38);
    private final Color SIDEBAR = new Color(11, 44, 61);
    private final Color CARD = new Color(244, 248, 251);
    private final Color HOVER = new Color(33, 97, 140);

    public MainFrame(User user) {
        this.loggedInUser = user;
        initUI();
    }

    private void initUI() {

        setTitle("Smart Lost and Found System");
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

        JLabel title = new JLabel("LOST & FOUND");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Segoe UI", Font.BOLD, 18));
        title.setBounds(40, 40, 200, 30);
        sidebar.add(title);

        JLabel userLabel = new JLabel("<html>Welcome,<br>" + loggedInUser.getFullName() + "</html>");
        userLabel.setForeground(Color.WHITE);
        userLabel.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        userLabel.setBounds(40, 75, 180, 50);
        sidebar.add(userLabel);

        JButton btnDashboard = createMenuButton("Dashboard", 150);
        JButton btnReport = createMenuButton("Report Item", 200);
        JButton btnView = createMenuButton("View Items", 250);
        JButton btnClaims = createMenuButton("Claims", 300);
        JButton btnLogout = createMenuButton("Logout", 520);

        sidebar.add(btnDashboard);
        sidebar.add(btnReport);
        sidebar.add(btnView);
        sidebar.add(btnClaims);
        sidebar.add(btnLogout);

        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);
        mainPanel.setBounds(250, 0, 850, 650);
        add(mainPanel);

        mainPanel.add(new DashboardPanel(loggedInUser), "dashboard");
        mainPanel.add(new ReportItemPanel(loggedInUser), "report");
        mainPanel.add(new ViewItemsPanel(), "view");
        mainPanel.add(new ClaimPanel(loggedInUser), "claims");

        btnDashboard.addActionListener(e -> cardLayout.show(mainPanel, "dashboard"));
        btnReport.addActionListener(e -> cardLayout.show(mainPanel, "report"));
        btnView.addActionListener(e -> cardLayout.show(mainPanel, "view"));
        btnClaims.addActionListener(e -> cardLayout.show(mainPanel, "claims"));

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

    private JPanel createPanel(String text) {
        JPanel panel = new JPanel();
        panel.setBackground(CARD);
        panel.setLayout(null);

        JLabel lbl = new JLabel(text);
        lbl.setFont(new Font("Segoe UI", Font.BOLD, 26));
        lbl.setForeground(NIGHT);
        lbl.setBounds(50, 50, 400, 40);
        panel.add(lbl);

        return panel;
    }
}