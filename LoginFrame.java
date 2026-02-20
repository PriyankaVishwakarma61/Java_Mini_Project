package omr;

import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class LoginFrame extends JFrame {

    private JTextField txtEmail;
    private JPasswordField txtPassword;

    public LoginFrame() {

        setTitle("Smart OMR - Login");
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        Color background = Color.decode("#F1F5F9");
        getContentPane().setBackground(background);

        // Center Wrapper
        JPanel wrapper = new JPanel(new GridBagLayout());
        wrapper.setBackground(background);

        // Card Panel
        JPanel card = new JPanel();
        card.setPreferredSize(new Dimension(420, 380));
        card.setBackground(Color.WHITE);
        card.setLayout(null);
        card.setBorder(BorderFactory.createLineBorder(
                Color.decode("#E2E8F0"), 1, true));

        // Title
        JLabel title = new JLabel("Smart OMR Login");
        title.setFont(new Font("Segoe UI", Font.BOLD, 24));
        title.setBounds(100, 30, 250, 30);

        // Email
        JLabel lblEmail = new JLabel("Email");
        lblEmail.setBounds(60, 100, 100, 25);

        txtEmail = new JTextField();
        txtEmail.setBounds(60, 125, 300, 35);

        // Password
        JLabel lblPass = new JLabel("Password");
        lblPass.setBounds(60, 175, 100, 25);

        txtPassword = new JPasswordField();
        txtPassword.setBounds(60, 200, 300, 35);

        // Buttons
        JButton btnLogin = createButton("Login", "#2563EB");
        btnLogin.setBounds(60, 270, 130, 40);

        JButton btnRegister = createButton("Register", "#22C55E");
        btnRegister.setBounds(230, 270, 130, 40);

        // Add to card
        card.add(title);
        card.add(lblEmail);
        card.add(txtEmail);
        card.add(lblPass);
        card.add(txtPassword);
        card.add(btnLogin);
        card.add(btnRegister);

        wrapper.add(card);
        add(wrapper, BorderLayout.CENTER);

        // Actions
        btnLogin.addActionListener(e -> login());

        btnRegister.addActionListener(e -> {
            new RegisterFrame();
            dispose();
        });

        setVisible(true);
    }

    // Login Logic
    private void login() {

        String email = txtEmail.getText().trim();
        String password =
                String.valueOf(txtPassword.getPassword());

        if (email.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Please fill all fields!");
            return;
        }

        try {

            Connection con =
                    DBConnection.getConnection();

            PreparedStatement ps =
                    con.prepareStatement(
                            "SELECT * FROM users WHERE email=?"
                    );

            ps.setString(1, email);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                String dbPass =
                        rs.getString("password");

                String encryptedInput =
                        PasswordUtil.encrypt(password);

                if (dbPass.equals(encryptedInput)) {

                    new DashboardFrame(email);
                    dispose();

                } else {
                    JOptionPane.showMessageDialog(this,
                            "Incorrect Password!");
                }

            } else {
                JOptionPane.showMessageDialog(this,
                        "User Not Found!");
            }

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this,
                    "Database Error!");
        }
    }

    // Button Creator with Hover Effect
    private JButton createButton(String text,
                                 String colorHex) {

        JButton btn = new JButton(text);
        btn.setBackground(Color.decode(colorHex));
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setFont(new Font("Segoe UI",
                Font.BOLD, 14));

        btn.addMouseListener(
                new java.awt.event.MouseAdapter() {

            public void mouseEntered(
                    java.awt.event.MouseEvent evt) {
                btn.setBackground(
                        Color.decode("#1E40AF"));
            }

            public void mouseExited(
                    java.awt.event.MouseEvent evt) {
                btn.setBackground(
                        Color.decode(colorHex));
            }
        });

        return btn;
    }
}
