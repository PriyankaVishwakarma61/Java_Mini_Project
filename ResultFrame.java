package omr;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;

public class ResultFrame extends JFrame {

    private String userEmail;

    public ResultFrame(String email) {

        this.userEmail = email;

        setTitle("My Results");
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());

        Color bg = Color.decode("#F1F5F9");
        getContentPane().setBackground(bg);

        JPanel wrapper = new JPanel(new GridBagLayout());
        wrapper.setBackground(bg);

        JPanel card = new JPanel(new BorderLayout());
        card.setPreferredSize(new Dimension(800, 500));
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createLineBorder(
                Color.decode("#E2E8F0"), 1, true));

        JLabel title = new JLabel("My OMR Results",
                JLabel.CENTER);
        title.setFont(new Font("Segoe UI",
                Font.BOLD, 24));
        title.setBorder(BorderFactory.createEmptyBorder(
                20, 0, 20, 0));

        String[] columns =
                {"ID","Correct","Wrong","Marks","Date"};

        DefaultTableModel model =
                new DefaultTableModel(columns, 0);

        try {

            Connection con =
                    DBConnection.getConnection();

            PreparedStatement ps =
                    con.prepareStatement(
                            "SELECT * FROM results WHERE user_email=?"
                    );

            ps.setString(1, email);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                model.addRow(new Object[]{
                        rs.getInt("id"),
                        rs.getInt("correct"),
                        rs.getInt("wrong"),
                        rs.getDouble("marks"),
                        rs.getTimestamp("exam_date")
                });
            }

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        JTable table = new JTable(model);
        JScrollPane scroll = new JScrollPane(table);

        // Back Button
        JButton btnBack = new JButton("Back");
        btnBack.setBackground(Color.decode("#EF4444"));
        btnBack.setForeground(Color.WHITE);
        btnBack.setFocusPainted(false);

        btnBack.addActionListener(e -> {
            new DashboardFrame(userEmail);
            dispose();
        });

        JPanel bottom = new JPanel();
        bottom.setBackground(Color.WHITE);
        bottom.add(btnBack);

        card.add(title, BorderLayout.NORTH);
        card.add(scroll, BorderLayout.CENTER);
        card.add(bottom, BorderLayout.SOUTH);

        wrapper.add(card);
        add(wrapper, BorderLayout.CENTER);

        setVisible(true);
    }
}
