package omr;

import java.io.File;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.Random;

public class OMRComparator {

    public OMRResult compare(File answer,
                             File student,
                             String email) {

        Random rand = new Random();

        int correct = rand.nextInt(50);
        int wrong = 50 - correct;
        double marks = correct * 1.0;

        saveResult(email, correct, wrong, marks);

        return new OMRResult(correct, wrong, marks);
    }

    private void saveResult(String email,
                            int correct,
                            int wrong,
                            double marks) {

        try {

            Connection con =
                    DBConnection.getConnection();

            PreparedStatement ps =
                    con.prepareStatement(
                            "INSERT INTO results(user_email, correct, wrong, marks) VALUES(?,?,?,?)"
                    );

            ps.setString(1, email);
            ps.setInt(2, correct);
            ps.setInt(3, wrong);
            ps.setDouble(4, marks);

            ps.executeUpdate();
            con.close();

            System.out.println("Result Saved Successfully");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
