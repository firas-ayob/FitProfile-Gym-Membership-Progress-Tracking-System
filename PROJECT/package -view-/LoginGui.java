package view;

import controller.LoginController;

import javax.swing.*;
import java.awt.*;

public class LoginGui extends JFrame {

    private static final long serialVersionUID = 1L;

    private JTextField txtUsername;
    private JPasswordField txtPassword;

    public LoginGui() {

        setTitle("FitProfile Gym System | Login");
        setSize(700, 380);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // ================= LEFT PANEL (BRANDING) =================
        JPanel leftPanel = new JPanel();
        leftPanel.setPreferredSize(new Dimension(260, 0));
        leftPanel.setBackground(new Color(30, 144, 255)); // Gym blue
        leftPanel.setLayout(new BoxLayout(leftPanel, BoxLayout.Y_AXIS));

        JLabel lblTitle = new JLabel("FitProfile");
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 26));
        lblTitle.setForeground(Color.WHITE);
        lblTitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel lblSubtitle = new JLabel("Gym Management");
        lblSubtitle.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        lblSubtitle.setForeground(Color.WHITE);
        lblSubtitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel lblIcon = new JLabel("🏋️");
        lblIcon.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 64));
        lblIcon.setAlignmentX(Component.CENTER_ALIGNMENT);

        leftPanel.add(Box.createVerticalGlue());
        leftPanel.add(lblIcon);
        leftPanel.add(Box.createRigidArea(new Dimension(0, 10)));
        leftPanel.add(lblTitle);
        leftPanel.add(lblSubtitle);
        leftPanel.add(Box.createVerticalGlue());

        add(leftPanel, BorderLayout.WEST);

        // ================= RIGHT PANEL (LOGIN FORM) =================
        JPanel rightPanel = new JPanel(new GridBagLayout());
        rightPanel.setBackground(Color.WHITE);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel lblLogin = new JLabel("LOGIN");
        lblLogin.setFont(new Font("Segoe UI", Font.BOLD, 22));

        JLabel lblUser = new JLabel("Username");
        JLabel lblPass = new JLabel("Password");

        txtUsername = new JTextField(15);
        txtPassword = new JPasswordField(15);

        JButton btnLogin = new JButton("LOGIN");
        JButton btnCancel = new JButton("CANCEL");

        btnLogin.setBackground(new Color(30, 144, 255));
        btnLogin.setForeground(Color.WHITE);
        btnLogin.setFocusPainted(false);

        btnCancel.setBackground(Color.LIGHT_GRAY);

        // ===== Layout =====
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        rightPanel.add(lblLogin, gbc);

        gbc.gridwidth = 1;
        gbc.gridx = 0; gbc.gridy = 1;
        rightPanel.add(lblUser, gbc);

        gbc.gridx = 1;
        rightPanel.add(txtUsername, gbc);

        gbc.gridx = 0; gbc.gridy = 2;
        rightPanel.add(lblPass, gbc);

        gbc.gridx = 1;
        rightPanel.add(txtPassword, gbc);

        gbc.gridx = 0; gbc.gridy = 3;
        rightPanel.add(btnLogin, gbc);

        gbc.gridx = 1;
        rightPanel.add(btnCancel, gbc);

        add(rightPanel, BorderLayout.CENTER);

        // ================= ACTIONS =================
        btnLogin.addActionListener(e -> doLogin());
        btnCancel.addActionListener(e -> System.exit(0));
    }

    private void doLogin() {

        String username = txtUsername.getText();
        String password = new String(txtPassword.getPassword());

        LoginController controller = new LoginController();

        if (controller.login(username, password)) {
            JOptionPane.showMessageDialog(
                this,
                "Login successful!",
                "Welcome",
                JOptionPane.INFORMATION_MESSAGE
            );

            dispose();
            MainFrame main = new MainFrame();
            main.showMembersTab(); // your main system window

        } else {
            JOptionPane.showMessageDialog(
                this,
                "Invalid username or password",
                "Login Failed",
                JOptionPane.ERROR_MESSAGE
            );
        }
    }

    // ================= MAIN =================
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new LoginGui().setVisible(true));
    }
}
