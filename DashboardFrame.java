package omr;

import javax.swing.*;
import java.awt.*;

public class DashboardFrame extends JFrame {

    private String userEmail;

    public DashboardFrame(String email) {

        this.userEmail = email;

        setTitle("Smart OMR Dashboard");
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // ===== HEADER =====
        JPanel header = new JPanel();
        header.setBackground(Color.decode("#2563EB"));
        header.setPreferredSize(new Dimension(100, 60));

        JLabel title = new JLabel("Smart OMR Dashboard");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Segoe UI", Font.BOLD, 22));
        header.add(title);

        add(header, BorderLayout.NORTH);

        // ===== SIDEBAR =====
        JPanel sidebar = new JPanel();
        sidebar.setPreferredSize(new Dimension(250, 100));
        sidebar.setBackground(Color.decode("#1E293B"));
        sidebar.setLayout(new GridLayout(3, 1));

        JButton btnCheck = sidebarButton("Check OMR");
        JButton btnResults = sidebarButton("View Results");
        JButton btnLogout = sidebarButton("Logout");

        sidebar.add(btnCheck);
        sidebar.add(btnResults);
        sidebar.add(btnLogout);

        add(sidebar, BorderLayout.WEST);

        // ===== CENTER PANEL =====
        JPanel center = new JPanel();
        center.setBackground(Color.decode("#F8FAFC"));
        center.setLayout(new GridBagLayout());

        JLabel welcome = new JLabel("Welcome, " + email);
        welcome.setFont(new Font("Segoe UI", Font.BOLD, 26));
        welcome.setForeground(Color.decode("#0F172A"));
        center.add(welcome);

        add(center, BorderLayout.CENTER);

        // ===== BUTTON ACTIONS =====

        btnCheck.addActionListener(e -> {
            new OMRGui(userEmail);   // open OMR page
        });

        btnResults.addActionListener(e -> {
            new ResultFrame(userEmail);  // open result page
        });

        btnLogout.addActionListener(e -> {
            new LoginFrame();   // go back to login
            dispose();
        });

        setVisible(true);
    }

    private JButton sidebarButton(String text) {

        JButton btn = new JButton(text);
        btn.setBackground(Color.decode("#334155"));
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 16));

        btn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btn.setBackground(Color.decode("#2563EB"));
            }

            public void mouseExited(java.awt.event.MouseEvent evt) {
                btn.setBackground(Color.decode("#334155"));
            }
        });

        return btn;
    }
}
