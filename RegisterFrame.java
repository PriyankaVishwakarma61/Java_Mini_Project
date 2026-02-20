package omr;

import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class RegisterFrame extends JFrame {

    private JTextField txtName, txtEmail;
    private JPasswordField txtPassword, txtConfirm;

    public RegisterFrame() {

        setTitle("Smart OMR - Register");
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
        card.setPreferredSize(new Dimension(450, 450));
        card.setBackground(Color.WHITE);
        card.setLayout(null);
        card.setBorder(BorderFactory.createLineBorder(
                Color.decode("#E2E8F0"), 1, true));

        // Title
        JLabel title = new JLabel("Create Account");
        title.setFont(new Font("Segoe UI", Font.BOLD, 24));
        title.setBounds(130, 30, 250, 30);

        // Full Name
        JLabel lblName = new JLabel("Full Name");
        lblName.setBounds(60, 90, 120, 25);

        txtName = new JTextField();
        txtName.setBounds(60, 115, 320, 35);

        // Email
        JLabel lblEmail = new JLabel("Email");
        lblEmail.setBounds(60, 165, 120, 25);

        txtEmail = new JTextField();
        txtEmail.setBounds(60, 190, 320, 35);

        // Password
        JLabel lblPassword = new JLabel("Password");
        lblPassword.setBounds(60, 240, 120, 25);

        txtPassword = new JPasswordField();
        txtPassword.setBounds(60, 265, 320, 35);

        // Confirm Password
        JLabel lblConfirm = new JLabel("Confirm Password");
        lblConfirm.setBounds(60, 315, 150, 25);

        txtConfirm = new JPasswordField();
        txtConfirm.setBounds(60, 340, 320, 35);

        // Buttons
        JButton btnRegister = createButton("Register", "#22C55E");
        btnRegister.setBounds(60, 395, 150, 40);

        JButton btnBack = createButton("Back", "#EF4444");
        btnBack.setBounds(230, 395, 150, 40);

        // Add to card
        card.add(title);
        card.add(lblName);
        card.add(txtName);
        card.add(lblEmail);
        card.add(txtEmail);
        card.add(lblPassword);
        card.add(txtPassword);
        card.add(lblConfirm);
        card.add(txtConfirm);
        card.add(btnRegister);
        card.add(btnBack);

        wrapper.add(card);
        add(wrapper, BorderLayout.CENTER);

        // Actions
        btnRegister.addActionListener(e -> register());
        btnBack.addActionListener(e -> {
            new LoginFrame();
            dispose();
        });

        setVisible(true);
    }

    // Registration Logic
    private void register() {

        String name = txtName.getText().trim();
        String email = txtEmail.getText().trim();
        String password =
                String.valueOf(txtPassword.getPassword());
        String confirm =
                String.valueOf(txtConfirm.getPassword());

        if (name.isEmpty() || email.isEmpty()
                || password.isEmpty() || confirm.isEmpty()) {

            JOptionPane.showMessageDialog(this,
                    "Please fill all fields!");
            return;
        }

        if (!password.equals(confirm)) {
            JOptionPane.showMessageDialog(this,
                    "Passwords do not match!");
            return;
        }

        try {

            Connection con =
                    DBConnection.getConnection();

            PreparedStatement ps =
                    con.prepareStatement(
                            "INSERT INTO users(name,email,password) VALUES(?,?,?)"
                    );

            ps.setString(1, name);
            ps.setString(2, email);
            ps.setString(3,
                    PasswordUtil.encrypt(password));

            ps.executeUpdate();
            con.close();

            JOptionPane.showMessageDialog(this,
                    "Registration Successful!");

            new LoginFrame();
            dispose();

        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this,
                    "Email already exists!");
        }
    }

    // Button Creator with Hover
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
