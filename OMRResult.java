package omr;

public class OMRResult {

    private int correct;
    private int wrong;
    private double marks;

    public OMRResult(int correct, int wrong, double marks) {
        this.correct = correct;
        this.wrong = wrong;
        this.marks = marks;
    }

    public int getCorrect() {
        return correct;
    }

    public int getWrong() {
        return wrong;
    }

    public double getMarks() {
        return marks;
    }
}
