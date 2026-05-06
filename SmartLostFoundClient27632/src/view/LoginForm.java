package view;

import connection.RMIConnection;
import java.awt.Color;
import java.awt.Font;
import javax.swing.*;
import model.User;
import service.UserService;

/**
 *
 * @author Tessy
 */

public class LoginForm extends JFrame {

    private JTextField txtUsername;
    private JPasswordField txtPassword;
    private JButton btnLogin;
    private JButton btnRegister;

    private final Color NIGHT_DIVE = new Color(6, 24, 38);
    private final Color COPENHAGEN_BLUE = new Color(27, 79, 114);
    private final Color ACCENT_BLUE = new Color(52, 152, 219);
    private final Color SOFT_WHITE = new Color(244, 248, 251);

    public LoginForm() {
        designLogin();
    }

    private void designLogin() {

        setTitle("Smart Lost and Found Management System");
        setSize(950, 560);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);
        setResizable(false);

        JPanel background = new JPanel();
        background.setBackground(NIGHT_DIVE);
        background.setBounds(0, 0, 950, 560);
        background.setLayout(null);
        add(background);

        JPanel leftPanel = new JPanel();
        leftPanel.setBackground(COPENHAGEN_BLUE);
        leftPanel.setBounds(0, 0, 380, 560);
        leftPanel.setLayout(null);
        background.add(leftPanel);

        JLabel logo = new JLabel("🔎");
        logo.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 55));
        logo.setBounds(150, 70, 100, 70);
        leftPanel.add(logo);

        JLabel title1 = new JLabel("SMART LOST");
        title1.setForeground(Color.WHITE);
        title1.setFont(new Font("Segoe UI", Font.BOLD, 32));
        title1.setBounds(70, 160, 280, 40);
        leftPanel.add(title1);

        JLabel title2 = new JLabel("& FOUND");
        title2.setForeground(Color.WHITE);
        title2.setFont(new Font("Segoe UI", Font.BOLD, 32));
        title2.setBounds(105, 205, 250, 40);
        leftPanel.add(title2);

        JLabel subtitle = new JLabel("<html><center>Report, track, claim and recover<br>lost items in a faster and smarter way.</center></html>");
        subtitle.setForeground(new Color(220, 235, 245));
        subtitle.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        subtitle.setBounds(45, 285, 300, 70);
        leftPanel.add(subtitle);

        JLabel footer = new JLabel("IRAKOZE Tessy Mick | ID: 27632");
        footer.setForeground(new Color(220, 235, 245));
        footer.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        footer.setBounds(75, 490, 260, 25);
        leftPanel.add(footer);

        JPanel card = new JPanel();
        card.setBackground(SOFT_WHITE);
        card.setBounds(470, 60, 380, 430);
        card.setLayout(null);
        background.add(card);

        JLabel welcome = new JLabel("Welcome Back");
        welcome.setForeground(NIGHT_DIVE);
        welcome.setFont(new Font("Segoe UI", Font.BOLD, 30));
        welcome.setBounds(85, 35, 250, 40);
        card.add(welcome);

        JLabel instruction = new JLabel("Login to continue to your dashboard");
        instruction.setForeground(new Color(90, 90, 90));
        instruction.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        instruction.setBounds(75, 80, 260, 25);
        card.add(instruction);

        JLabel lblUsername = new JLabel("Username");
        lblUsername.setFont(new Font("Segoe UI", Font.BOLD, 14));
        lblUsername.setForeground(NIGHT_DIVE);
        lblUsername.setBounds(45, 130, 150, 25);
        card.add(lblUsername);

        txtUsername = new JTextField();
        txtUsername.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        txtUsername.setBounds(45, 160, 290, 40);
        card.add(txtUsername);

        JLabel lblPassword = new JLabel("Password");
        lblPassword.setFont(new Font("Segoe UI", Font.BOLD, 14));
        lblPassword.setForeground(NIGHT_DIVE);
        lblPassword.setBounds(45, 215, 150, 25);
        card.add(lblPassword);

        txtPassword = new JPasswordField();
        txtPassword.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        txtPassword.setBounds(45, 245, 290, 40);
        card.add(txtPassword);

        btnLogin = new JButton("LOGIN");
        btnLogin.setBackground(COPENHAGEN_BLUE);
        btnLogin.setForeground(Color.WHITE);
        btnLogin.setFont(new Font("Segoe UI", Font.BOLD, 15));
        btnLogin.setFocusPainted(false);
        btnLogin.setBounds(45, 315, 290, 42);
        card.add(btnLogin);

        btnRegister = new JButton("CREATE NEW ACCOUNT");
        btnRegister.setBackground(ACCENT_BLUE);
        btnRegister.setForeground(Color.WHITE);
        btnRegister.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btnRegister.setFocusPainted(false);
        btnRegister.setBounds(45, 370, 290, 38);
        card.add(btnRegister);

        btnLogin.addActionListener(e -> loginUser());

        btnRegister.addActionListener(e -> {
          new RegisterForm().setVisible(true);
          this.dispose();
        });
    }
    private void loginUser() {
        try {
            String username = txtUsername.getText().trim();
            String password = new String(txtPassword.getPassword());

            if (username.isEmpty() || password.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter username and password");
                return;
            }

            UserService userService = RMIConnection.getUserService();

            if (userService == null) {
                JOptionPane.showMessageDialog(this, "Server connection failed");
                return;
            }

            User user = userService.loginUser(username, password);

            if (user != null) {

            int otp = 1000 + (int)(Math.random() * 9000);

              JOptionPane.showMessageDialog(this,
                   "OTP Verification Code: " + otp +
                   "\n\nThis is a simulated OTP notification.");

                String enteredOtp = JOptionPane.showInputDialog(this, "Enter OTP Code:");

            if (enteredOtp == null || enteredOtp.trim().isEmpty()) {
              JOptionPane.showMessageDialog(this, "OTP verification cancelled");
              return;
            }

    if (!enteredOtp.equals(String.valueOf(otp))) {
        JOptionPane.showMessageDialog(this, "Invalid OTP. Login denied.");
        return;
    }

    JOptionPane.showMessageDialog(this, "Login successful. Welcome " + user.getFullName());

    if (user.getUsername().equalsIgnoreCase("admin")) {
        AdminMainFrame adminFrame = new AdminMainFrame();
        adminFrame.setVisible(true);
    } else {
        MainFrame mainFrame = new MainFrame(user);
        mainFrame.setVisible(true);
    }

    this.dispose();

} else {
    JOptionPane.showMessageDialog(this, "Invalid username or password");
}

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Login error: " + ex.getMessage());
        }
    }

    public static void main(String[] args) {
        new LoginForm().setVisible(true);
    }
}