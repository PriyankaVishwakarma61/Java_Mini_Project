package omr;

import javax.swing.*;
import java.awt.*;
import java.io.File;

public class OMRGui extends JFrame {

    private String userEmail;

    private File answerFile = null;
    private File studentFile = null;

    private JLabel lblAnswerStatus;
    private JLabel lblStudentStatus;

    public OMRGui(String email) {

        this.userEmail = email;

        setTitle("Smart OMR - Evaluation");
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());

        Color bg = Color.decode("#F1F5F9");
        getContentPane().setBackground(bg);

        JPanel wrapper = new JPanel(new GridBagLayout());
        wrapper.setBackground(bg);

        JPanel card = new JPanel();
        card.setPreferredSize(new Dimension(520, 550));
        card.setBackground(Color.WHITE);
        card.setLayout(null);
        card.setBorder(BorderFactory.createLineBorder(
                Color.decode("#E2E8F0"), 1, true));

        // ===== TITLE =====
        JLabel title = new JLabel("OMR Image Evaluation");
        title.setFont(new Font("Segoe UI", Font.BOLD, 24));
        title.setBounds(120, 40, 350, 30);

        // ===== UPLOAD ANSWER =====
        JButton btnAnswer = createButton("Upload Answer Sheet", "#2563EB");
        btnAnswer.setBounds(110, 120, 300, 45);

        lblAnswerStatus = new JLabel("No file selected");
        lblAnswerStatus.setBounds(110, 170, 300, 25);

        // ===== UPLOAD STUDENT =====
        JButton btnStudent = createButton("Upload Student Sheet", "#2563EB");
        btnStudent.setBounds(110, 210, 300, 45);

        lblStudentStatus = new JLabel("No file selected");
        lblStudentStatus.setBounds(110, 260, 300, 25);

        // ===== PROCESS BUTTON =====
        JButton btnProcess = createButton("Process OMR", "#22C55E");
        btnProcess.setBounds(160, 330, 200, 50);

        // ===== BACK BUTTON =====
        JButton btnBack = createButton("Back", "#EF4444");
        btnBack.setBounds(160, 410, 200, 45);

        // ===== ADD COMPONENTS =====
        card.add(title);
        card.add(btnAnswer);
        card.add(lblAnswerStatus);
        card.add(btnStudent);
        card.add(lblStudentStatus);
        card.add(btnProcess);
        card.add(btnBack);

        wrapper.add(card);
        add(wrapper, BorderLayout.CENTER);

        // ===== ACTIONS =====

        btnAnswer.addActionListener(e -> {
            JFileChooser chooser = new JFileChooser();
            int result = chooser.showOpenDialog(this);

            if (result == JFileChooser.APPROVE_OPTION) {
                answerFile = chooser.getSelectedFile();
                lblAnswerStatus.setText("Selected: " + answerFile.getName());
            }
        });

        btnStudent.addActionListener(e -> {
            JFileChooser chooser = new JFileChooser();
            int result = chooser.showOpenDialog(this);

            if (result == JFileChooser.APPROVE_OPTION) {
                studentFile = chooser.getSelectedFile();
                lblStudentStatus.setText("Selected: " + studentFile.getName());
            }
        });

        btnProcess.addActionListener(e -> {

            if (answerFile == null || studentFile == null) {
                JOptionPane.showMessageDialog(this,
                        "Please upload both files!");
                return;
            }

            try {

                OMRComparator comparator = new OMRComparator();
                OMRResult result =
                        comparator.compare(answerFile, studentFile, userEmail);


                JOptionPane.showMessageDialog(this,
                        "Correct: " + result.getCorrect() +
                        "\nWrong: " + result.getWrong() +
                        "\nMarks: " + result.getMarks());

            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(this,
                        "Error: " + ex.getMessage());
            }
        });

        // ===== BACK ACTION =====
        btnBack.addActionListener(e -> {
            new DashboardFrame(userEmail);
            dispose();
        });

        setVisible(true);
    }

    // ===== MODERN BUTTON WITH HOVER =====
    private JButton createButton(String text, String colorHex) {

        JButton btn = new JButton(text);
        btn.setBackground(Color.decode(colorHex));
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 15));

        btn.addMouseListener(new java.awt.event.MouseAdapter() {

            public void mouseEntered(java.awt.event.MouseEvent evt) {

                if (colorHex.equals("#EF4444")) {
                    btn.setBackground(Color.decode("#DC2626"));
                } else if (colorHex.equals("#22C55E")) {
                    btn.setBackground(Color.decode("#16A34A"));
                } else {
                    btn.setBackground(Color.decode("#1E40AF"));
                }
            }

            public void mouseExited(java.awt.event.MouseEvent evt) {
                btn.setBackground(Color.decode(colorHex));
            }
        });

        return btn;
    }
}
