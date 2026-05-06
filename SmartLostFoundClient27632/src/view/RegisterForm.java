package view;

import connection.RMIConnection;
import java.awt.*;
import javax.swing.*;
import model.User;
import service.UserService;

/**
 *
 * @author Tessy
 */

public class RegisterForm extends JFrame {

    private JTextField txtFullName, txtEmail, txtUsername, txtPhone;
    private JPasswordField txtPassword;
    private JButton btnRegister, btnBack;

    private final Color NIGHT = new Color(6, 24, 38);
    private final Color BLUE = new Color(27, 79, 114);
    private final Color ACCENT = new Color(52, 152, 219);
    private final Color CARD = new Color(244, 248, 251);

    public RegisterForm() {
        initUI();
    }

    private void initUI() {
        setTitle("Create Account");
        setSize(900, 580);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);
        setResizable(false);

        JPanel bg = new JPanel(null);
        bg.setBackground(NIGHT);
        bg.setBounds(0, 0, 900, 580);
        add(bg);

        JPanel card = new JPanel(null);
        card.setBackground(CARD);
        card.setBounds(260, 35, 390, 490);
        bg.add(card);

        JLabel title = new JLabel("Create Account");
        title.setFont(new Font("Segoe UI", Font.BOLD, 28));
        title.setForeground(NIGHT);
        title.setBounds(80, 25, 250, 40);
        card.add(title);

        txtFullName = addField(card, "Full Name", 85);
        txtEmail = addField(card, "Email", 150);
        txtUsername = addField(card, "Username", 215);
        txtPassword = addPassword(card, "Password", 280);
        txtPhone = addField(card, "Phone", 345);

        btnRegister = new JButton("REGISTER");
        btnRegister.setBounds(45, 410, 300, 40);
        btnRegister.setBackground(BLUE);
        btnRegister.setForeground(Color.WHITE);
        btnRegister.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnRegister.setFocusPainted(false);
        card.add(btnRegister);

        btnBack = new JButton("Back to Login");
        btnBack.setBounds(45, 455, 300, 30);
        btnBack.setBackground(ACCENT);
        btnBack.setForeground(Color.WHITE);
        btnBack.setFocusPainted(false);
        card.add(btnBack);

        btnRegister.addActionListener(e -> registerUser());
        btnBack.addActionListener(e -> {
            new LoginForm().setVisible(true);
            this.dispose();
        });
    }

    private JTextField addField(JPanel panel, String label, int y) {
        JLabel lbl = new JLabel(label);
        lbl.setBounds(45, y, 200, 20);
        lbl.setFont(new Font("Segoe UI", Font.BOLD, 13));
        panel.add(lbl);

        JTextField field = new JTextField();
        field.setBounds(45, y + 22, 300, 35);
        field.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        panel.add(field);

        return field;
    }

    private JPasswordField addPassword(JPanel panel, String label, int y) {
        JLabel lbl = new JLabel(label);
        lbl.setBounds(45, y, 200, 20);
        lbl.setFont(new Font("Segoe UI", Font.BOLD, 13));
        panel.add(lbl);

        JPasswordField field = new JPasswordField();
        field.setBounds(45, y + 22, 300, 35);
        field.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        panel.add(field);

        return field;
    }

    private void registerUser() {
        try {
            User user = new User(
                    txtFullName.getText().trim(),
                    txtEmail.getText().trim(),
                    txtUsername.getText().trim(),
                    new String(txtPassword.getPassword()),
                    txtPhone.getText().trim(),
                    "ACTIVE"
            );

            UserService userService = RMIConnection.getUserService();

            String result = userService.registerUser(user);

            JOptionPane.showMessageDialog(this, result);

            if (result.equalsIgnoreCase("User registered successfully")) {
                new LoginForm().setVisible(true);
                this.dispose();
            }

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Registration error: " + ex.getMessage());
        }
    }

    public static void main(String[] args) {
        new RegisterForm().setVisible(true);
    }
}